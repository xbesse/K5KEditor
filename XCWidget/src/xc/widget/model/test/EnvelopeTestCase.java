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
import junit.framework.Assert;
import junit.framework.TestCase;


public class EnvelopeTestCase 
extends TestCase
{
	public void testHarmonicEnvelope()
	{
		Envelope envelope = new Envelope();
		Assert.assertNotNull(envelope);
	}
	
	
	public void testHarmonicEnvelope_Value()
	{
		int maxLevel = 50;
		int maxTime = 100;
		int[] levels = new int[5];
		int[] times = new int[4];
		Envelope envelope = new Envelope( maxLevel, maxTime, levels, times );
		Assert.assertNotNull(envelope);
	}
	
	
	public void testHarmonicEnvelope_BadTimesValue()
	{
		int maxLevel = 50;
		int maxTime = 100;
		int[] levels = new int[5];
		int[] times = new int[5];
		Envelope envelope = new Envelope( maxLevel, maxTime, levels, times );
		Assert.assertNotNull(envelope);
	}
	
	
	public void testGetMaxLevel()
	{
		int maxLevel = 50;
		int maxTime = 100;
		int[] levels = new int[5];
		int[] times = new int[4];
		Envelope envelope = new Envelope( maxLevel, maxTime, levels, times );
		Assert.assertEquals( maxLevel, envelope.getMaxLevelValue() );
	}
	
	
	public void testGetMaxTime()
	{
		int maxLevel = 50;
		int maxTime = 100;
		int[] levels = new int[5];
		int[] times = new int[4];
		Envelope envelope = new Envelope( maxLevel, maxTime, levels, times );
		Assert.assertEquals( maxTime, envelope.getMaxTimeValue() );
	}
	
	
	public void testVerifyMaximum()
	{
		int maxLevel = -1;
		int maxTime = 100;
		int[] levels = new int[5];
		int[] times = new int[4];
		Envelope envelope = new Envelope( maxLevel, maxTime, levels, times );
		Assert.assertEquals( 0, envelope.getMaxLevelValue() );
	}
	
	
	public void testGetLevel()
	{
		int maxLevel = 50;
		int maxTime = 100;
		int[] levels = new int[5];
		levels[2] = 10;
		int[] times = new int[4];
		Envelope envelope = new Envelope( maxLevel, maxTime, levels, times );
		Assert.assertEquals( levels[2], envelope.getLevel(2) );
	}
	
	
	public void testGetTime()
	{
		int maxLevel = 50;
		int maxTime = 100;
		int[] levels = new int[5];
		levels[2] = 10;
		int[] times = new int[4];
		times[3] = 50;
		Envelope envelope = new Envelope( maxLevel, maxTime, levels, times );
		Assert.assertEquals( times[3], envelope.getTime(3) );
	}
	
	
	public void testGetLevelSize()
	{
		int maxLevel = 50;
		int maxTime = 100;
		int[] levels = new int[5];
		int[] times = new int[4];
		Envelope envelope = new Envelope( maxLevel, maxTime, levels, times );
		Assert.assertEquals( levels.length, envelope.getLevelSize() );
	}
	
	
	public void testGetTimeSize()
	{
		int maxLevel = 50;
		int maxTime = 100;
		int[] levels = new int[5];
		int[] times = new int[4];
		Envelope envelope = new Envelope( maxLevel, maxTime, levels, times );
		Assert.assertEquals( times.length, envelope.getTimeSize() );
	}
	
	
	public void testBoundLevel()
	{
		int maxLevel = 50;
		int maxTime = 100;
		int[] levels = new int[5];
		int index = 1;
		levels[index] = maxLevel + 1;
		int[] times = new int[4];
		Envelope envelope = new Envelope( maxLevel, maxTime, levels, times );
		Assert.assertEquals( maxLevel, envelope.getLevel(index) );
	}
	
	
	public void testBoundLevelZero()
	{
		int maxLevel = 50;
		int maxTime = 100;
		int[] levels = new int[5];
		int index = 1;
		levels[index] = -1;
		int[] times = new int[4];
		Envelope envelope = new Envelope( maxLevel, maxTime, levels, times );
		Assert.assertEquals( 0, envelope.getLevel(index) );
	}
	
	
	public void testBoundTime()
	{
		int maxLevel = 50;
		int maxTime = 100;
		int[] levels = new int[5];
		int[] times = new int[4];
		int index = 1;
		times[index] = maxTime + 1;
		Envelope envelope = new Envelope( maxLevel, maxTime, levels, times );
		Assert.assertEquals( maxTime, envelope.getTime(index) );
	}
	
	
	public void testBoundTimeZero()
	{
		int maxLevel = 50;
		int maxTime = 100;
		int[] levels = new int[5];
		int[] times = new int[4];
		int index = 1;
		times[index] = -1;
		Envelope envelope = new Envelope( maxLevel, maxTime, levels, times );
		Assert.assertEquals( 0, envelope.getTime(index) );
	}
	
	
	public void testVerifyIndexUperBound()
	{
		int maxLevel = 50;
		int maxTime = 100;
		int[] levels = new int[5];
		levels[4] = 10;
		int[] times = new int[4];
		Envelope envelope = new Envelope( maxLevel, maxTime, levels, times );
		int index = envelope.getLevelSize();
		
		try
		{
			Assert.assertEquals( levels[4], envelope.getLevel(index) );
			fail();
		}
		catch( Exception e ){}
	}
	
	
	public void testVerifyIndexLowerBound()
	{
		int maxLevel = 50;
		int maxTime = 100;
		int[] levels = new int[5];
		levels[4] = 10;
		int[] times = new int[4];
		Envelope envelope = new Envelope( maxLevel, maxTime, levels, times );
		int index = -1;
		
		try
		{
			Assert.assertEquals( 0, envelope.getLevel(index) );
			fail();
		}
		catch( Exception e ){}
	}
}
