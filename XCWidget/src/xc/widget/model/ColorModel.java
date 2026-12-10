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
 * is parameterized with <code>ColorPalette</code>
 * 
 * @author Xavier Besse
 * @see Model, ColorPalette
 */
public final class ColorModel
extends ModelSkeleton<ColorPalette>
{
	/**
	 * the default color palette
	 */
	public final static ColorPalette DEFAULT_COLOR_PALETTE = GradientPalette.DEFAULT_GRADIENT;
	public final static int MINIMUM_SIZE = 1;
	
	
	/**
	 * Constructs a new <code>ColorModel</code> using the given size and <code>DEFAULT_COLOR_PALETTE</code>
	 * 
	 * @author Xavier Besse
	 * 
	 * @param size - the number of ColorPalette in this ColorModel 
	 */
	public ColorModel( int size )
	{
		this( size, DEFAULT_COLOR_PALETTE );
	}
	
	
	/**
	 * Constructs a new <code>ColorModel</code> given the size and the color palette.
	 * Initializes each index with the given palette. If palette is null, uses <code>DEFAULT_COLOR_PALETTE</code> 
	 * @param size - the number of ColorPalette in this ColorModel 
	 * @param palette - the color palette.
	 */
	public ColorModel( int size, ColorPalette palette )
	{
		//Test size
		if( size < MINIMUM_SIZE ) size = MINIMUM_SIZE;
		this.size = size;
		
		//Test and initialize palette
		if( palette == null ) palette = DEFAULT_COLOR_PALETTE;
		data = new ColorPalette[size];
		
		//Set palette value
		for( int i = 0; i < size; i++ )
		{
			data[i] = palette;
		} 
	}
	
	
	/**
	 * @see Model#getMaxDataValue()
	 */
	public ColorPalette getMaxDataValue()
	{
		return null;
	}
}