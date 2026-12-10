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


/**
 * This is an implementation of <code>Model</code> that
 * is parameterized with <code>Envelope</code>
 * 
 * @author Xavier Besse
 * @see Model, Envelope
 */
public final class SpectrogramModel
extends ModelSkeleton<Envelope>
{
	public final static int DEFAULT_SIZE = 1;
	
	
	/**
	 * Constructs a default <code>SpectrogramModel</code> with <code>DEFAULT_SIZE</code>.
	 * Each <code>Envelope</code> is default. 
	 */
	public SpectrogramModel()
	{
		this( null );
	}
	
	
	/**
	 * Constructs a new <code>SpectrogramModel</code> 
	 * that is initialized with the given <code>envelopes</code>.
	 * If <code>envelopes</code> is <code>null</code> 
	 * then constructs e default <code>SpectrogramModel</code>.
	 * If any Envelope in the array are null then initializes with en default Envelope.
	 *  
	 * @param envelopes - an Envelope array.
	 */
	public SpectrogramModel( Envelope[] envelopes )
	{	
		if( envelopes == null ) 
		{
			envelopes = new Envelope[DEFAULT_SIZE];
		}
		
		size = envelopes.length;
		data = new Envelope[size];
		
		for( int i = 0; i < size; i++ )
		{
			data[i] = envelopes[i];
			if( envelopes[i] == null ) data[i] = new Envelope();
		}
	}
	

	/**
	 * @see Model#getMaxDataValue()
	 */
	public Envelope getMaxDataValue()
	{
		return null;
	}
}