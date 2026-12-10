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

import xc.widget.model.ColorModel;
import xc.widget.model.GradientPalette;
import junit.framework.Assert;
import junit.framework.TestCase;

public class ColorModelTestCase
extends TestCase
{

	/*
	 * Test method for 'xazahouse.widget.model.ColorModel.ColorModel(int)'
	 */
	public void testColorModelInt()
	{
		int size = 100;
		ColorModel model = new ColorModel(size);
		
		Assert.assertNotNull(model);
	}


	/*
	 * Test method for 'xazahouse.widget.model.ColorModel.ColorModel(int, ColorPalette)'
	 */
	public void testColorModelIntColorPalette()
	{
		int size = 100;
		ColorModel model = new ColorModel(size, GradientPalette.DEFAULT_GRADIENT);
		
		Assert.assertNotNull(model);
	}

	
	public void testColorModelIntColorPalette_Null()
	{
		int size = 100;
		ColorModel model = new ColorModel(size, null);
		
		Assert.assertNotNull(model);
		Assert.assertEquals( ColorModel.DEFAULT_COLOR_PALETTE, model.getData(0) );
	}
	
	
	public void testColorModelWithWrongSize()
	{
		int wrongSize = ColorModel.MINIMUM_SIZE - 1;
		
		ColorModel model = new ColorModel( wrongSize, GradientPalette.DEFAULT_GRADIENT );
		Assert.assertEquals( ColorModel.MINIMUM_SIZE, model.size() );
	}
	
	
	public void testAddModelListener()
	{	
		int size = 100;
		ColorModel model = new ColorModel(size);
		ModelListenerTest listener = new ModelListenerTest();
		
		model.addModelListener(listener);
		
		int index = 0;
		TestColorPalette palette = new TestColorPalette();
		model.setData( index, palette );
		
		Assert.assertEquals( palette.getValue(), model.getData(index).getValue() );
	}
	
	
	public void testAddModelListener_WithNull()
	{
		int size = 100;
		ColorModel model = new ColorModel(size);
		model.addModelListener(null);
		model.setData(0, new TestColorPalette() );
	}


	public void testRemoveModelListener()
	{
		int size = 100;
		ColorModel model = new ColorModel(size);
		ModelListenerTest listener = new ModelListenerTest();
		
		model.addModelListener(listener);
		model.removeModelListener(listener);
		
		Assert.assertNull( listener.getEvent() );
	}
	
	
	public void testRemoveModelListener_WithNull()
	{
		int size = 100;
		ColorModel model = new ColorModel(size);
		ModelListenerTest listener = new ModelListenerTest();
		
		model.addModelListener(listener);
		model.removeModelListener(null);
		
		model.setData(0, new TestColorPalette() );
	}



	/*
	 * Test method for 'xazahouse.widget.model.ColorModel.setData(int, ColorPalette)'
	 */
	public void testSetData()
	{
		int size = 100;
		ColorModel model = new ColorModel(size);
		int index = 0;
		TestColorPalette palette = new TestColorPalette();
		model.setData( index, palette );
		
		Assert.assertEquals( palette.getValue(), model.getData(index).getValue() );
	}


	/*
	 * Test method for 'xazahouse.widget.model.ColorModel.getData(int)'
	 */
	public void testGetData()
	{
		int size = 100;
		ColorModel model = new ColorModel(size);
		int index = 0;
		TestColorPalette palette = new TestColorPalette();
		model.setData( index, palette );
		
		Assert.assertEquals( palette.getValue(), model.getData(index).getValue() );
	}


	/*
	 * Test method for 'xazahouse.widget.model.ColorModel.getMaxDataValue()'
	 */
	public void testGetMaxDataValue()
	{
		int size = 100;
		ColorModel model = new ColorModel(size);
		
		Assert.assertNull( model.getMaxDataValue() );
	}


	/*
	 * Test method for 'xazahouse.widget.model.ColorModel.size()'
	 */
	public void testSize()
	{
		int size = 100;
		ColorModel model = new ColorModel(size);
		
		Assert.assertEquals( size, model.size() );
	}

}
