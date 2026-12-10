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
package xc.widget.test;

import xc.widget.Knob;
import xc.widget.event.ModelEvent;
import xc.widget.model.ColorPalette;
import xc.widget.model.GradientPalette;
import xc.widget.model.IntegerModel;
import xc.widget.model.Model;
import junit.framework.Assert;
import junit.framework.TestCase;

public class KnobTestCase
extends TestCase
{
	int modelSize;
	int maxValue;
	int knobSize;
	int dataIndex;
	Model<Integer> model = null;
	ColorPalette palette = null;
	
	
	protected @Override void setUp()
	{
		modelSize = 100;
		maxValue = 150;
		knobSize = 50;
		dataIndex = 0;
		palette = GradientPalette.DEFAULT_GRADIENT;
		model = new IntegerModel( modelSize, maxValue );
	}
	/*
	 * Test method for 'xazahouse.widget.Knob.Knob()'
	 */
	public void testKnob()
	{
		Knob knob = new Knob();
		
		Assert.assertNotNull(knob);
	}


	/*
	 * Test method for 'xazahouse.widget.Knob.Knob(int, Model<Integer>, ColorPalette, int)'
	 */
	public void testKnobIntModelOfIntegerColorPaletteInt()
	{
		Knob knob = new Knob( model, GradientPalette.DEFAULT_GRADIENT, knobSize, dataIndex );
		
		Assert.assertNotNull(knob);
	}
	
	
	public void testKnob_With_Null_Model()
	{
		Knob knob = new Knob( null, GradientPalette.DEFAULT_GRADIENT, knobSize, dataIndex );
		
		Assert.assertNotNull(knob);
	}
	
	
	public void testKnob_With_Null_Palette()
	{
		Knob knob = new Knob( model, null, knobSize, dataIndex );
		
		Assert.assertNotNull(knob);
	}
	
	
	public void testKnob_With_Wrong_Size()
	{
		int wrongSize = -1;
		Knob knob = new Knob( model , GradientPalette.DEFAULT_GRADIENT, wrongSize, dataIndex );
		
		Assert.assertNotNull(knob);
	}
	
	
	public void testKnob_With_Wrong_DataIndex()
	{
		int wrongDataIndex = -1;
		try
		{
			new Knob( model , GradientPalette.DEFAULT_GRADIENT, knobSize, wrongDataIndex );
			fail();
		}
		catch( ArrayIndexOutOfBoundsException e ){}
	}

	/*
	 * Test method for 'xazahouse.widget.Knob.getDataModel()'
	 */
	public void testGetDataModel()
	{
		Knob knob = new Knob( model, GradientPalette.DEFAULT_GRADIENT, knobSize, dataIndex );
		
		Assert.assertEquals( model, knob.getDataModel() );
	}


	/*
	 * Test method for 'xazahouse.widget.Knob.setDataModel(Model<Integer>)'
	 */
	public void testSetDataModel()
	{
		Knob knob = new Knob( model, GradientPalette.DEFAULT_GRADIENT, knobSize, dataIndex );
		
		int modelSize = 100;
		int maxValue = 150;
		Model<Integer> model = new IntegerModel( modelSize, maxValue );
		knob.setDataModel(model);
		
		Assert.assertEquals( model, knob.getDataModel() );
	}

	
	public void testSetDataModel_Null()
	{
		Knob knob = new Knob( model, GradientPalette.DEFAULT_GRADIENT, knobSize, dataIndex );
		
		try
		{
			knob.setDataModel(null);
		}
		catch( Exception e )
		{
			fail(e.getMessage());
		}
	}
	
	/*
	 * Test method for 'xazahouse.widget.Knob.getDataIndex()'
	 */
	public void testGetDataIndex()
	{
		Knob knob = new Knob( model, GradientPalette.DEFAULT_GRADIENT, knobSize, dataIndex );
		
		Assert.assertEquals( dataIndex, knob.getDataIndex() );
	}


	/*
	 * Test method for 'xazahouse.widget.Knob.setDataIndex(int)'
	 */
	public void testSetDataIndex()
	{
		Knob knob = new Knob( model, GradientPalette.DEFAULT_GRADIENT, knobSize, dataIndex );
		int dataIndex = this.dataIndex+1;
		knob.setDataIndex(dataIndex);
		
		Assert.assertEquals( dataIndex, knob.getDataIndex() );
	}

	
	public void testSetDataIndex_Out_Of_Range()
	{
		Knob knob = new Knob( model, GradientPalette.DEFAULT_GRADIENT, knobSize, dataIndex );
		
		int dataIndex = -1;
		
		try
		{
			knob.setDataIndex(dataIndex);
			fail();
		}
		catch( ArrayIndexOutOfBoundsException e ){}
	}
	
	
	/*
	 * Test method for 'xazahouse.widget.Knob.getMinimumSize()'
	 */
	public void testGetMinimumSize()
	{
		Knob knob = new Knob( model, GradientPalette.DEFAULT_GRADIENT, knobSize, dataIndex );
		Assert.assertEquals( knobSize, (int)knob.getMinimumSize().getWidth() );
	}


	/*
	 * Test method for 'xazahouse.widget.Knob.getPreferredSize()'
	 */
	public void testGetPreferredSize()
	{
		Knob knob = new Knob( model, GradientPalette.DEFAULT_GRADIENT, knobSize, dataIndex );
		Assert.assertEquals( knobSize, (int)knob.getPreferredSize().getHeight() );
	}


	/*
	 * Test method for 'xazahouse.widget.Knob.getMaximumSize()'
	 */
	public void testGetMaximumSize()
	{
		Knob knob = new Knob( model, GradientPalette.DEFAULT_GRADIENT, knobSize, dataIndex );
		Assert.assertEquals( knobSize, (int)knob.getMaximumSize().getWidth() );
	}


	/*
	 * Test method for 'xazahouse.widget.Knob.dataChanged(ModelEvent)'
	 */
	public void testDataChanged()
	{
		Knob knob = new Knob( model, GradientPalette.DEFAULT_GRADIENT, knobSize, dataIndex );
		ModelEvent event = new ModelEvent(model,dataIndex);
		knob.dataChanged(event);
	}
	
	
	public void testSetGetPrecision()
	{
		Knob knob = new Knob( model, GradientPalette.DEFAULT_GRADIENT, knobSize, dataIndex );
		
		int precision = 100;
		knob.setPrecision( 100 );
		
		Assert.assertEquals( precision, knob.getPrecision() );
	}
	
	
	public void testSetWrongPrecision()
	{
		Knob knob = new Knob( model, GradientPalette.DEFAULT_GRADIENT, knobSize, dataIndex );
		
		int wrongPrecision = Knob.MINIMUM_PRECISION - 1;
		knob.setPrecision( wrongPrecision );
		
		Assert.assertEquals( Knob.DEFAULT_PRECISION, knob.getPrecision() );
	}
}