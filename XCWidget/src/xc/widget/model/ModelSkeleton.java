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
package xc.widget.model;

import java.util.ArrayList;

import xc.widget.event.ModelEvent;
import xc.widget.event.ModelListener;


/**
 * This is a basic skeleton class to implement </code>Model</code>
 * 
 * @author Xavier Besse
 * @see Model
 */
public abstract class ModelSkeleton<T>
implements Model<T>
{
	final ArrayList<ModelListener> listeners = new ArrayList<ModelListener>();
	int size;
	T[] data;
	
	ModelSkeleton(){}
	
	
	/**
	 * @see Model#getData(int)
	 */
	public final T getData( int index )
	{
		return data[index];
	}
	
	
	/**
	 * Sets data at the given <code>index</code> with the given <code>value</code>.
	 * Do nothing if <code>value</code> is null.
	 * This method can be override to test value 
	 * 
	 * @param index - the index of the data to change
	 * @param palette - the new value of type T
	 * @exception  ArrayIndexOutOfBoundsException if an invalid index was given
	 */
	public void setData( int index, T value )
	{
		if( value == null ) return;
		data[index] = value;
		fireDataChanged( new ModelEvent( this, index ) );
	}
	
	
	/**
	 * @see Model#addModelListener(ModelListener)
	 */
	public final void addModelListener( ModelListener l )
	{
		if( l != null ) listeners.add( l );
	}
	
	
	/**
	 * @see Model#removeModelListener(ModelListener)
	 */
	public final void removeModelListener( ModelListener l )
	{
		listeners.remove( l );
	}
	
	
	/**
	 * @see Model#size()
	 */
	public final int size()
	{
		return size;
	}
	
	
	/**
	 * Informs all registered listeners that a change was made.
	 * 
	 * @param event - the event to send to each listener.
	 */
	final void fireDataChanged( ModelEvent event )
	{
		for( ModelListener l: listeners )
		{
			l.dataChanged( event );
		}
	}
}