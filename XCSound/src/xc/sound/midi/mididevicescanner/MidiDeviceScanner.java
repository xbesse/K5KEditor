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
package xc.sound.midi.mididevicescanner;

import java.util.ArrayList;
import java.util.List;

import javax.sound.midi.MidiDevice;

/**
 * 21 mars 2005
 * 
 * @author xavier Besse e-mail : xbesse@wanadoo.fr homepage :
 *         http://perso.wanadoo.fr/xazahouse TODO create JavaDoc
 */
public final class MidiDeviceScanner {
	private final List<ScannerListener> scannerListeners = new ArrayList<ScannerListener>();
	private final static MidiDeviceScanner INSTANCE = new MidiDeviceScanner();

	/**
	 * 
	 */
	private MidiDeviceScanner() {
	}

	public static MidiDeviceScanner getInstance() {
		return INSTANCE;
	}

	public MidiDevice.Info getExternalDevice(final byte manufacturerID, final byte deviceID) {
		return null;
	}

	public void addScannerListener(final ScannerListener listener) {
		scannerListeners.add(listener);
	}

	public void fireScannerChanged() {
		for (ScannerListener l : scannerListeners) {
			l.scannerStatusChanged(new ScannerEvent(1.));
		}
	}
}
