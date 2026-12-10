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
import junit.framework.Assert;
import junit.framework.TestCase;

/**
 * @author xavier Besse
 * @version 1.0.0
 */
public class ColorPaletteTestCase 
extends TestCase
{
	public void testGet()
	{
		ColorPalette palette = new TestColorPalette();
		Color c = palette.get( .5 );
		
		Assert.assertEquals( 50, c.getRed() );
	}
	
	
	public void testGet_OutOfRange()
	{
		ColorPalette palette = new TestColorPalette();
		
		Color c = palette.get( -0.1 );
		Assert.assertEquals( 0, c.getRed() );
		c = palette.get( 1.1 );

		Assert.assertEquals( 99, c.getRed() );
	}
	
	
	public void testGetBackground()
	{
		ColorPalette palette = new TestColorPalette();
		Color c = palette.getBackground();
		
		Assert.assertEquals( 0, c.getRed() );
	}
	
	
	public void testGetValue()
	{
		ColorPalette palette = new TestColorPalette();
		Color c = palette.getValue();
		
		Assert.assertEquals( 255, c.getRed() );
	}
}
