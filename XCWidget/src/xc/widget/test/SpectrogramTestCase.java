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

import xc.widget.Spectrogram;
import xc.widget.event.ModelEvent;
import xc.widget.model.Envelope;
import xc.widget.model.GradientPalette;
import xc.widget.model.SpectrogramModel;
import junit.framework.Assert;
import junit.framework.TestCase;

public class SpectrogramTestCase
extends TestCase
{
	Envelope[] envelope = null;
	SpectrogramModel model = null;
	int maxLevel = 0;
	int maxTime = 0;
	int[] levels = null;
	int[] times = null;
	
	
	protected @Override void setUp()
	{
		maxLevel = 64;
		maxTime = 128;
		levels = new int[6];
		levels[1] = 63;
		levels[3] = 40;
		levels[5] = 30;
		times = new int[5];
		times[0] = 10;
		times[1] = 40;
		times[2] = 20;
		times[3] = 70;
		times[4] = 40;
		envelope = new Envelope[10];
		
		for( int i = 0; i < envelope.length; i++ )
			envelope[i] = new Envelope( maxLevel, maxTime, levels, times  );	
		
		model = new SpectrogramModel(envelope);
	}
	
	
	/*
	 * Test method for 'xazahouse.widget.Spectrogram.Spectrogram()'
	 */
	public void testSpectrogram()
	{
		Spectrogram spectrogram = new Spectrogram();
		
		Assert.assertNotNull(spectrogram);
	}


	/*
	 * Test method for 'xazahouse.widget.Spectrogram.Spectrogram(Model<HarmonicEnvelope>, ColorPalette)'
	 */
	public void testSpectrogramModelOfHarmonicEnvelopeColorPalette()
	{
		Spectrogram spectrogram = new Spectrogram(model, GradientPalette.DEFAULT_GRADIENT );
		
		Assert.assertNotNull(spectrogram);
	}
	
	
	public void testSpectrogram_With_Null_Model()
	{
		Spectrogram spectrogram = new Spectrogram( null, GradientPalette.DEFAULT_GRADIENT );
		
		Assert.assertNotNull(spectrogram);
	}
	
	
	public void testSpectrogramModel_WIth_Null_Palette()
	{
		Spectrogram spectrogram = new Spectrogram( model, null );
		
		Assert.assertNotNull(spectrogram);
	}
	
	
	/*
	 * Test method for 'xazahouse.widget.Spectrogram.getDataModel()'
	 */
	public void testGetDataModel()
	{
		Spectrogram spectrogram = new Spectrogram( model, GradientPalette.DEFAULT_GRADIENT );
		
		Assert.assertEquals( model, spectrogram.getDataModel() );
	}


	/*
	 * Test method for 'xazahouse.widget.Spectrogram.setDataModel(Model<HarmonicEnvelope>)'
	 */
	public void testSetDataModel()
	{
		Spectrogram spectrogram = new Spectrogram( model, GradientPalette.DEFAULT_GRADIENT );
		spectrogram.setDataModel( new SpectrogramModel() );
		
		Assert.assertNotSame( model, spectrogram.getDataModel() );
	}

	
	public void testSetDataModel_Null()
	{
		Spectrogram spectrogram = new Spectrogram( model, GradientPalette.DEFAULT_GRADIENT );
		spectrogram.setDataModel( null );
		
		Assert.assertEquals( model, spectrogram.getDataModel() );
	}
	
	/*
	 * Test method for 'xazahouse.widget.Spectrogram.getSpectrogramColorModel()'
	 */
	public void testGetSpectrogramColorModel()
	{
		Spectrogram spectrogram = new Spectrogram( model, GradientPalette.DEFAULT_GRADIENT );
		
		Assert.assertNotNull( spectrogram.getXCColorModel() );
	}


	/*
	 * Test method for 'xazahouse.widget.Spectrogram.paintComponent(Graphics)'
	 */
	public void testPaintComponentGraphics()
	{

	}


	/*
	 * Test method for 'xazahouse.widget.Spectrogram.getMinimumSize()'
	 */
	public void testGetMinimumSize()
	{
		Spectrogram spectrogram = new Spectrogram( model, GradientPalette.DEFAULT_GRADIENT );
		
		Assert.assertEquals( model.size(),  (int)spectrogram.getMinimumSize().getHeight() );
		Assert.assertEquals( maxTime*times.length,  (int)spectrogram.getMinimumSize().getWidth() );
	}


	/*
	 * Test method for 'xazahouse.widget.Spectrogram.getPreferredSize()'
	 */
	public void testGetPreferredSize()
	{
		Spectrogram spectrogram = new Spectrogram( model, GradientPalette.DEFAULT_GRADIENT );
		
		Assert.assertEquals( model.size(),  (int)spectrogram.getPreferredSize().getHeight() );
		Assert.assertEquals( maxTime*times.length,  (int)spectrogram.getPreferredSize().getWidth() );
	}


	/*
	 * Test method for 'xazahouse.widget.Spectrogram.getMaximumSize()'
	 */
	public void testGetMaximumSize()
	{
		Spectrogram spectrogram = new Spectrogram( model, GradientPalette.DEFAULT_GRADIENT );
		
		Assert.assertEquals( model.size(),  (int)spectrogram.getMaximumSize().getHeight() );
		Assert.assertEquals( maxTime*times.length,  (int)spectrogram.getMaximumSize().getWidth() );
	}


	/*
	 * Test method for 'xazahouse.widget.Spectrogram.dataChanged(ModelEvent)'
	 */
	public void testDataChanged()
	{
		Spectrogram spectrogram = new Spectrogram( model, GradientPalette.DEFAULT_GRADIENT );
		
		ModelEvent event = new ModelEvent(model, 0);
		spectrogram.dataChanged(event);
	}

}
