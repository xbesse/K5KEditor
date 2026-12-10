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

import java.awt.Dimension;
import java.awt.Rectangle;

import xc.widget.Histogram;
import xc.widget.model.ColorModel;
import xc.widget.model.GradientPalette;
import xc.widget.model.IntegerModel;
import xc.widget.model.Model;
import junit.framework.Assert;
import junit.framework.TestCase;

/**
 * @author xavier Besse
 * @version 
 */
public class HistogramTestCase extends TestCase
{
	
	/*
	 * Class under test for void Histogram()
	 */
	public void testHistogram_Default()
	{
		Histogram histogram = new Histogram();
		Assert.assertNotNull( histogram );
	}

	
	/*
	 * Class under test for void Histogram(Model, ColorPalette)
	 */
	public void testHistogramHistogramModelColorPalette()
	{
		int size = 100;
		int maxValue = 150;
		IntegerModel model = new IntegerModel( size, maxValue );
		int lineWidth = 2;
		int height = 50;
		Histogram histogram = new Histogram( model, GradientPalette.DEFAULT_GRADIENT, lineWidth, height );
		Assert.assertNotNull( histogram );
	}
	

	public void testGetDataModel()
	{
		int size = 100;
		int maxValue = 150;
		IntegerModel model = new IntegerModel( size, maxValue );
		int lineWidth = 2;
		int height = 50;
		Histogram histogram = new Histogram( model, GradientPalette.DEFAULT_GRADIENT, lineWidth, height );
		
		Model<Integer> workingModel = histogram.getDataModel();
		
		Assert.assertEquals( maxValue, workingModel.getMaxDataValue().intValue() );
	}
	
	
	public void testSetDataModel()
	{
		int size = 100;
		int maxValue = 150;
		IntegerModel model = new IntegerModel( size, maxValue );
		int lineWidth = 2;
		int height = 50;
		Histogram histogram = new Histogram( model, GradientPalette.DEFAULT_GRADIENT, lineWidth, height );
		
		maxValue = 100;
		
		IntegerModel model2 = new IntegerModel( size, maxValue );
		
		histogram.setDataModel( model2 );
		
		Model<Integer> workingModel = histogram.getDataModel();
		
		Assert.assertEquals( maxValue, workingModel.getMaxDataValue().intValue() );
	}
	
	
	public void testSetDataModel_WrongSize()
	{
		int size = 100;
		int maxValue = 150;
		IntegerModel model = new IntegerModel( size, maxValue );
		int lineWidth = 2;
		int height = 50;
		Histogram histogram = new Histogram( model, GradientPalette.DEFAULT_GRADIENT, lineWidth, height );
		
		size = 200;
		int newMaxValue = 100;
		
		IntegerModel model2 = new IntegerModel( size, newMaxValue );
		
		histogram.setDataModel( model2 );
		
		Model<Integer> workingModel = histogram.getDataModel();
		
		Assert.assertEquals( maxValue, workingModel.getMaxDataValue().intValue() );
	}
	
	
	public void testSetDataModel_Null()
	{
		int size = 100;
		int maxValue = 150;
		IntegerModel model = new IntegerModel( size, maxValue );
		int lineWidth = 2;
		int height = 50;
		Histogram histogram = new Histogram( model, GradientPalette.DEFAULT_GRADIENT, lineWidth, height );
		
		histogram.setDataModel( null );
		
		Model<Integer> workingModel = histogram.getDataModel();
		
		Assert.assertEquals( maxValue, workingModel.getMaxDataValue().intValue() );
	}


	public void testGetColorModel()
	{
		int size = 100;
		int maxValue = 150;
		IntegerModel model = new IntegerModel( size, maxValue );
		int lineWidth = 2;
		int height = 50;
		Histogram histogram = new Histogram( model, GradientPalette.DEFAULT_GRADIENT, lineWidth, height );
		
		ColorModel workingModel = histogram.getXCColorModel();
		
		Assert.assertEquals( size, workingModel.size() );
	}

	
	public void testGetLineWidth()
	{
		int size = 100;
		int maxValue = 150;
		IntegerModel model = new IntegerModel( size, maxValue );
		int lineWidth = 2;
		int height = 50;
		Histogram histogram = new Histogram( model, GradientPalette.DEFAULT_GRADIENT, lineWidth, height );
		
		Assert.assertEquals( lineWidth, histogram.getLineWidth() );
	}
	
	/*
	 * Class under test for Dimension getMinimumSize()
	 */
	public void testGetMinimumSize()
	{
		int size = 100;
		int maxValue = 150;
		IntegerModel model = new IntegerModel( size, maxValue );
		int lineWidth = 2;
		int height = 50;
		Histogram histogram = new Histogram( model, GradientPalette.DEFAULT_GRADIENT, lineWidth, height );
		Dimension dimension = histogram.getMinimumSize();
		
		Assert.assertEquals( height, (int)dimension.getHeight() );
		Assert.assertEquals( size*lineWidth, (int)dimension.getWidth() );
	}


	/*
	 * Class under test for Dimension getPreferredSize()
	 */
	public void testGetPreferredSize()
	{
		int size = 100;
		int maxValue = 150;
		IntegerModel model = new IntegerModel( size, maxValue );
		int lineWidth = 2;
		int height = 50;
		Histogram histogram = new Histogram( model, GradientPalette.DEFAULT_GRADIENT, lineWidth, height );
		Dimension dimension = histogram.getPreferredSize();
		
		Assert.assertEquals( height, (int)dimension.getHeight() );
		Assert.assertEquals( size*lineWidth, (int)dimension.getWidth() );
	}


	/*
	 * Class under test for Dimension getMaximumSize()
	 */
	public void testGetMaximumSize()
	{
		int size = 100;
		int maxValue = 150;
		IntegerModel model = new IntegerModel( size, maxValue );
		int lineWidth = 2;
		int height = 50;
		Histogram histogram = new Histogram( model, GradientPalette.DEFAULT_GRADIENT, lineWidth, height );
		Dimension dimension = histogram.getMaximumSize();
		
		Assert.assertEquals( height, (int)dimension.getHeight() );
		Assert.assertEquals( size*lineWidth, (int)dimension.getWidth() );
	}


	public void testDataChanged()
	{
		int size = 100;
		int maxValue = 150;
		IntegerModel model = new IntegerModel( size, maxValue );
		int lineWidth = 2;
		int height = 50;
		Histogram histogram = new Histogram( model, GradientPalette.DEFAULT_GRADIENT, lineWidth, height );
		model.setData( 0, 100 );
		histogram.getBackground();
	}
	
	
	public void testSetBounds()
	{
		int size = 100;
		int maxValue = 150;
		IntegerModel model = new IntegerModel( size, maxValue );
		int lineWidth = 2;
		int height = 50;
		Histogram histogram = new Histogram( model, GradientPalette.DEFAULT_GRADIENT, lineWidth, height );
		int x = 10;
		int y = 20;
		int width = size + 10;
		height = maxValue + 10;
		histogram.setBounds( x, y, width, height );
		
		Assert.assertEquals( width, histogram.getWidth() );
		Assert.assertEquals( height, histogram.getHeight() );
		Assert.assertEquals( x, histogram.getX() );
		Assert.assertEquals( y, histogram.getY() );
	}
	
	
	public void testSetBoundsRectangle()
	{
		int size = 100;
		int maxValue = 150;
		IntegerModel model = new IntegerModel( size, maxValue );
		int lineWidth = 2;
		int height = 50;
		Histogram histogram = new Histogram( model, GradientPalette.DEFAULT_GRADIENT, lineWidth, height );
		int x = 10;
		int y = 20;
		int width = size + 10;
		height = maxValue + 10;
		Rectangle r = new Rectangle( x, y, width, height );
		histogram.setBounds( r );
		
		Assert.assertEquals( width, histogram.getWidth() );
		Assert.assertEquals( height, histogram.getHeight() );
		Assert.assertEquals( x, histogram.getX() );
		Assert.assertEquals( y, histogram.getY() );
	}
}
