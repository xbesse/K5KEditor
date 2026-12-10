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

import javax.sound.midi.MidiDevice;

import junit.framework.TestCase;

import org.junit.Test;

import xc.sound.midi.virtualmididevice.VirtualMidiDevice;
import xc.sound.midi.virtualmididevice.VirtualMidiDeviceProvider;

public class VirtualMidiDeviceProviderTestCase extends TestCase {
	public VirtualMidiDeviceProviderTestCase(String name) {
		super(name);
	}

	VirtualMidiDeviceProvider provider = new VirtualMidiDeviceProvider();

	public void testGetDeviceInfoLength() {
		MidiDevice.Info[] info = provider.getDeviceInfo();
		assertEquals(2, info.length);
	}

	public void testGetDeviceInfo() {
		MidiDevice.Info[] info = provider.getDeviceInfo();
		assertTrue(info[0].getName().equalsIgnoreCase("Virtual Midi Device"));
		assertTrue(info[0].getVendor().equalsIgnoreCase("Xazahouse"));
		assertTrue(info[0].getVersion().equalsIgnoreCase("1.1"));
		assertTrue(info[0].getDescription().equalsIgnoreCase("Device for testing purpose"));
	}

	public void testGetDevice() {
		MidiDevice device = provider.getDevice(provider.getDeviceInfo()[0]);

		assertTrue(device instanceof VirtualMidiDevice);
	}

	@Test(expected = IndexOutOfBoundsException.class)
	public void testGetDeviceThrowsIllegalArgumentException() {
		try {
			provider.getDevice(null);
			fail("Must return an IllegalArgumentException");
		} catch (IllegalArgumentException e) {
		}
	}
}