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
package xc.widget.event;

import java.util.EventListener;


/**
 * The <code>ModelListener</code> interface should be implemented by classes
 * whose instances need to be notified when a data was changed in an Model.
 * To register a <code>ModelListener</code> object to receive such 
 * notifications, invoke the <code>addModelListener</code> method of a <code>Model</code>.
 * 
 * @author Xavier Besse
 * @see EventListener, ModelEvent
 */
public interface ModelListener
extends EventListener
{
	/**
	 * Invoked when data has changed in a <code>Model</code>.
	 */
	void dataChanged( ModelEvent event );
}