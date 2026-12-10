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
import xc.widget.model.IntegerModel;
import junit.framework.Assert;
import junit.framework.TestCase;

/**
 * @author xavier Besse
 * @version 
 */
public class IntegerModelTestCase 
extends TestCase
{		
	ColorPalette palette = new GradientPalette( new Color(0,0,0), new Color(255, 255, 255), new Color(0,0,0), new Color(255, 255, 255), 10 );
	
	public void testHistogramModel()
	{
		int size = 100;
		int maxValue = 100;
		Integer[] values = new Integer[size];
		for( int i = 0; i < size; i++ )
			values[i] = i;
		
		IntegerModel model = new IntegerModel( values, maxValue );
		Assert.assertNotNull( model );
	}
	
	
	public void testHistogramModel_WithNull()
	{
		IntegerModel model = null;
		try
		{
			model = new IntegerModel( null, 100 );
			fail();
		}
		catch( NullPointerException e )
		{
			Assert.assertNull( model );
		}
	}
	
	
	public void testHistogramModel_Size()
	{
		int size = 100;
		int maxValue = 100;
		IntegerModel model = new IntegerModel( size, maxValue );
		Assert.assertNotNull( model );
	}
	
	
	public void testHistogramModel_WithBigValue()
	{
		int size = 100;
		int maxValue = 100;
		Integer[] values = new Integer[size];
		
		int offset = 20;
		for( int i = 0; i < size; i++ )
		{
			values[i] = i + offset;
		}
		
		IntegerModel model = new IntegerModel( values, maxValue );
		Assert.assertEquals( maxValue, (int)model.getData(99) );
	}
	
	
	public void testAddHistogramModelListener()
	{	
		int size = 100;
		int maxValue = 100;
		
		IntegerModel model = new IntegerModel( size, maxValue );
		ModelListenerTest listener = new ModelListenerTest();
		
		model.addModelListener(listener);
		
		int value = 50;
		model.setData( 0, value );
		
		Assert.assertEquals( value, (int)model.getData( listener.getEvent().getIndex() ) );
	}
	
	
	public void testAddHistogramModelListener_WithNull()
	{
		int size = 100;
		int maxValue = 100;
		IntegerModel model = new IntegerModel( size, maxValue );
		model.addModelListener(null);
		model.setData( 0, 50 );
	}


	public void testRemoveHistogramModelListener()
	{
		int size = 100;
		int maxValue = 100;
		IntegerModel model = new IntegerModel( size, maxValue );
		ModelListenerTest listener = new ModelListenerTest();
		
		model.addModelListener(listener);
		model.removeModelListener(listener);
		
		model.setData( 0, 50 );
		
		Assert.assertNull( listener.getEvent() );
	}
	
	
	public void testRemoveHistogramModelListener_WithNull()
	{
		int size = 100;
		int maxValue = 100;
		IntegerModel model = new IntegerModel( size, maxValue );
		ModelListenerTest listener = new ModelListenerTest();
		
		model.addModelListener(listener);
		model.removeModelListener(null);
		
		model.setData( 0, 50 );
	}


	public void testGetLine()
	{
		int size = 100;
		int maxValue = 100;
		IntegerModel model = new IntegerModel( size, maxValue );
		Assert.assertEquals( 0, (int)model.getData(50) );
	}

	
	public void testGetLine_OutOfRange()
	{
		int size = 100;
		int maxValue = 100;
		IntegerModel model = new IntegerModel( size, maxValue );
		
		try
		{
			int negativeValue = -100;
			model.getData(negativeValue);
			fail();
		}
		catch( ArrayIndexOutOfBoundsException e ){}
		
		try
		{
			model.getData( model.size() + 1 );
			fail();
		}
		catch( ArrayIndexOutOfBoundsException e ){}
	}
	
	
	public void testSetLine()
	{
		int size = 100;
		int maxValue = 100;
		IntegerModel model = new IntegerModel( size, maxValue );
		
		int index = 0;
		int value = 100;
		model.setData( index, value );
		
		Assert.assertEquals( value, (int)model.getData(index) );
	}
	
	
	public void testSetLine_WithWrongIndex()
	{
		int size = 100;
		int maxValue = 100;
		IntegerModel model = new IntegerModel( size, maxValue );
		
		try
		{
			int negativeIndex = -1;
			model.setData( negativeIndex, 50 );
			fail();
		}
		catch( ArrayIndexOutOfBoundsException e ){}
		
		try
		{
			int tooBigIndex = model.getMaxDataValue();
			model.setData( tooBigIndex, 50 );
			fail();
		}
		catch( ArrayIndexOutOfBoundsException e ){}
	}
	
	
	public void testSetLine_TooBigValue()
	{
		int size = 100;
		int maxValue = 100;
		IntegerModel model = new IntegerModel( size, maxValue );
		
		int tooBigValue = model.getMaxDataValue() + 1;
		int index = 0;
		model.setData( 0, tooBigValue );
		
		Assert.assertEquals( model.getMaxDataValue().intValue(), (int)model.getData(index) );
	}
	
	
	public void testSetLine_NegativeValue()
	{
		int size = 100;
		int maxValue = 100;
		IntegerModel model = new IntegerModel( size, maxValue );
		
		int negativeValue = -1;
		int index = 0;
		model.setData( 0, negativeValue );
		
		Assert.assertEquals( 0, (int)model.getData(index) );
	}
	
	
	public void testDataWithNullData()
	{
		int size = 100;
		int maxValue = 100;
		IntegerModel model = new IntegerModel( size, maxValue );
		
		int index = 0;
		model.setData( 0, null );
		
		Assert.assertEquals( 0, (int)model.getData(index) );
	}
	

	public void testSize()
	{
		int size = 100;
		int maxValue = 50;
		IntegerModel model = new IntegerModel( size, maxValue );
		
		Assert.assertEquals( size, model.size() );
	}


	public void testGetMaximumValue()
	{
		int maxValue = 100;
		IntegerModel model = new IntegerModel( 100, maxValue );
		
		Assert.assertEquals( maxValue, model.getMaxDataValue().intValue() );
	}
}
