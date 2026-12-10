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
package xc.math.genetic;


public final class DNA
implements Comparable<DNA>
{	
	public final static int MAX_VALUE = 127;
	public final static int HARMONICS = 64;
	public final static int FORMANTS = 128;
	
	int fitness;
	int[] harmonics;
	int[] formants;

	
	public DNA( boolean isPeriodic )
	{
		harmonics = new int[HARMONICS];
		formants = new int[FORMANTS];
		
		for( int i = 0; i <  HARMONICS; i++ )
		{
			harmonics[i] = (int)Math.rint(Math.random()* MAX_VALUE);
		}
		
		if( isPeriodic ) harmonics[0] = MAX_VALUE;
		
		int startingPoint = (int)Math.rint(Math.random()*MAX_VALUE);
		formants[0] = startingPoint;
		int bias = 10;
		for( int i = 1; i < FORMANTS; i++ )
		{
			int value = formants[i-1] - bias;
			value += (int)Math.rint(Math.random()*bias*2);
			
			formants[i] = value;
			
			if( value > MAX_VALUE ) formants[i] = MAX_VALUE;
			if( value < 0 ) formants[i] = 0;
		}
	}
	
	
	public final int compareTo( DNA dna )
	{
		if( fitness > dna.fitness )
		{
			return 1;
		}
		else if( fitness < dna.fitness ) { return -1; }

		return 0;
	}
	
	
	public final int getFitness()
	{
		return fitness;
	}


	public int[] getHarmonics()
	{
		int[] nuHarmonics = new int[HARMONICS];
		System.arraycopy( harmonics, 0, nuHarmonics, 0, HARMONICS );
		return nuHarmonics;
	}
	
	
	public int[] getFormants()
	{
		int[] nuFormants = new int[FORMANTS];
		System.arraycopy( formants, 0, nuFormants, 0, FORMANTS );
		return nuFormants;
	}
	
	
	public void childrenize( DNA father, DNA mother)
	{
		DNA first = null;
		DNA second = null;
		
		if( Math.random() < 0.5 )
		{
			first = father;
			second = mother;
		}
		else
		{
			first = mother;
			second = father;
		}
		
		double harmonicRandom = Math.random();
		int harmonicCrossing = (int)Math.ceil(Math.random()*HARMONICS);
		
		for( int i = 0; i < harmonicCrossing; i++ )
			harmonics[i] = first.harmonics[i];
		for( int i = harmonicCrossing; i < HARMONICS; i++ )
			harmonics[i] = second.harmonics[i];
		
		double formantRandom = Math.random();
		int formantCrossing = (int)Math.ceil(Math.random()*FORMANTS);

		for( int i = 0; i < formantCrossing; i++ )
			formants[i] = first.formants[i];
		for( int i = formantCrossing; i < FORMANTS; i++ )
			formants[i] = second.formants[i];
		
		int harmonicFitness = parentFitness( first, second, harmonicRandom );
		int formantFitness = parentFitness( first, second, formantRandom );
		
		//fitness = ( father.fitness + mother.fitness ) / 2;
		fitness = (harmonicFitness + formantFitness) / 2;
	}
	
	
	private int parentFitness( DNA first, DNA second, double random )
	{
		double firstFitness = first.fitness * random;
		double secondFitness = second.fitness * ( 1. - random );
		
		return (int) (firstFitness + secondFitness);
	}
	
	
	public void mutate( Range harmonicRange, Range formantRange, int maxFitness )
	{
		int harmonicLength = harmonicRange.end - harmonicRange.start;
		int harmonicsIndex = harmonicRange.start + (int)Math.rint( Math.random() * harmonicLength );
		int harmonicsValue = harmonics[harmonicsIndex];
		harmonics[harmonicsIndex] = mutate( harmonicsValue, maxFitness );
		
		int formantLength = formantRange.end - formantRange.start;
		int formantIndex = formantRange.start + (int)Math.rint(Math.random()* formantLength );
		int formantValue = formants[formantIndex];
		formants[formantIndex] = mutate( formantValue, maxFitness );
	}
	

	private int mutate( final int value, int maxFitness )
	{	
		int deviation = fitness*100/maxFitness;
		int newValue = 0;
		
		if( deviation < 2 )
		{
			if( Math.random() < 0.5 )
				newValue = value - 1;
			else
				newValue = value + 1;
		}
		else
		{
			newValue = value - deviation + (int)Math.rint(Math.random()*(deviation *2));
		}
		
		if( newValue < 0 )
		{
			return 0;
		}
		if( newValue > DNA.MAX_VALUE )
		{
			return DNA.MAX_VALUE;
		}
		
		return newValue;
	}
	
	
	public void copyFrom( DNA dna )
	{
		fitness = dna.fitness;
		harmonics = dna.getHarmonics();
		formants = dna.getFormants();
	}
}