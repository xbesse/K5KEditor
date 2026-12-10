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

import xc.sound.midi.sysexmanager.SysexBufferEvent;
import xc.sound.midi.sysexmanager.SysexBufferListener;


public class TestSysexBufferListener
implements SysexBufferListener
{
	int bufferStatus;
	
	public TestSysexBufferListener()
	{
		super();
	}

	/* (non-Javadoc)
	 * @see xazahouse.common.sound.midi.SysexBufferListener#bufferStatusChanged(xazahouse.common.sound.midi.SysexBufferEvent)
	 */
	public void bufferStatusChanged(SysexBufferEvent e)
	{
		bufferStatus = e.getBufferStatus();
	}
	
	
	public int getBufferStatus()
	{
		return bufferStatus;
	}
}
