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

import java.util.EventListener;

/**
 * The SysexBufferListener interface should be implemented by classes whose
 * instances need to be notified when a SysexMessage was added or removed to to
 * the SysexManager's queue. To register a SysexBufferListener object to receive
 * such notifications, invoke the addSysexBufferListener method of SysexManager.
 * 
 * @author Xavier Besse
 * @version 1.0.0
 */
public interface ScannerListener extends EventListener {
	/**
	 * Invoked when a SysexMessage was added or removed to the buffer queue.
	 */
	void scannerStatusChanged(ScannerEvent scannerEvent);
}
