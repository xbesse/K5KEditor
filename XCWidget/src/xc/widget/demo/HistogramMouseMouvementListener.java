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
package xc.widget.demo;

import java.awt.Color;
import java.awt.event.MouseEvent;

import javax.swing.event.MouseInputAdapter;

import xc.widget.Histogram;
import xc.widget.model.ColorModel;
import xc.widget.model.ColorPalette;
import xc.widget.model.GradientPalette;

/**
 * 
 */
public class HistogramMouseMouvementListener
extends MouseInputAdapter
{
	private ColorPalette lastPalette = null;
	private int lastIndex;
	

	/**
	 * 
	 */
	public @Override void mouseMoved( MouseEvent e )
	{
		Histogram histogram = (Histogram)e.getSource();
		ColorModel colorModel = histogram.getXCColorModel();
		
		if( lastPalette != null ) colorModel.setData( lastIndex, lastPalette );
		
		int lineIdx = e.getX() / histogram.getLineWidth();
		
		lastPalette = colorModel.getData(lineIdx);
		lastIndex = lineIdx;
		
		ColorPalette updatePalette = new GradientPalette( null, null, Color.WHITE, Color.BLACK, 255 );
		
		colorModel.setData( lineIdx, updatePalette );
	}

	
	public @Override void mouseExited( MouseEvent e )
	{
		Histogram histogram = (Histogram)e.getSource();
		ColorModel colorModel = histogram.getXCColorModel();
		
		if( lastPalette != null ) colorModel.setData( lastIndex, lastPalette );
	}
}