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

import javax.sound.midi.MidiDevice;
import javax.sound.midi.spi.MidiDeviceProvider;

/**
 * A Virtual MIDI Device provider for testing purpose. It provides a
 * VirtualMidiDevice
 * 
 * @author Xavier Besse.
 * @version 1.0.0
 */
public final class VirtualMidiDeviceProvider extends MidiDeviceProvider {
	private final static MidiDevice VIRTUAL_DEVICE = new VirtualMidiDevice();
	private final static MidiDevice NULL_DEVICE = new NullMidiDevice();

	@Override
	public MidiDevice getDevice(final MidiDevice.Info info) throws IllegalArgumentException {
		MidiDevice device = NULL_DEVICE;

		if (info != null) {
			if (info.equals(VIRTUAL_DEVICE.getDeviceInfo())) {
				device = VIRTUAL_DEVICE;
			}
			if (info.equals(NULL_DEVICE.getDeviceInfo())) {
				device = NULL_DEVICE;
			}

			return device;
		}

		throw new IllegalArgumentException();
	}

	@Override
	public MidiDevice.Info[] getDeviceInfo() {
		return new MidiDevice.Info[] { VIRTUAL_DEVICE.getDeviceInfo(), NULL_DEVICE.getDeviceInfo() };
	}
}