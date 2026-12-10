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
package xc.widget;

import java.awt.*;
import java.awt.image.BufferedImage;

import javax.swing.*;

import xc.widget.event.ModelEvent;
import xc.widget.event.ModelListener;
import xc.widget.model.ColorPalette;
import xc.widget.model.GradientPalette;
import xc.widget.model.IntegerModel;
import xc.widget.model.Model;


/**
 * <code>Knob</code> is used to represent data with a round radio button.
 * You just have to set the data model and the data index.
 */
public final class Knob 
extends JComponent
implements ModelListener
{
	/**@see CacheManager*/
	static final class Cache
	extends CacheManager
	{
		/**
		 * Data format : width, height, value, precision
		 */
		@Override void drawImage( Graphics2D graphics, ColorPalette palette, int... data )
		{
			int strokeWidth = 1;
			graphics.setStroke( new BasicStroke(strokeWidth) );
			RenderingHints antiAliasing = new RenderingHints( RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON );
			graphics.addRenderingHints( antiAliasing );

			graphics.setColor( palette.getValue() );
			
			//We do not start drawing arc at 0 but 45 degree bottom
			int degreeStartAngleArc = 315;
			float degreeWidthAngle = 270;
			int size = data[0]; //width == height
			int centerOffset = 2;
			int arcSize = size - centerOffset;
			graphics.drawArc( strokeWidth, strokeWidth, arcSize, arcSize, degreeStartAngleArc, (int)degreeWidthAngle );
			
			//Draw the indicator
			float degreeStartAngleValue = 225;
			float radianStartAngleValue = (float)Math.toRadians(degreeStartAngleValue);
			float radianWidthAngle = (float)Math.toRadians( degreeWidthAngle );
			int precision = data[3];
			float value = data[2]/precision;
			
			float radianValue = radianStartAngleValue - radianWidthAngle * value;
			double arcCos = Math.cos( radianValue );
			double arcSin = Math.sin( radianValue );
			int halfSize = arcSize / 2;
			int center = strokeWidth + halfSize;
			int x = center + (int) ( halfSize * arcCos );
			int y = center - (int) ( halfSize * arcSin );
			graphics.drawLine( center, center, x, y );
		}
	}
	
	
	public final static ColorPalette DEFAULT_COLOR_PALETTE = GradientPalette.DEFAULT_GRADIENT;
	public final static int DEFAULT_SIZE = 40;
	public final static int DEFAULT_DATA_INDEX = 0;
	public final static Model<Integer> DEFAULT_DATA_MODEL = new IntegerModel( 1, 1 );
	public final static int DEFAULT_PRECISION = 1000;
	public final static int MINIMUM_PRECISION = 1;
	
	private BufferedImage buffer = null;
	private Graphics graphics = null;
	private Model<Integer> dataModel = null;
	private ColorPalette palette = null;
	private Cache cache = new Cache();
	private int dataIndex;
	private int size;	
	private int precision = DEFAULT_PRECISION;
	
	private static final int X_ZERO = 0;
	private static final int Y_ZERO = 0;
	private static final long serialVersionUID = 1L;
	
	/**
	 * Constructs a default <code>Knob</code> that is initialized with 
	 * the DEFAULT_DATA_MODEL, DEFAULT_SIZE, DEFAULT_COLOR_PALETTE and DEFAULT_DATA_INDEX
	 */
	public Knob()
	{
		initialize( DEFAULT_DATA_MODEL, DEFAULT_COLOR_PALETTE, DEFAULT_SIZE, DEFAULT_DATA_INDEX );
	}
	
	
	/**
	 * Constructs a <code>Knob</code> that is initialized with the given data
	 * @param dataModel - the data model
	 * @param palette - the color palette
	 * @param size - the size of the widget. Width == height
	 * @param dataIndex - the index of the represented data
	 */
	public Knob( Model<Integer> dataModel, ColorPalette palette, int size, int dataIndex )
	{
		initialize( dataModel, palette, size, dataIndex );
	}
	
	
	/**
	 * Initializes the <code>Knob</code> that is initialized with the given data
	 * @param dataModel - the data model
	 * @param palette - the color palette
	 * @param size - the size of the widget. Width == height
	 * @param dataIndex - the index of the represented data
	 */
	private void initialize( Model<Integer> dataModel, ColorPalette palette, int size, int dataIndex )
	{
		if( dataModel == null ) dataModel = DEFAULT_DATA_MODEL;
		
		if( size <= 0 ) size = DEFAULT_SIZE;
		this.size = size;
		this.dataIndex = dataIndex;
		this.palette = palette;
		setSize( size, size );
		
		this.dataModel = dataModel;
		dataModel.addModelListener( this );
		
		buffer = new BufferedImage( size, size, BufferedImage.TYPE_INT_RGB );
		graphics = buffer.createGraphics();
		
		int value = computeVisualValue( dataIndex );
		Image image = cache.get( palette, size, size, value, precision );
		graphics.drawImage( image, X_ZERO, Y_ZERO, this );		
	}

	
	/**
	 * Computes the visual value of the data model at the given index.
	 * Data are ranged between 0 and 1 with the current precision.
	 * @param index - the index in the current data model of the displayed data
	 * @return the computed value
	 */
	private int computeVisualValue( int index )
	{
		int maxValue = dataModel.getMaxDataValue();
		int value = dataModel.getData(index)*precision;
		return value/maxValue;
	}
	
	
	/**
	 *  Obtains the data model this <code>Knob</code> is displaying.
	 * @return - the current data model.
	 */
	public Model<Integer> getDataModel()
	{
		return dataModel;
	}
	
	
	/**
	 * Changes the data model this histogram is representing.
	 * Do nothing if model is null.
	 * @param model - the new data model
	 */
	public void setDataModel( Model<Integer> model )
	{
		if( model == null ) return;
		dataModel.removeModelListener(this);
		initialize( model, palette, size, dataIndex );
		repaint();
	}
	
	
	/**
	 * Obtains the index of the displayed data
	 * @return the current data index
	 */
	public int getDataIndex()
	{
		return dataIndex;
	}
	
	
	/**
	 * Changes the displayed data and redraws the widget.
	 * @param index - the index of the new data to display.
	 */
	public void setDataIndex( int index )
	{
		dataModel.removeModelListener(this);
		initialize( dataModel, palette, size, index );
		repaint();
	}
	
	
	protected @Override void paintComponent( Graphics g )
	{
		if( graphics == null ) return;
		g.drawImage( buffer, X_ZERO, Y_ZERO, this );
	}
	
	
	public @Override Dimension getMinimumSize()
	{
		return getSize();
	}
	
	
	public @Override Dimension getPreferredSize()
	{
		return getSize();
	}
	
	
	public @Override Dimension getMaximumSize()
	{
		return getSize();
	}
	
	
	/**
	 * Obtains the precision of the display.
	 * A precision of 1000 means there are 3 digits
	 * @return - the current precision
	 */
	public int getPrecision()
	{
		return precision;
	}
	
	
	/**
	 * Changes the precision of the display.
	 * Does nothing if <code>precision</code> < MINIMUM_PRECISION.
	 * 
	 * @param precision - the new precision
	 */
	public void setPrecision( int precision )
	{
		if( precision < MINIMUM_PRECISION ) return;
		
		this.precision = precision;
		setDataIndex( getDataIndex() );
	}
	
	
	/**
	 * @see ModelListener#dataChanged(ModelEvent)
	 */
	public void dataChanged( ModelEvent e )
	{
		//update buffer
		int eventIdx = e.getIndex();
		int value = computeVisualValue(eventIdx);
		Image image = cache.get( palette, size, size, value, precision );
		graphics.drawImage( image, X_ZERO, Y_ZERO, this );
		
		//refresh widget
		repaint();
	}
}