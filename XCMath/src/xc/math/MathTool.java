/*
 * This program is free software; you can redistribute it and/or modify it under
 * the terms of the GNU General Public License as published by the Free Software
 * Foundation; either version 2 of the License, or any later version. This
 * program is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR
 * A PARTICULAR PURPOSE. See the GNU General Public License for more details.
 * You should have received a copy of the GNU General Public License along with
 * this program; if not, write to the Free Software Foundation, Inc., 59 Temple
 * Place - Suite 330, Boston, MA 02111-1307, USA.
 */
package xc.math;


public final class MathTool
{
	private MathTool(){}

	
	/**
	 * Computes a fourier given a sampled waveform and the desired number of harmonics.
	 * 
	 * @param waveform - the waveform
	 * @param nbHarmonics - the desired number of harmonics.
	 * @return the series
	 */
	public static double[] getSerie( final int[] waveform, int nbHarmonics )
	{
		Complex[] complexWaveform = convert( waveform );
		Complex[] complexSerie = computeSerie( complexWaveform );

		return computeAbsoluteSerie( complexSerie, nbHarmonics );
	}

	
	/**
	 * 
	 * @param waveform
	 * @return
	 */
	private static Complex[] convert( int[] waveform )
	{
		int nbSamples = waveform.length;
		Complex[] complexWaveform = new Complex[nbSamples];

		for( int i = 0; i < nbSamples; i++ )
		{
			complexWaveform[i] = new Complex( waveform[i], 0. );
		}

		return complexWaveform;
	}


	private static Complex[] computeSerie( Complex[] waveform )
	{
		int nbSamples = waveform.length;
		Complex[] harmonics = new Complex[nbSamples];

		Complex argument = new Complex( 1., 0. );

		for( int harmonicIdx = 0; harmonicIdx < nbSamples; harmonicIdx++ )
		{
			harmonics[harmonicIdx] = computeHarmonic( waveform, argument );
			argument = computeArgument( waveform, argument );
		}

		return harmonics;
	}


	private static double[] computeAbsoluteSerie( Complex[] complexSerie, int nbHarmonics )
	{
		double[] harmonics = new double[nbHarmonics];

		for( int i = 0; i < nbHarmonics; i++ )
		{
			harmonics[i] = Complex.abs( complexSerie[i + 1] );
		}

		return harmonics;
	}


	private static Complex computeHarmonic( Complex[] waveform, Complex argument )
	{
		int nbSamples = waveform.length;
		int firstSampleIdx = 0;
		int secondSampleIdx = 1;

		// initialize value with first sample...
		Complex value = new Complex( waveform[firstSampleIdx] );

		// ...and add...
		for( int sampleIdx = secondSampleIdx; sampleIdx < nbSamples; sampleIdx++ )
		{
			value.mul( argument );
			value.plus( waveform[sampleIdx] );
		}

		return value;
	}


	private static Complex computeArgument( Complex[] waveform, Complex argument )
	{
		int nbSamples = waveform.length;
		double twopi = Math.PI * 2;
		double angle = twopi / nbSamples;
		Complex omega = new Complex( Math.cos( angle ), -Math.sin( angle ) );
		argument.mul( omega );

		return argument;
	}
}