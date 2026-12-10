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
package xc.widget.model.test;

import java.awt.Color;

import xc.widget.model.ColorPalette;
import xc.widget.model.GradientPalette;
import junit.framework.Assert;
import junit.framework.TestCase;

/**
 * @author xavier Besse
 * @version 1.0.0
 */
public class GradientPaletteTestCase 
extends TestCase
{	
	public void testGradientPaletteWithWrongSize()
	{
		Color c1 = new Color( 0, 0, 0 );
		Color c2 = new Color( 255, 255, 255 );
		int wrongSize = 0;
		ColorPalette palette = new GradientPalette( c1, c2, c1, c2, wrongSize );
		palette.get(0);
	}
	
	
	public void testGradientPaletteWithNullColor()
	{
		Color c1 = new Color( 0, 0, 0 );
		Color c2 = new Color( 255, 255, 255 );
		ColorPalette palette = new GradientPalette( c1, c2, null, null, 256 );
		
		Assert.assertEquals( GradientPalette.DEFAULT_LOWER_COLOR, palette.get(0) );
		Assert.assertEquals( GradientPalette.DEFAULT_UPPER_COLOR, palette.get(1) );
	}
	
	
	public void testGet()
	{
		Color c1 = new Color( 0, 0, 0 );
		Color c2 = new Color( 255, 255, 255 );
		ColorPalette palette = new GradientPalette( c1, c2, c1, c2, 256 );
		
		Assert.assertEquals( 127, palette.get( .5 ).getRed() );
	}
	
	
	public void testGetBackground()
	{
		Color c1 = new Color( 0, 0, 0 );
		Color c2 = new Color( 255, 255, 255 );
		ColorPalette palette = new GradientPalette( c1, c2, c1, c2, 256 );
		
		Assert.assertEquals( c1.getRed(), palette.getBackground().getRed() );
	}
	
	
	public void testGetValue()
	{
		Color c1 = new Color( 0, 0, 0 );
		Color c2 = new Color( 255, 255, 255 );
		ColorPalette palette = new GradientPalette( c1, c2, c1, c2, 256 );
		
		Assert.assertEquals( c2.getRed(), palette.getValue().getRed() );
	}
}