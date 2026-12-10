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

import java.util.List;

import javax.sound.midi.MidiDevice;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.MidiUnavailableException;
import javax.sound.midi.Receiver;
import javax.sound.midi.Transmitter;

import junit.framework.TestCase;

import org.junit.Before;
import org.junit.Test;

import xc.sound.midi.virtualmididevice.VirtualReceiver;

public class VirtualMIDIDeviceTestCase extends TestCase {
	public VirtualMIDIDeviceTestCase(String name) {
		super(name);
	}

	public void testGetTransmitter() {
		try {
			virtualDevice.getTransmitter();
			fail("MidiUnavailableException not thrown");
		} catch (Exception e) {
		}
	}

	public void testGetTransmitters() {
		List<Transmitter> transmitters = virtualDevice.getTransmitters();
		assertEquals(0, transmitters.size());
	}

	public void testGetMaxTransmitters() {
		assertEquals(0, virtualDevice.getMaxTransmitters());
	}

	@Test
	public void testGetReceiver() {
		try {
			Receiver receiver = virtualDevice.getReceiver();
			assertTrue(receiver instanceof VirtualReceiver);
		} catch (MidiUnavailableException e) {
		}
	}

	@Test
	public void testGetReceivers() {
		List<Receiver> receivers = virtualDevice.getReceivers();
		assertEquals(1, receivers.size());
		assertTrue(receivers.get(0) instanceof VirtualReceiver);
	}

	@Test
	public void testGetReceiversAfterClosingReceiver() {
		try {
			Receiver receiver = virtualDevice.getReceiver();
			receiver.close();
		} catch (MidiUnavailableException e) {
		}

		List<Receiver> receivers = virtualDevice.getReceivers();
		assertEquals(0, receivers.size());
	}

	@Test
	public void testGetMaxReceivers() {
		assertEquals(1, virtualDevice.getMaxReceivers());
	}

	@Test
	public void testGetDeviceInfo() {
		MidiDevice.Info info = virtualDevice.getDeviceInfo();
		assertTrue(info.getName().equalsIgnoreCase("Virtual Midi Device"));
		assertTrue(info.getVendor().equalsIgnoreCase("Xazahouse"));
		assertTrue(info.getVersion().equalsIgnoreCase("1.1"));
		assertTrue(info.getDescription().equalsIgnoreCase("Device for testing purpose"));
	}

	@Test
	public void testGetMicrosecondPosition() {
		assertEquals(-1, virtualDevice.getMicrosecondPosition());
	}

	@Test
	public void testIsOpenByDefault() {
		assertTrue(virtualDevice.isOpen());
	}

	@Test
	public void testClose() {
		virtualDevice.close();
		assertFalse(virtualDevice.isOpen());
	}

	@Test
	public void testOpen() {
		if (virtualDevice.isOpen())
			virtualDevice.close();

		try {
			virtualDevice.open();
			assertTrue(virtualDevice.isOpen());
		} catch (MidiUnavailableException e) {
			fail(e.getLocalizedMessage());
		}
	}

	MidiDevice virtualDevice = null;

	@Before
	@Override
	protected void setUp() {
		MidiDevice.Info[] infos = MidiSystem.getMidiDeviceInfo();

		if (virtualDevice != null) {
			// TODO Empty recceiver
			return;
		}

		try {
			for (MidiDevice.Info anInfo : infos) {
				if (anInfo.getName().equalsIgnoreCase("Virtual Midi Device")) {
					virtualDevice = MidiSystem.getMidiDevice(anInfo);
					break;
				}
			}
			assertNotNull(virtualDevice);
		} catch (Exception e) {
			fail(e.getLocalizedMessage());
		}
	}
}