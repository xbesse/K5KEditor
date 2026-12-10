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

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.HashMap;

import xc.widget.model.ColorPalette;
import xc.widget.model.GradientPalette;

/**
 * <code>CacheManager</code> is used to handle cache management for widgets.
 * Image drawing is delegate to the abstract method <code>drawImage</code>
 */
abstract class CacheManager
{
	public final static ColorPalette DEFAULT_COLOR_PALETTE = GradientPalette.DEFAULT_GRADIENT;
	private static final HashMap<String,BufferedImage> CACHE = new HashMap<String,BufferedImage>();
	
	/**
	 * Obtains the image representing the given parameters. If the image allready exists, gets it from the cache.
	 * If not, computes it and stores it to the cache.
	 * If palette is null, uses the DEFAULT_COLOR_PALETTE
	 * Data Format : data[0] = width, data[1] = height
	 * @param palette - The color palette
	 * @param data - The data
	 * @return - The image
	 */
	final BufferedImage get( ColorPalette palette, int... data )
	{
		//Test palette
		if( palette == null ) palette = DEFAULT_COLOR_PALETTE;
		
		//Compute key
		String key = palette.toString();
		for( int d: data ) key += ":" + d;
		
		BufferedImage image = CACHE.get( key );
		
		//Is the image allready exists ?
		if( image != null ) return image;
		
		//If not compute it
		int width = data[0];
		int height = data[1];
		image = new BufferedImage( width, height, BufferedImage.TYPE_INT_RGB );
		Graphics2D graphics = image.createGraphics();
		graphics.setColor( palette.getBackground() );
		graphics.fillRect( 0, 0, width, height );
		drawImage( graphics, palette, data );
		
		//Store the image to the cache
		CACHE.put( key, image );
	
		return image;
	}
	
	/**
	 * Specific implementation to draw the image
	 * @param graphics 
	 * @param palette
	 * @param data
	 */
	abstract void drawImage( Graphics2D graphics, ColorPalette palette, int... data );
}