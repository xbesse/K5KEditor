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

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;

import xc.widget.Knob;
import xc.widget.model.IntegerModel;

public final class KnobMouseListener
extends MouseAdapter
implements MouseMotionListener
{
	public final static float ACCELERATION = 0.7F;
	
	private int origineY = 0;
	private int value = 0;
	private int index = 0;
	private IntegerModel model;
	
	
	public @Override void mousePressed( MouseEvent e )
	{
		Knob knob = (Knob)e.getSource();
		model = (IntegerModel)knob.getDataModel();
		index = knob.getDataIndex();
		value = model.getData( index );
		
		origineY = e.getY();
	}
	
	
	public void mouseDragged( MouseEvent e )
	{
		//SIMPLE
		int y = origineY - e.getY();
		
		float increment = ACCELERATION * ( y );
		model.setData( index, value + (int)increment );
	}


	public void mouseMoved( MouseEvent e ){}
}
