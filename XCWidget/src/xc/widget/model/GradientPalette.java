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

/**
 * This is an implementation of <code>ColorPalette</code> that use a fading palette
 * 
 * @author Xavier Besse
 * @see ColorPalette
 */
public final class GradientPalette
extends ColorPalette
{
	/**
	 * The default gradient size
	 */
	public final static int DEFAULT_SIZE = 256;
	public final static Color DEFAULT_LOWER_COLOR = Color.BLACK;
	public final static Color DEFAULT_UPPER_COLOR = Color.WHITE;
	
	/**
	 * A <code>GradientPalette</code> that fade from black to white 
	 * with a size of <code>DEFAULT_SIZE</code>
	 */
	public final static GradientPalette DEFAULT_GRADIENT = new GradientPalette( Color.BLACK, Color.RED, Color.BLACK, Color.WHITE, DEFAULT_SIZE );
	
	/**
	 * Constructs a new <code>GradientPalette</code> where colors fade from <code>lowerColor</code>
	 * to <code>upperColor</code>. If one of these colors is null then defaulting to default color.
	 * Size must be at least 1 if not sets it to <code>DEFAULT_SIZE</code>
	 * 
	 * @author Xavier Besse
	 * 
	 * @param lowerColor - the lowerColor
	 * @param upperColor - the upperColor
	 * @param size - the number of Color in this GradientPalette 
	 */
	public GradientPalette( Color background, Color value, Color lowerColor, Color upperColor, int size )
	{
		super( background, value );
		
		//verify entries
		if( lowerColor == null ) lowerColor = DEFAULT_LOWER_COLOR;
		if( upperColor == null ) upperColor = DEFAULT_UPPER_COLOR;
		if( size < 1 ) size = DEFAULT_SIZE;
		
		int lowerRed = lowerColor.getRed();
		int lowerGreen = lowerColor.getGreen();
		int lowerBlue = lowerColor.getBlue();
		
		int redLength = upperColor.getRed() - lowerRed;
		int greenLength = upperColor.getGreen() - lowerGreen;
		int blueLength = upperColor.getBlue() - lowerBlue;
		
		double redFactor = (double)redLength/size;
		double greenFactor = (double)greenLength/size;
		double blueFactor = (double)blueLength/size;
		
		for( int i = 0; i < size; i++ )
		{
			int workingRed = lowerRed + (int)(i*redFactor);
			int workingGreen = lowerGreen + (int)(i*greenFactor);
			int workingBlue = lowerBlue + (int)(i*blueFactor);
			
			palette.add( new Color( workingRed, workingGreen, workingBlue ) );
		}
		
		palette.add( upperColor );
	}
}