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

import xc.widget.event.ModelListener;


/**
 * The <code>Model</code> interface specifies the methods the
 *  <code>xazahouse.widget</code> classes will use to interrogate data model. <p>
 *
 *  The <code>xazahouse.widget</code> classes can be set up to display any data
 *  model which implements the 
 *  <code>Model</code> interface with a couple of lines of code:  <p>
 *  <pre>
 *  	Model myData = new MyModel(); 
 *  	Histogram histogram = new Histogram(myData, ... );
 *  </pre>
 *
 * @author Xavier Besse
 * @see Histogram, Spectrogram, Knob, ColorModel, IntegerModel
 * 
 * @param <T> - The data type handled
 */
public interface Model<T>
{
	/**
	 * Adds a listener to the list that is notified each time a change to the data model occurs.
	 * 
	 * @param l - the ModelListener
	 */
	void addModelListener( ModelListener l );
	
	
	/**
	 * Removes a listener from the list that is notified each time a change to the data model occurs.
	 * 
	 * @param l - the ModelListener
	 */
	void removeModelListener( ModelListener l );	
	
	
	/**
	 * Returns the data at <code>index</code>.
	 * 
	 * @param index - the data index
	 * @return the data Object at the specified index according to the parameterized type T
	 * @exception  ArrayIndexOutOfBoundsException if an invalid index was given
	 */
	T getData( int index );
	
	
	/**
	 * Returns the maximum value that <code>getData(int)</code> can return.
	 * Returns <code>null</code> if not applicable.
	 * 
	 * @return the maximum value this model can return.
	 * @see #getData(int)
	 */
	T getMaxDataValue();
	
	
	/**
	 * Obtains the size of this model. IE, the number of value
	 * @return - the size of this model
	 */
	int size();
}