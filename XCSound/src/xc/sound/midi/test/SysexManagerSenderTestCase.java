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

package xc.sound.midi.test;

import javax.sound.midi.InvalidMidiDataException;
import javax.sound.midi.MidiDevice;
import javax.sound.midi.MidiMessage;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.MidiUnavailableException;
import javax.sound.midi.SysexMessage;

import junit.framework.TestCase;

import org.junit.Before;
import org.junit.Test;

import xc.sound.midi.sysexmanager.SysexManager;
import xc.sound.midi.virtualmididevice.VirtualReceiver;

public class SysexManagerSenderTestCase extends TestCase {
	public SysexManagerSenderTestCase(final String name) {
		super(name);
	}

	private final SysexManager sysexManager = SysexManager.getInstance();
	private int numberOfMessages;
	private int messageSize;

	@Override
	@Before
	public void setUp() {
		numberOfMessages = 10;
		messageSize = 6;

		final MidiDevice.Info[] infos = sysexManager.getExternalMidiDeviceInfo();

		for (MidiDevice.Info anInfo : infos) {
			if (anInfo.getName().equalsIgnoreCase("Virtual Midi Device")) {
				sysexManager.setReceiver(anInfo);
			}
		}
	}

	@Test
	public void testsendMessageCountReceivedMessages() {
		sysexManager.setMidiPacketSize(50);
		sysexManager.setMidiPacketDelay(0);
		VirtualReceiver receiver = null;

		try {
			final long currentTime = System.currentTimeMillis();
			while (System.currentTimeMillis() < currentTime + 100) {
			}

			receiver = (VirtualReceiver) MidiSystem.getMidiDevice(sysexManager.getReceiver()).getReceiver();
			receiver.clearMessageBuffer();

			for (int i = 0; i < numberOfMessages; i++) {
				final SysexMessage aMessage = new SysexMessage();
				final byte[] data = { (byte) 0xF0, (byte) 0x40, (byte) 0x10, (byte) 0x00, (byte) 0x0A, (byte) 0xF7 };
				aMessage.setMessage(data, messageSize);
				sysexManager.send(aMessage);
			}
			receiver.take();
		} catch (InvalidMidiDataException e) {
			fail(e.getLocalizedMessage());
		} catch (InterruptedException e) {
			fail(e.getLocalizedMessage());
		} catch (MidiUnavailableException e) {
			fail(e.getLocalizedMessage());
		}

		final long currentTime = System.currentTimeMillis();
		while (System.currentTimeMillis() < currentTime + 100) {
		}

		assertEquals(numberOfMessages - 1, receiver.getMessages());
		receiver.clearMessageBuffer();
	}

	@Test
	public void testsendMessageListenSysexBuffer() {
		final TestSysexBufferListener listener = new TestSysexBufferListener();
		sysexManager.addSysexBufferListener(listener);

		sysexManager.setMidiPacketSize(100);
		sysexManager.setMidiPacketDelay(-1);
		VirtualReceiver receiver = null;

		try {
			for (int i = 0; i < numberOfMessages; i++) {
				final SysexMessage aMessage = new SysexMessage();
				final byte[] data = { (byte) 0xF0, (byte) 0x40, (byte) 0x10, (byte) 0x00, (byte) 0x0A, (byte) 0xF7 };
				aMessage.setMessage(data, messageSize);
				sysexManager.send(aMessage);
			}

			final long currentTime = System.currentTimeMillis();
			while (System.currentTimeMillis() < currentTime + 100) {
			}

			receiver = (VirtualReceiver) MidiSystem.getMidiDevice(sysexManager.getReceiver()).getReceiver();
			receiver.clearMessageBuffer();
		} catch (InvalidMidiDataException e) {
			fail(e.getLocalizedMessage());
		} catch (MidiUnavailableException e) {
			fail(e.getLocalizedMessage());
		}
	}

	@Test
	public void testsendMessageVerifyReceivedMessages() {
		sysexManager.setMidiPacketSize(100);
		sysexManager.setMidiPacketDelay(0);
		VirtualReceiver receiver = null;

		try {
			byte[][] datas = new byte[numberOfMessages][messageSize];

			for (int i = 0; i < numberOfMessages; i++) {
				final SysexMessage aMessage = new SysexMessage();
				final byte[] data = { (byte) 0xF0, (byte) 0x40, (byte) 0x10, (byte) i, (byte) 0x0A, (byte) 0xF7 };
				datas[i] = data;
				aMessage.setMessage(data, messageSize);
				sysexManager.send(aMessage);
			}

			receiver = (VirtualReceiver) MidiSystem.getMidiDevice(sysexManager.getReceiver()).getReceiver();

			for (int i = 0; i < numberOfMessages; i++) {
				final MidiMessage message = receiver.take();
				assertEquals(i, message.getMessage()[3]);
			}

			final long currentTime = System.currentTimeMillis();
			while (System.currentTimeMillis() < currentTime + 100) {
			}
			receiver.clearMessageBuffer();
		} catch (InvalidMidiDataException e) {
			fail(e.getLocalizedMessage());
		} catch (InterruptedException e) {
			fail(e.getLocalizedMessage());
		} catch (MidiUnavailableException e) {
			fail(e.getLocalizedMessage());
		}
	}

	@Test
	public void testsendMessageWithMessageTooLong() {
		sysexManager.setMidiPacketSize(5);
		sysexManager.setMidiPacketDelay(0);
		VirtualReceiver receiver = null;

		try {
			byte[][] datas = new byte[numberOfMessages][messageSize];

			for (int i = 0; i < numberOfMessages; i++) {
				final SysexMessage aMessage = new SysexMessage();
				final byte[] data = { (byte) 0xF0, (byte) 0x40, (byte) 0x10, (byte) i, (byte) 0x0A, (byte) 0xF7 };
				datas[i] = data;
				aMessage.setMessage(data, messageSize);
				sysexManager.send(aMessage);
			}

			final long currentTime = System.currentTimeMillis();
			while (System.currentTimeMillis() < currentTime + 100) {
			}

			receiver = (VirtualReceiver) MidiSystem.getMidiDevice(sysexManager.getReceiver()).getReceiver();

			assertEquals(numberOfMessages, receiver.getMessages());
			for (int i = 0; i < numberOfMessages; i++) {
				final byte[] receivedData = receiver.take().getMessage();
				for (int j = 0; j < messageSize; j++) {
					assertEquals(datas[i][j], receivedData[j]);
				}
			}
		} catch (InvalidMidiDataException e) {
			fail(e.getLocalizedMessage());
		} catch (InterruptedException e) {
			fail(e.getLocalizedMessage());
		} catch (MidiUnavailableException e) {
			fail(e.getLocalizedMessage());
		}
	}
}