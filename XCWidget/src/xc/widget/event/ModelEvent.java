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

import java.util.EventObject;

import xc.widget.model.Model;


/**
 * ModelEvent is used to notify interested parties that data has changed.
 * 
 * @author Xavier Besse
 * @see EventObject, ModelListener
 */
public final class ModelEvent
extends EventObject
{
	private static final long serialVersionUID = 1L;
	private final int index;
	
	/**
	 * Contructs a ModelEvent that is initialized with the given source and index.
	 * @param <T>
	 * 
	 * @param source - the histogramModel from witch a data has changed
	 * @param index - the index of the data that changed
	 */
	public <T> ModelEvent( Model<T> source, int index )
	{
		super( source );
		this.index = index;
	}
	
	
	/**
	 * Obtains the index of the changed data
	 * 
	 * @return - the index of the data
	 */
	public int getIndex()
	{
		return index;
	}
}