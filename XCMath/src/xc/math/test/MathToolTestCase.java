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
package xc.math.test;

import java.io.File;
import java.net.URL;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;

import xc.math.MathTool;

import junit.framework.Assert;
import junit.framework.TestCase;

/**
 * @author xavier Besse
 * @version 
 */
public class MathToolTestCase extends TestCase
{
    int[] expectedResult = {127, 95, 120, 97, 117, 102, 123, 101,						
    						95, 78, 70, 69, 63, 68, 76, 61,
							64, 62, 62, 61, 59, 56, 44, 44,
							31, 42, 33, 37, 38, 41, 24, 40,
							18, 30, 31, 34, 25, 33, 31, 8,
							25, 27, 22, 22, 28, 26, 20, 21,
							16, 12, 19, 21, 17, 20, 19, 23,
							25, 19, 20, 18, 26, 26, 10, 26 };
	
    private int getAbsoluteScale( int expectedMax, double currentMax, double value )
    {
    	//double ratio = Math.log( Math.abs(value/currentMax) ) / Math.log(2.);
    	//int scaledValue = (int)( Math.ceil( (expectedMax-1) + (expectedMax/16) * ratio ) );
    	double db = (20*Math.log(currentMax/value))*3/4;
    	
    	int scaledValue = expectedMax - 1 - (int)db;
    	
    	return scaledValue = (scaledValue > 0) ? scaledValue : 0;
    }

	
    private int[] getAbsoluteScale( int expectedMax, double[] array ) 
    {
		int[] result = new int[array.length];	
		double currentMax = getMax( array );
		
        for( int i = 0; i < array.length; i++ )
		{
			result[i] = getAbsoluteScale( expectedMax, currentMax, array[i] );
		}
		
		return result;
	}
    
    
    private double getMax( double[] array )
    {
    	double max = 0.;
    	
    	for( double value: array )
    	{
    		if( value > max ) max = value;
    	}
    	
    	return max;
    }
    
    
	public void testGetHarmonics()
	{
		String userDir = System.getProperty("user.dir");
		File waveFile = new File( userDir + "/src/xazahouse/common/math/test/square.wav" );
		
		try
		{
			int[] audioData = loadWave( waveFile );
			int harmonicNumber = expectedResult.length;
			double[] harmonics = MathTool.getSerie( audioData, harmonicNumber );
			int harmonicRange = 128;
			int[] k5kHarmonic = getAbsoluteScale( harmonicRange, harmonics );
			
			for( int i = 0; i < harmonicNumber; i++ )
			{
				Assert.assertEquals( "Harmonic : " + i, expectedResult[i], k5kHarmonic[i] );
			}
		}
		catch( Exception e )
		{
			e.printStackTrace();
			Assert.fail( e.getMessage() );
		}
	}
	
	
	public void testGetHarmonics_SecondTime()
	{
		String userDir = System.getProperty("user.dir");
		File waveFile = new File( userDir + "/src/xazahouse/common/math/test/square.wav" );
		
		try
		{
			int[] audioData = loadWave( waveFile );
			int harmonicNumber = expectedResult.length;
			double[] harmonics = MathTool.getSerie( audioData, harmonicNumber );
			int harmonicRange = 128;
			int[] k5kHarmonic = getAbsoluteScale( harmonicRange, harmonics );
			
			for( int i = 0; i < harmonicNumber; i++ )
			{
				//System.out.println( "Harmonic : " + i + " : " + expectedResult[i] + " : " + k5kHarmonic[i] );
				//Assert.assertEquals( "Harmonic : " + i, expectedResult[i], k5kHarmonic[i] );
			}
		}
		catch( Exception e )
		{
			Assert.fail( e.getMessage() );
		}
	}
	
	
	public void testGetHarmonics_Haa()
	{
		String userDir = System.getProperty("user.dir");
		File waveFile = new File( userDir + "/src/xazahouse/common/math/test/haa.wav" );
		
		try
		{
			int[] audioData = loadWave( waveFile );
			int harmonicNumber = expectedResult.length;
			double[] harmonics = MathTool.getSerie( audioData, harmonicNumber );
			int harmonicRange = 128;
			int[] k5kHarmonic = getAbsoluteScale( harmonicRange, harmonics );
			
			Assert.assertEquals( "Harmonic 0", 118, k5kHarmonic[0] );
			Assert.assertEquals( "Harmonic 63", 66, k5kHarmonic[63] );
		}
		catch( Exception e )
		{
			Assert.fail( e.getMessage() );
		}
	}
	
	
	public void testGetHarmonics_H1_127()
	{
		String userDir = System.getProperty("user.dir");
		File waveFile = new File( userDir + "/src/xazahouse/common/math/test/trirev.wav" );
		
		try
		{
			int[] audioData = loadWave( waveFile );
			int harmonicNumber = expectedResult.length;
			double[] harmonics = MathTool.getSerie( audioData, harmonicNumber );
			int harmonicRange = 128;
			int[] k5kHarmonic = getAbsoluteScale( harmonicRange, harmonics );
			
			double[] db = new double[k5kHarmonic.length];
			//Assert.assertEquals( "Harmonic 1", 127, k5kHarmonic[0] );
			for( int i = 0; i < k5kHarmonic.length; i++ )
			{	
				//System.out.println( "Rea H" + i + ": " + harmonics[i] );
				double ratio = Math.abs(harmonics[i]/getMax(harmonics) );
				//if( ratio < .0001 ) ratio = .0000000001;
				db[i] = Math.abs( Math.log(ratio)/Math.log(2.) );
				//System.out.println( "Rat   " + i + ": " + ratio );
				System.out.println( "db    " + i + ": " + (int)(127 - 7.5*db[i]) );
				
				//System.out.println( "Rat   " + i + ": " + ratio );
				//System.out.println( "db    " + i + ": " + db[i] );
				//System.out.println( "Log   " + i + ": " + 20*Math.log(ratio) );
				//System.out.println( "Log 2 " + i + ": " + Math.log(ratio)/Math.log(2.) );
				
				
				//System.out.println( "K5K H" + i + ": " + k5kHarmonic[i] );
			}
		}
		catch( Exception e )
		{
			Assert.fail( e.getMessage() );
		}
	}
	
	public void testGetHarmonics_Glass()
	{
		String userDir = System.getProperty("user.dir");
		File waveFile = new File( userDir + "/src/xazahouse/common/math/test/sine.wav" );
		
		try
		{
			int[] audioData = loadWave( waveFile );
			int harmonicNumber = expectedResult.length;
			double[] harmonics = MathTool.getSerie( audioData, harmonicNumber );
			int harmonicRange = 128;
			int[] k5kHarmonic = getAbsoluteScale( harmonicRange, harmonics );
			
			for( int i = 0; i < harmonicNumber; i++ )
			{
				System.out.println( "Harmonic : " + i + " : " + harmonics[i]/getMax(harmonics) );
			}
		}
		catch( Exception e )
		{
			Assert.fail( e.getMessage() );
		}
	}
	
	
	public int[] loadWave( final File file )
	throws Exception
	{
		AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(file);;
		AudioFormat format = audioInputStream.getFormat();
		byte[] audioBytes = new byte[(int) (audioInputStream.getFrameLength() * format.getFrameSize())];;
		int[] audioData = null;
		
		audioInputStream.read(audioBytes);
		
		if( format.getSampleSizeInBits() == 16 )
		{
			int nlengthInSamples = audioBytes.length / 2;
			audioData = new int[nlengthInSamples];
			
			if( format.isBigEndian() )
			{
				for( int i = 0; i < nlengthInSamples; i++ )
				{
					/* First byte is MSB (high order) */
					int MSB = (int) audioBytes[2*i];
					/* Second byte is LSB (low order) */
					int LSB = (int) audioBytes[2*i+1];
					audioData[i] = MSB << 8 | (255 & LSB);
				}
			}
			else
			{
				for (int i = 0; i < nlengthInSamples; i++)
				{
					/* First byte is LSB (low order) */
					int LSB = (int) audioBytes[2*i];
					/* Second byte is MSB (high order) */
					int MSB = (int) audioBytes[2*i+1];
					audioData[i] = MSB << 8 | (255 & LSB);
				}
			}
		}
		else if (format.getSampleSizeInBits() == 8)
		{
			int nlengthInSamples = audioBytes.length;
			audioData = new int[nlengthInSamples];
			
			if (format.getEncoding().toString().startsWith("PCM_SIGN"))
			{
				for (int i = 0; i < audioBytes.length; i++)
				{
					audioData[i] = audioBytes[i] - 128;
				}
			}
			else
			{
				for (int i = 0; i < audioBytes.length; i++)
				{
					audioData[i] = audioBytes[i];
				}
			}
		}
		
		return audioData;
	}
}