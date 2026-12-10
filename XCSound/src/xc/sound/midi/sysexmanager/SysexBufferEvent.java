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

import java.util.EventObject;

/**
 * SysexBufferEvent is used to notify interested parties that the buffer of
 * SysexManager has changed.
 * 
 * @author Xavier Besse.
 * @version 1.0.0
 */
public final class SysexBufferEvent extends EventObject {
	private static final long serialVersionUID = 1L;
	private final int bufferStatus;

	/**
	 * Constructs a new SysexBufferEvent.
	 * 
	 * @param bufferStatus
	 *            - The number of SysexMessage in the buffer queue.
	 */
	SysexBufferEvent(final int bufferStatus) {
		super(SysexManager.getInstance());
		this.bufferStatus = bufferStatus;
	}

	/**
	 * Gets a number representing the current buffer status.
	 * 
	 * @return an int representing the number of SysexMessage waiting in the
	 *         buffer queue.
	 */
	public int getBufferStatus() {
		return bufferStatus;
	}
}