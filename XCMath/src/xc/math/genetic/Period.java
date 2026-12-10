/*
 * Period.java - V1.0
 * xavier BESSE ( xbesse@wanadoo.fr )
 *
 * This program is free software; you can redistribute it and/or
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
package xc.math.genetic;


public final class Period
{
	private int[] harmonics;
	private int frequency = 0;
	private int amplitude = 0;
	private int max = 0;
	
	
	private static final int[] FormantIndex = { 0, 12, 19, 24, 28, 31, 34, 36,
											38, 40, 42, 43, 44, 46, 47, 48,
											49, 50, 51, 52, 53, 54, 54, 55,
											56, 56, 57, 58, 58, 59, 59, 60,
											61, 61, 62, 62, 63, 63, 63, 64,
											64, 65, 65, 66, 66, 66, 67, 67,
											67, 68, 68, 68, 69, 69, 69, 70,
											70, 70, 71, 71, 71, 71, 72, 72 };
	
	
	public Period( int[] harmonics, int frequency, int amplitude )
	{
		this.harmonics = harmonics;
		this.frequency = frequency;
		this.amplitude = amplitude;
		
		for( int i: harmonics ) max = Math.max( max, i );
	}
	
	
	public int getHarmonic( int index )
	{
		return harmonics[index];
	}
	
	
	public int getFrequency()
	{
		return frequency;
	}
	
	
	public int getAmplitude()
	{
		return amplitude;
	}
	
	
	public int size()
	{
		return harmonics.length;
	}
	
	
	public int max()
	{
		return max;
	}
	
	
	public final static int getFormantIndex( int harmonicIndex )
	{
		if( harmonicIndex < 0 ) return FormantIndex[0];
		if( harmonicIndex > 127 ) return FormantIndex[127];
		
		return FormantIndex[harmonicIndex];
	}
}