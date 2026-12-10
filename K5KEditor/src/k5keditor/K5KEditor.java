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
package k5keditor;

import java.io.File;

import javax.sound.midi.MidiDevice;

import k5keditor.model.ModelManager;
import k5keditor.utils.Constant;
import k5keditor.view.MainWindow;
import xc.sound.midi.sysexmanager.SysexManager;
import xc.utils.XcLogger;

public final class K5KEditor {
	private K5KEditor() {
		// Creates a new library directory if not exists
		final File directory = new File(Constant.LIBRARY);
		if (!directory.exists() || !directory.isDirectory()) {
			directory.mkdir();
		}

		// Initialize Midi Channel
		Constant.MIDI_CHANNEL = parseIntOrDefault(Constant.getProp("midiChannel"), 0);

		// Initialize Receiver
		initializeMidiReceiver();

		// Initialize Midi Packet Size
		SysexManager.getInstance().setMidiPacketSize(
				parseIntOrDefault(Constant.getProp("midiPacketSize"), SysexManager.DEFAULT_PACKET_SIZE));

		// Initialize Midi Packet Delay
		SysexManager.getInstance().setMidiPacketDelay(
				parseIntOrDefault(Constant.getProp("midiPacketDelay"), (int) SysexManager.DEFAULT_PACKET_DELAY));

		// Initialize tone Model
		ModelManager.getInstance().newToneModel();
	}

	private void initializeMidiReceiver() {
		final String midiReceiver = Constant.getProp("midiReceiver");
		final MidiDevice.Info[] infos = SysexManager.getInstance().getExternalMidiDeviceInfo();

		if (infos == null || infos.length == 0) {
			XcLogger.warn(K5KEditor.class,
					"There is no external MIDI receiver available; keeping the fallback receiver");
			return;
		}

		if (midiReceiver == null) {
			SysexManager.getInstance().setReceiver(infos[0]);
		} else {
			for (final MidiDevice.Info info : infos) {
				if (midiReceiver.equalsIgnoreCase(info.getName())) {
					SysexManager.getInstance().setReceiver(info);
					break;
				}
			}
		}
	}

	private static int parseIntOrDefault(final String value, final int defaultValue) {
		try {
			return Integer.parseInt(value);
		} catch (final NumberFormatException e) {
			XcLogger.warn(K5KEditor.class, "Invalid integer property value '" + value + "'; using default "
					+ defaultValue);
			return defaultValue;
		}
	}

	public static void main(final String[] args) {
		new K5KEditor();
		MainWindow.main(args);
	}

	public static void exit() {
		System.exit(0);
	}
}
