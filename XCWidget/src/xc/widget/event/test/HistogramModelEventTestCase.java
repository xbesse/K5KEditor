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
package xc.widget.event.test;

import xc.widget.event.ModelEvent;
import xc.widget.model.IntegerModel;
import junit.framework.Assert;
import junit.framework.TestCase;

/**
 * @author xavier Besse
 * @version 
 */
public class HistogramModelEventTestCase 
extends TestCase
{

	public void testHistogramModelEvent()
	{
		int size = 100;
		int maxValue = 100;
		IntegerModel model = new IntegerModel( size, maxValue );
		ModelEvent event = new ModelEvent( model, 0 );
		
		Assert.assertNotNull( event );
	}


	public void testGetIndex()
	{
		int size = 100;
		int maxValue = 100;
		IntegerModel model = new IntegerModel( size, maxValue );
		int index = 0;
		ModelEvent event = new ModelEvent( model, index );
		
		Assert.assertEquals( index, event.getIndex() );
	}

	
	public void testGetSource()
	{
		int size = 100;
		int maxValue = 100;
		IntegerModel model = new IntegerModel( size, maxValue );
		ModelEvent event = new ModelEvent( model, 0 );
		
		Assert.assertEquals( model, event.getSource() );
	}
}
