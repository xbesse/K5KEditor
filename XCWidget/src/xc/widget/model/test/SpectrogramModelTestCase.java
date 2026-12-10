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

import xc.widget.model.Envelope;
import xc.widget.model.SpectrogramModel;
import junit.framework.Assert;
import junit.framework.TestCase;

public class SpectrogramModelTestCase
extends TestCase
{

	/*
	 * Test method for 'xazahouse.widget.model.DefaultSpectrogramDataModel.DefaultSpectrogramDataModel()'
	 */
	public void testDefaultSpectrogramDataModel()
	{
		SpectrogramModel model = new SpectrogramModel();
		Assert.assertNotNull(model);
	}


	/*
	 * Test method for 'xazahouse.widget.model.DefaultSpectrogramDataModel.DefaultSpectrogramDataModel(HarmonicEnvelope[])'
	 */
	public void testDefaultSpectrogramDataModelHarmonicEnvelopeArray()
	{
		Envelope[] envelope = new Envelope[10];
		
		for( int i = 0; i < envelope.length; i++ )
		{
			int maxLevel = 64;
			int maxTime = 128;
			int[] levels = new int[6];
			levels[1] = 63;
			levels[3] = 40;
			levels[5] = 30;
			int[] times = new int[5];
			times[0] = 10;
			times[1] = 40;
			times[2] = 20;
			times[3] = 70;
			times[4] = 40;
			
			envelope[i] = new Envelope( maxLevel, maxTime, levels, times  );
			
		}
		
		SpectrogramModel model = new SpectrogramModel(envelope);
		
		Assert.assertNotNull(model);
	}
	
	
	public void testDefaultSpectrogramDataModelHarmonic_Null()
	{
		SpectrogramModel model = new SpectrogramModel(null);
		Assert.assertNotNull(model);
		
		try
		{
			model.size();
		}
		catch(Exception e)
		{
			Assert.fail(e.getMessage());
		}
	}
	
	
	public void testDefaultSpectrogramDataModelHarmonic_Null_Envelope()
	{
		Envelope[] envelope = new Envelope[10];
		
		for( int i = 1; i < envelope.length; i++ )
		{
			int maxLevel = 64;
			int maxTime = 128;
			int[] levels = new int[6];
			levels[1] = 63;
			levels[3] = 40;
			levels[5] = 30;
			int[] times = new int[5];
			times[0] = 10;
			times[1] = 40;
			times[2] = 20;
			times[3] = 70;
			times[4] = 40;
			
			envelope[i] = new Envelope( maxLevel, maxTime, levels, times  );
			
		}
		
		SpectrogramModel model = new SpectrogramModel(envelope);
		
		Assert.assertNotNull(model);
		Assert.assertNotNull( model.getData(0) );
	}

	
	public void testAddModelListener()
	{	
		Envelope[] envelope = new Envelope[10];
		
		for( int i = 0; i < envelope.length; i++ )
		{
			int maxLevel = 64;
			int maxTime = 128;
			int[] levels = new int[6];
			levels[1] = 63;
			levels[3] = 40;
			levels[5] = 30;
			int[] times = new int[5];
			times[0] = 10;
			times[1] = 40;
			times[2] = 20;
			times[3] = 70;
			times[4] = 40;
			
			envelope[i] = new Envelope( maxLevel, maxTime, levels, times  );
			
		}
		
		SpectrogramModel model = new SpectrogramModel(envelope);
		ModelListenerTest listener = new ModelListenerTest();
		
		model.addModelListener(listener);
		
		Assert.assertEquals( 63, model.getData(0).getLevel(1) );
	}
	
	
	public void testAddModelListener_WithNull()
	{
		Envelope[] envelope = new Envelope[10];
		
		for( int i = 0; i < envelope.length; i++ )
		{
			int maxLevel = 64;
			int maxTime = 128;
			int[] levels = new int[6];
			levels[1] = 63;
			levels[3] = 40;
			levels[5] = 30;
			int[] times = new int[5];
			times[0] = 10;
			times[1] = 40;
			times[2] = 20;
			times[3] = 70;
			times[4] = 40;
			
			envelope[i] = new Envelope( maxLevel, maxTime, levels, times  );
			
		}
		
		SpectrogramModel model = new SpectrogramModel(envelope);
		model.addModelListener(null);
		model.setData(0, new Envelope() );
	}


	public void testRemoveModelListener()
	{
		Envelope[] envelope = new Envelope[10];
		
		for( int i = 0; i < envelope.length; i++ )
		{
			int maxLevel = 64;
			int maxTime = 128;
			int[] levels = new int[6];
			levels[1] = 63;
			levels[3] = 40;
			levels[5] = 30;
			int[] times = new int[5];
			times[0] = 10;
			times[1] = 40;
			times[2] = 20;
			times[3] = 70;
			times[4] = 40;
			
			envelope[i] = new Envelope( maxLevel, maxTime, levels, times  );
			
		}
		
		SpectrogramModel model = new SpectrogramModel(envelope);
		ModelListenerTest listener = new ModelListenerTest();
		
		model.addModelListener(listener);
		model.removeModelListener(listener);
		
		Assert.assertNull( listener.getEvent() );
	}
	
	
	public void testRemoveModelListener_WithNull()
	{
		Envelope[] envelope = new Envelope[10];
		
		for( int i = 0; i < envelope.length; i++ )
		{
			int maxLevel = 64;
			int maxTime = 128;
			int[] levels = new int[6];
			levels[1] = 63;
			levels[3] = 40;
			levels[5] = 30;
			int[] times = new int[5];
			times[0] = 10;
			times[1] = 40;
			times[2] = 20;
			times[3] = 70;
			times[4] = 40;
			
			envelope[i] = new Envelope( maxLevel, maxTime, levels, times  );
			
		}
		
		SpectrogramModel model = new SpectrogramModel(envelope);
		ModelListenerTest listener = new ModelListenerTest();
		
		model.addModelListener(listener);
		model.removeModelListener(null);
		
		model.setData(0, new Envelope() );
	}


	/*
	 * Test method for 'xazahouse.widget.model.DefaultSpectrogramDataModel.setData(int, HarmonicEnvelope)'
	 */
	public void testSetData()
	{
		SpectrogramModel model = new SpectrogramModel();
		int maxLevel = 64;
		int maxTime = 128;
		int[] levels = new int[6];
		levels[1] = 63;
		levels[3] = 40;
		levels[5] = 30;
		int[] times = new int[5];
		times[0] = 10;
		times[1] = 40;
		times[2] = 20;
		times[3] = 70;
		times[4] = 40;
		Envelope envelope = new Envelope( maxLevel, maxTime, levels, times  );
		
		model.setData(0, envelope );
		
		Assert.assertEquals( envelope.getLevel(1), model.getData(0).getLevel(1) );
	}


	public void testSetData_Null()
	{
		SpectrogramModel model = new SpectrogramModel();
		model.setData(0, null );
		
		Assert.assertEquals( 0, model.getData(0).getLevel(1) );
	}
	/*
	 * Test method for 'xazahouse.widget.model.DefaultSpectrogramDataModel.getMaxDataValue()'
	 */
	public void testGetMaxDataValue()
	{	
		SpectrogramModel model = new SpectrogramModel();
		
		Assert.assertNull(model.getMaxDataValue());
	}


	/*
	 * Test method for 'xazahouse.widget.model.DefaultSpectrogramDataModel.size()'
	 */
	public void testSize()
	{
		Envelope[] envelope = new Envelope[10];
		
		for( int i = 0; i < envelope.length; i++ )
		{
			int maxLevel = 64;
			int maxTime = 128;
			int[] levels = new int[6];
			levels[1] = 63;
			levels[3] = 40;
			levels[5] = 30;
			int[] times = new int[5];
			times[0] = 10;
			times[1] = 40;
			times[2] = 20;
			times[3] = 70;
			times[4] = 40;
			
			envelope[i] = new Envelope( maxLevel, maxTime, levels, times  );
			
		}
		
		SpectrogramModel model = new SpectrogramModel(envelope);
		
		Assert.assertEquals( envelope.length, model.size() );
	}

}
