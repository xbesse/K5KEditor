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

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;

import javax.swing.JComponent;

import xc.widget.event.ModelEvent;
import xc.widget.event.ModelListener;
import xc.widget.model.ColorModel;
import xc.widget.model.ColorPalette;
import xc.widget.model.Envelope;
import xc.widget.model.GradientPalette;
import xc.widget.model.Model;
import xc.widget.model.SpectrogramModel;


/**
 * <code>Spectrogram</code> is used to represent data as a spectrogram
 */
public class Spectrogram
extends JComponent
implements ModelListener
{
	final class Cache
	extends CacheManager
	{
		/**
		 * Data format : width, height, startValue, endValue, maxValue
		 */
		@Override void drawImage( Graphics2D graphics, ColorPalette palette, int... data )
		{
			int strokeWidth = data[1];
			graphics.setStroke( new BasicStroke(strokeWidth) );
			int startValue = data[2];
			int endValue = data[3];
			int maxValue = data[4];
			int width = data[0]; 
			//Draw line corpus
			int widthValue = endValue - startValue;
			double ratio = (double)widthValue/(double)width;
			for( int pixel = 0; pixel < width; pixel++ )
			{
				double paletteIndex = startValue + pixel*ratio;
				paletteIndex /= maxValue;
				Color workingColor = palette.get( paletteIndex );
				graphics.setColor( workingColor );
				int y = 0;
				graphics.drawLine( pixel, y, pixel, y );
			}
		}
	}
	
	
	public final static Model<Envelope> DEFAULT_DATA_MODEL = new SpectrogramModel();
	public final static ColorPalette DEFAULT_COLOR_PALETTE = GradientPalette.DEFAULT_GRADIENT;
	
	private final static int X_ZERO = 0;
	private final static int Y_ZERO = 0;
	private static final long serialVersionUID = 1L;
	private BufferedImage buffer = null;
	private Graphics graphics = null;
	private Model<Envelope> dataModel = null;
	private ColorModel colorModel = null;
	private Cache cache = new Cache();
	private Dimension dim;
	
	
	/**
	 * Constructs a default <code>Spectrogram</code> with DEFAULT_DATA_MODEL and DEFAULT_COLOR_PALETTE
	 */
	public Spectrogram()
	{
		initialize( DEFAULT_DATA_MODEL, DEFAULT_COLOR_PALETTE );
	}
	
	
	/**
	 * Constructs a <code>Spectrogram</code> with the given parameters
	 * @param dataModel - The data model that will be represnted
	 * @param palette - The color palette
	 */
	public Spectrogram( Model<Envelope> dataModel, ColorPalette palette )
	{	
		if( dataModel == null ) dataModel = DEFAULT_DATA_MODEL;
		initialize( dataModel, palette );
	}
	
	
	/**
	 * Initializes the <code>Spectrogam</code> with the given parameters
	 * @param dataModel - The data model
	 * @param palette - The color palette
	 */
	private void initialize( Model<Envelope> dataModel, ColorPalette palette )
	{
		ColorModel newColorModel = new ColorModel( dataModel.size(), palette );
		
		initialize( dataModel, newColorModel );
	}
	
	
	/**
	 * Initializes the <code>Spectrogam</code> with the given parameters
	 * @param dataModel - The data model
	 * @param colorModel - The color model
	 */
	private void initialize( Model<Envelope> dataModel, ColorModel colorModel )
	{
		this.colorModel = colorModel;
		colorModel.addModelListener( this );
		this.dataModel = dataModel;
		dataModel.addModelListener( this );
		
		int width = computeWidth( dataModel );
		int height = dataModel.size();
		this.dim = new Dimension(width, height);
		setSize( width, height );
		
		//paint Component
		buffer = new BufferedImage( width, height, BufferedImage.TYPE_INT_RGB );
		graphics = buffer.createGraphics();
		
		int lineNumber = dataModel.size();
		for( int lineIdx = 0; lineIdx < lineNumber; lineIdx++ )
		{
			Image image = drawHarmonic( lineIdx );
			graphics.drawImage( image, X_ZERO, lineIdx, this );
		}
	}
	
	
	/**
	 * Computes the width of the <code>Spectrogram</code> given the total time size
	 * Returns at least 1 for <code>Image</code> width
	 * @param dataModel - The data model
	 * @return - The width of this widget
	 */
	private int computeWidth( Model<Envelope> dataModel )
	{
		//Width must be > 0 for bufferImage
		int width = 1;
		int size = dataModel.size();

		for( int i = 0; i < size; i++ )
		{
			Envelope envelope = dataModel.getData(i);
			int workingWidth = envelope.getMaxTimeValue()*envelope.getTimeSize() ;
			
			if( workingWidth > width ) width = workingWidth;
		}
		
		return width;
	}
	
	
	/**
	 * Obtains the data model this <code>Spectrogram</code> is displaying.
	 * @return - the current data model.
	 */
	public Model<Envelope> getDataModel()
	{
		return dataModel;
	}
	
	
	/**
	 * Changes the data model this <code>Spectrogram</code> is representing.
	 * Do nothing if model is null
	 * @param model - the new data model
	 */
	public void setDataModel( Model<Envelope> model )
	{
		if( model == null ) return;
		dataModel.removeModelListener(this);
		colorModel.removeModelListener(this);
		initialize( model, colorModel );
		repaint( X_ZERO, Y_ZERO, getWidth(), getHeight() );
	}
		
	
	/**
	 * Obtains the current <code>Spectrogram</code> color model used to draw lines.
	 * @return - the current <code>Spectrogram</code> color model
	 */
	public ColorModel getXCColorModel()
	{
		return colorModel;
	}
	
	
	
	protected @Override void paintComponent( Graphics g )
	{
		if( graphics == null ) return;
		g.drawImage( buffer, X_ZERO, Y_ZERO, this );
	}
	
	
	public @Override Dimension getMinimumSize()
	{
		return dim;
	}
	
	
	public @Override Dimension getPreferredSize()
	{
		return dim;
	}
	
	
	public @Override Dimension getMaximumSize()
	{
		return dim;
	}
	
	
	/**
	 * @see ModelListener#dataChanged(ModelEvent)
	 */
	public void dataChanged( ModelEvent event )
	{
		//update buffer
		int lineIdx = event.getIndex();
		
		Image image = drawHarmonic( lineIdx );
		graphics.drawImage( image, X_ZERO, lineIdx, this );
		
		//refresh widget
		int strokeWidth = 1;
		repaint( X_ZERO, lineIdx, this.getWidth(), strokeWidth );
	}
	
	
	/**
	 * Draws an <code>Image</code> representing the harmonic at the given index
	 * @param index - The index of the harmonic to be drawn
	 * @return - The image representing the harmonic
	 */
	private Image drawHarmonic( int index )
	{
		//Prepare image buffer
		int imageLength = computeWidth(dataModel);
		int imageWidth = 1;
		BufferedImage workImage = new BufferedImage( imageLength, imageWidth, BufferedImage.TYPE_INT_RGB );
		Graphics2D workGraphics = workImage.createGraphics();
		
		//get color and data
		ColorPalette palette = colorModel.getData(index);
		Envelope envelope = dataModel.getData(index);
		
		int totalLength = 0;
		for( int i = 0; i < envelope.getTimeSize(); i++  )
		{
			//get image segment...
			int startValue = envelope.getLevel(i);
			int endValue = envelope.getLevel(i+1);
			int length = envelope.getTime(i);
			if( length < 1 ) length = 1;
			int maxValue = envelope.getMaxLevelValue();
			BufferedImage image = cache.get( palette, length, imageWidth, startValue, endValue, maxValue  );
			
			//...and draw the segment after the previous one.
			workGraphics.drawImage( image, totalLength, 0, this );
			totalLength += length;
		}
		
		return workImage;
	}
}