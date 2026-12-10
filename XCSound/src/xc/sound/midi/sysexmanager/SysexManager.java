/* This program is free software; you can redistribute it and/or
 * modify it under the terms of the GNU General Public License
 * as published by the Free Software Foundation; either version 2
 * of the License, or any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program; if not, write to the Free Software
 * Foundation, Inc., 59 Temple Place - Suite 330, Boston, MA  02111-1307, USA.
 */
package xc.sound.midi.sysexmanager;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;

import javax.sound.midi.InvalidMidiDataException;
import javax.sound.midi.MidiDevice;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.MidiUnavailableException;
import javax.sound.midi.Receiver;
import javax.sound.midi.Sequencer;
import javax.sound.midi.Synthesizer;
import javax.sound.midi.SysexMessage;

import xc.sound.midi.virtualmididevice.NullMidiDevice;
import xc.sound.midi.virtualmididevice.NullReceiver;
import xc.utils.XcLogger;

/**
 * SysexManager is responsible for sending SysexMessage to a hardware device. To
 * avoid MIDI overflow, SysexMessages are buffered in an infinite queue.
 * SysexManager delegates the responsibility of sending SysexMessage to a
 * thread. </br> To use SysexManager, you just have to set a Receiver (the MIDI
 * interface to which your hardware device is connected) and send a
 * SysexMessage. You can set the maximum number of bytes contained in a packet
 * (default: 512) and the time between each packet transmission (default: 10).
 * 
 * @author Xavier Besse
 * @version 1.0.2
 */
public final class SysexManager {
	public final static int DEFAULT_PACKET_SIZE = 512;
	public final static long DEFAULT_PACKET_DELAY = 10L;

	/** The list containing MidiDevice.Info from external devices. */
	private final List<MidiDevice.Info> receiversList = new ArrayList<MidiDevice.Info>();
	/** A null Midi Device. */
	private final MidiDevice nullMidiDevice = new NullMidiDevice();
	/** An info representing the device from witch. */
	private MidiDevice.Info rcvrDevice = nullMidiDevice.getDeviceInfo();
	/** The current SysexManager receiver. */
	private volatile Receiver receiver = new NullReceiver();
	/** The current MIDI packet size. */
	private volatile int packetSize = DEFAULT_PACKET_SIZE;
	/** The current MIDI packet delay. */
	private volatile long packetDelay = DEFAULT_PACKET_DELAY;

	private final BlockingQueue<SysexMessage> messageBuffer = new LinkedBlockingQueue<SysexMessage>();
	private final List<SysexBufferListener> sysexListeners = new CopyOnWriteArrayList<SysexBufferListener>();

	private final class Sender implements Runnable {
		public void run() {
			while (!Thread.currentThread().isInterrupted()) {
				if (!sendMessage()) {
					return;
				}
				fireBufferSizeChanged();
				waitForDeviceAvailability();
			}
		}

		private void waitForDeviceAvailability() {
			final long delay = packetDelay;
			final long deadline = System.currentTimeMillis() + delay;
			long remaining = delay;

			while (remaining > 0) {
				try {
					Thread.sleep(remaining);
				} catch (final InterruptedException e) {
					Thread.currentThread().interrupt();
					return;
				}

				remaining = deadline - System.currentTimeMillis();
			}
		}

		/**
		 * Sends MIDI messages : <br>
		 * - waits for a message available in the messageBuffer queue <br>
		 * - adds the message to a new queue, sending oversized messages intact
		 * <br>
		 * - gets other messages (if available), and adds them to the new queue
		 * until the MIDI packet size is raised. <br>
		 * - sends messages from the new queue.
		 */
		private boolean sendMessage() {
			SysexMessage workingMessage = null;

			// waits for a message available in the buffer
			try {
				workingMessage = messageBuffer.take();
			} catch (final InterruptedException e) {
				Thread.currentThread().interrupt();
				XcLogger.error(SysexManager.class, e, "messageBuffer unavailable");
				return false;
			}

			if (workingMessage == null) {
				return false;
			}

			int workingPacketSize = workingMessage.getLength();

			if (workingPacketSize > packetSize) {
				XcLogger.warn(SysexManager.class, "SysEx message length " + workingPacketSize
						+ " exceeds packet size " + packetSize + "; sending intact");
				receiver.send(workingMessage, 1L);
				return true;
			}

			final Queue<SysexMessage> messagesPacket = new LinkedList<SysexMessage>();

			// adds the first message to the packet
			messagesPacket.offer(workingMessage);

			while (messageBuffer.size() > 0) {
				// gets another message from the buffer
				workingMessage = messageBuffer.peek();
				// updates the size of the workingPacket
				workingPacketSize += workingMessage.getLength();

				// exit if we have reach the maximum size allowed
				if (workingPacketSize > packetSize) {
					break;
				}
				// updates buffers
				messageBuffer.remove();
				messagesPacket.offer(workingMessage);
			}

			// sends the packet
			for (SysexMessage message : messagesPacket) {
				receiver.send(message, 1L);
			}
			return true;
		}

		/**
		 * Informs each SysexBufferListener the buffer size as changed.
		 * 
		 */
		private void fireBufferSizeChanged() {
			for (SysexBufferListener l : sysexListeners) {
				l.bufferStatusChanged(new SysexBufferEvent(messageBuffer.size()));
			}
		}
	}

	/** The unique instance of SysexManager */
	private final static SysexManager INSTANCE = new SysexManager();

	/**
	 * Constructs the unique instance of SysexManager.
	 */
	private SysexManager() {
		initializeReceiver();
		initializeSender();
	}

	/**
	 * Obtains the unique SysexManager instance. SysexManager is a singleton.
	 * 
	 * @return the unique SysexManager instance
	 */
	public static SysexManager getInstance() {
		return INSTANCE;
	}

	/**
	 * Initializes receiversList only with external MIDI Device and sets
	 * SysexManager receiver with the first device in the list.
	 */
	private void initializeReceiver() {
		final MidiDevice.Info[] info = MidiSystem.getMidiDeviceInfo();

		// populates receivers list
		for (MidiDevice.Info anInfo : info) {
			if (isAvailableExternalMidiDevice(anInfo)) {
				receiversList.add(anInfo);
			}
		}

		for (MidiDevice.Info anInfo : receiversList) {
			setReceiver(anInfo);
			if (!(receiver instanceof NullReceiver)) {
				break;
			}
		}

		if (receiver instanceof NullReceiver) {
			receiver = new NullReceiver();
			rcvrDevice = nullMidiDevice.getDeviceInfo();
			XcLogger.warn(SysexManager.class,
					"There is no external receiver available; using offline MIDI mode");
		}
	}

	/**
	 * Creates a new Thread that handle a Sender object. Sets it as a daemon and
	 * starts it.
	 */
	private void initializeSender() {
		final Sender sender = new Sender();
		final Thread senderThread = new Thread(sender, "Midi Sender");
		senderThread.setDaemon(true);
		senderThread.start();
	}

	/**
	 * Sends a system exclusive message to an external device.
	 * 
	 * @param message
	 *            - a message to send to the device.
	 */
	public void send(final SysexMessage message) throws InvalidMidiDataException {
		if (message == null) {
			throw new InvalidMidiDataException("SysexMessage could not be null");
		}
		
		messageBuffer.offer(message);
	}

	/**
	 * Sets the Receiver that will transmit SysexMessage to your external
	 * device.
	 * 
	 * @param info
	 *            - a MidiDevice.Info from witch SysexManager obtains the
	 *            Receiver.
	 */
	public void setReceiver(final MidiDevice.Info info) {
		if (receiversList.contains(info) && isAvailableExternalMidiDevice(info)) {
			closeCurrentReceiver();
			openReceiver(info);
		}
	}

	/**
	 * Obtains a device information object representing the device from witch
	 * the current Receiver is set.
	 * 
	 * @return the requested device information
	 */
	public MidiDevice.Info getReceiver() {
		return rcvrDevice;
	}

	/**
	 * Obtains an array of information objects representing the set of all
	 * external MIDI devices available on the system.
	 * 
	 * @return an array of MidiDevice.Info objects, one for each external
	 *         installed MIDI device. If no such devices are installed, an array
	 *         of length 0 is returned.
	 */
	public MidiDevice.Info[] getExternalMidiDeviceInfo() {
		final MidiDevice.Info[] toReturn = new MidiDevice.Info[receiversList.size()];
		return receiversList.toArray(toReturn);
	}

	/**
	 * Adds a listener to the list that is notified each time the SysexBuffer
	 * status changes.
	 * 
	 * @param listener
	 *            - the SysexBufferListener
	 */
	public void addSysexBufferListener(final SysexBufferListener listener) {
		sysexListeners.add(listener);
	}

	/**
	 * Sets the maximum number of byte each MIDI packet contains.
	 * 
	 * @param size
	 *            - the maximum size for each packet.
	 */
	public void setMidiPacketSize(final int size) {
		packetSize = size;
	}

	/**
	 * Obtains the maximum number of byte of each MIDI packet.
	 * 
	 * @return - the maximum size of each MIDI packet.
	 */
	public int getMidiPacketSize() {
		return packetSize;
	}

	/**
	 * Sets the delay between each MIDI packet in milliseconds.
	 * 
	 * @param delay
	 *            - the delay in milliseconds
	 */
	public void setMidiPacketDelay(final long delay) {
		packetDelay = delay;
	}

	/**
	 * Obtains the delay between each MIDI packet in milliseconds.
	 * 
	 * @return the delay in milliseconds
	 */
	public long getPacketDelay() {
		return packetDelay;
	}

	/**
	 * Closes the current SysexManager Receiver.
	 */
	private void closeCurrentReceiver() {
		if (!(receiver instanceof NullReceiver)) {

			try {
				final MidiDevice device = MidiSystem.getMidiDevice(rcvrDevice);
				device.close();
			} catch (MidiUnavailableException e) {
				// should never be reached
				XcLogger.fatal(SysexManager.class, e, "Major Internal SysexManager Error");
			}

			receiver = new NullReceiver();
			rcvrDevice = nullMidiDevice.getDeviceInfo();
		}
	}

	/**
	 * Opens the default receiver from the device represented by the info
	 * parameter and set it to the SysexManager Receiver This method does not
	 * close the current SysexManager Receiver.
	 * 
	 * @param info
	 *            - a MidiDevice.Info representing the device that contains the
	 *            receiver to open
	 */
	private void openReceiver(final MidiDevice.Info info) {
		try {
			final MidiDevice device = MidiSystem.getMidiDevice(info);
			device.open();
			receiver = device.getReceiver();
		} catch (MidiUnavailableException e) {
			XcLogger.error(SysexManager.class, e, "Can not open this device/receiver :");
		}

		rcvrDevice = info;
	}

	/**
	 * Tests if the MidiDevice represented by the info parameter is hardware.
	 * 
	 * @param info
	 *            - a MidiDevice.Info representing the Device to test.
	 * @return True if the MidiDevice is hardware, false if not or info is null
	 */
	public static boolean isAvailableExternalMidiDevice(final MidiDevice.Info info) {
		boolean result = false;

		if (info != null) {
			try {
				final MidiDevice device = MidiSystem.getMidiDevice(info);
				if (!(device instanceof Sequencer) && !(device instanceof Synthesizer)) {
					result = true;
				}
			} catch (MidiUnavailableException e) {
				// Do nothing, this receiver is not available
				XcLogger.warn(SysexManager.class, e, info.toString() + " is not an external MIDI device :");
			}
		}

		return result;
	}
}