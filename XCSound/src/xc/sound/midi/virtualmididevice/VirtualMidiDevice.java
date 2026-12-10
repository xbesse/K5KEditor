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

package xc.sound.midi.virtualmididevice;

import java.util.ArrayList;
import java.util.List;

import javax.sound.midi.MidiDevice;
import javax.sound.midi.MidiUnavailableException;
import javax.sound.midi.Receiver;
import javax.sound.midi.Transmitter;

/**
 * A Virtual MIDI device for testing purpose. Only includes a VirtualReceiver
 * 
 * @author Xavier Besse.
 * @version 1.0.0
 */
public final class VirtualMidiDevice implements MidiDevice {
	private boolean available = true;
	private final VirtualReceiver receiver = new VirtualReceiver();
	private final MidiDevice.Info info = new VirtualInfo();

	private class VirtualInfo extends MidiDevice.Info {
		public VirtualInfo() {
			super("Virtual Midi Device", "Xazahouse", "Device for testing purpose", "1.1");
		}
	}

	public void close() {
		available = false;
		receiver.close();
	}

	public MidiDevice.Info getDeviceInfo() {
		return info;
	}

	public int getMaxReceivers() {
		return 1;
	}

	public List<Receiver> getReceivers() {
		final ArrayList<Receiver> list = new ArrayList<Receiver>();
		if (receiver.isOpen()) {
			list.add(receiver);
		}
		return list;
	}

	public List<Transmitter> getTransmitters() {
		return new ArrayList<Transmitter>();
	}

	public int getMaxTransmitters() {
		return 0;
	}

	public long getMicrosecondPosition() {
		return -1L;
	}

	public Receiver getReceiver() {
		receiver.open();
		return receiver;
	}

	public Transmitter getTransmitter() throws MidiUnavailableException {
		throw new MidiUnavailableException("This device does not have any transmitters");
	}

	public boolean isOpen() {
		return available;
	}

	public void open() {
		available = true;
	}
}