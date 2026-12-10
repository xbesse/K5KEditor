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

import java.awt.Color;
import java.util.ArrayList;

/**
 * This abstract class is used to serve as a color palette.
 * It caches Color object in an array. It is imutable.
 * 
 * @author Xavier Besse
 * @see ColorModel, GradientPalette
 */
public abstract class ColorPalette
{
	public final static Color DEFAULT_VALUE = Color.RED;
	public final static Color DEFAULT_BACKGROUND = Color.BLACK;
	
	private final Color background;
	private final Color value;
	
	/**
	 * An array containing the color of this palette.
	 */
	protected final ArrayList<Color> palette = new ArrayList<Color>();
	
	
	/**
	 * Constucts a new <code>ColorPalette</code> with the given parameters.
	 * 
	 * @param background - The backgound color. If null, sets it to DEFAULT_BACKGROUND
	 * @param value - The value color. If null, sets it to DEFAULT_VALUE
	 */
	protected ColorPalette( Color background, Color value )
	{
		if( background == null ) background = DEFAULT_BACKGROUND;
		if( value == null ) value = DEFAULT_VALUE;
		
		this.background = background;
		this.value = value;
	}
	
	/**
	 * Obtains a Color from the palette given the <code>index</code>.<p>
	 * 
	 * <code>Index</code> is a relative value comprised between 0 and 1.
	 * If <code>index</code> >= 1.0 returns the last <code>Color</code>.
	 *  If <code>index</code> < 0.0 returns <code>#get(0)</code>.
	 *  
	 * @param index - the relative color index. 
	 * @return the Color object at the specified index.
	 */
	public final Color get( double index )
	{
		int size = palette.size();
		
		if( index >= 1.0 ) return palette.get( size-1 );
		if( index < 0.0 ) return palette.get( 0 );
		
		return palette.get( (int)(size * index) );
	}
	
	
	/**
	 * Obtains the background color of this ColorPalette
	 * 
	 * @return - the Color of the background
	 */
	public final Color getBackground()
	{
		return background;
	}
	
	
	/**
	 * Obtains the value color of this ColorPalette
	 * 
	 * @return - the Color of the value
	 */
	public final Color getValue()
	{
		return value;
	}
}