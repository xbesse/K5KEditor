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

import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.Callable;



public final class GA
implements Callable<DNA>
{
	private DNA[] population;
	private DNA[]  newPopulation;
	private DNA[]  workingPopulation;
	private DNA workingDNA;
	
	private final static int ROULETTE_SIZE = 1000;
	private final static int INIT_POP_FACTOR = 100;
	
	private int[] roulette = new int[ROULETTE_SIZE];
	private int stability = 0;
	private int survivorsNumber;
	private int populationSize;
	private int maxFitness;
	
	private final Period[] periods;
	
	private Range harmonicRange;
	private Range formantRange; 
	
	private ArrayList<GAListener> listeners = new ArrayList<GAListener>();
	
	
	public GA( Period[] periods,  int stability, double survivors, int populationSize, boolean isPeriodic )
	{
		this.stability = stability;
		this.periods = periods;
		this.populationSize = populationSize;
		survivorsNumber = (int)Math.ceil( populationSize*survivors );
		
		workingDNA = new DNA( isPeriodic );
		
		maxFitness = DNA.MAX_VALUE*periods[0].size()*periods.length;
		
		calculateRange( isPeriodic );		
		DNA[] initialPopulation = createInitialPopulation( isPeriodic );
		createPopulation( initialPopulation );
	}
	
	
	private DNA[] createInitialPopulation( boolean isPeriodic )
	{
		int initSize = populationSize*INIT_POP_FACTOR;
		DNA[] initialPopulation = new DNA[initSize];
		
		for( int i = 0; i < initSize; i++ )
		{
			initialPopulation[i] = new DNA( isPeriodic );
		}
		
		sort( initialPopulation );
		
		return initialPopulation;
	}
	
	
	private void createPopulation( DNA[] initialPopulation )
	{
		population = new DNA[populationSize];
		newPopulation = new DNA[populationSize];
		for( int i = 0; i < populationSize; i++ ) 
		{
			population[i] = initialPopulation[i];
			newPopulation[i] = initialPopulation[i + populationSize];
		}
	}
	
	
	private void calculateRange( boolean isPeriodic )
	{
		int harmonicStart = 0;
		if( isPeriodic ) harmonicStart = 1;
		
		int harmonicEnd = 63;
		int harmonicToFormantLength = Period.getFormantIndex( harmonicEnd );
		int formantStart = 127;
		int formantEnd = 0;
		
		for( Period period: periods )
		{
			int frequency = period.getFrequency();
			if( frequency < formantStart ) formantStart = frequency;
			int end = harmonicToFormantLength + frequency;
			if( end > formantEnd ) formantEnd = end;
		}
		
		harmonicRange = new Range( harmonicStart, harmonicEnd );
		formantRange = new Range( formantStart, formantEnd );
	}
	
	
	private void sort( DNA[] population )
	{
		for( DNA dna: population ) evaluate( dna );
		Arrays.sort( population );
	}
	
	
	private void evaluate( DNA dna )
	{
		int[] harmonics = dna.harmonics;
		int[] formants = dna.formants;
		int fitness = 0;

		for( Period aPeriod : periods )
		{
			int frequency = aPeriod.getFrequency();

			for( int i = 0; i < harmonics.length; i++ )
			{
				int formantIndex = Period.getFormantIndex( i ) + frequency;
				
				if( formantIndex > formants.length - 1 ) formantIndex = formants.length - 1;

				int harmonicValue = harmonics[i] - formants[formantIndex];

				if( harmonicValue < 0 ) harmonicValue = 0;

				int currentFitness = harmonicValue - aPeriod.getHarmonic( i );

				if( currentFitness < 0 )
				{
					currentFitness = aPeriod.getHarmonic( i ) - harmonicValue;
				}

				fitness += currentFitness;
			}
		}
		
		dna.fitness = fitness;
	}
	
	
	public  DNA call()
	{
		sort(population);
		GAEvent event = new GAEvent(this);
		long startTime = System.currentTimeMillis();
		
		int count = 0;
		double lastPrecision = computePrecision();
		int generation = 0;
		while( count < stability )
		{
			evolve();
			sort(population);
			double currentPrecision = computePrecision();
			
			if( lastPrecision == currentPrecision )
			{
				count++;
			}
			else
			{
				lastPrecision = currentPrecision;
				count = 0;
			}
			
			generation++;
			event.setGeneration(generation);
			
			event.setPrecision(currentPrecision);
			
			long elapsedTime = System.currentTimeMillis() - startTime;
			event.setElapsedTime(elapsedTime);
			
			fireGAEvolved(event);
		}
		
		return population[0];
	}
	
	
	private double computePrecision()
	{
		return population[0].fitness*100./maxFitness;
	}
		
	
	private void evolve()
	{		
		for( int i = 0; i < survivorsNumber; i++ )
		{
			newPopulation[i] = population[i];
		}
		
		generateRoulette();
		
		for( int i = survivorsNumber; i < populationSize; i++ )
		{
			int fatherIdx = roulette[(int)Math.rint( Math.random() * ( ROULETTE_SIZE - 1) )];
			int motherIdx = roulette[(int)Math.rint( Math.random() * ( ROULETTE_SIZE - 1) )];
			
			//DNA substitutionDNA = newPopulation[i];
			newPopulation[i] = workingDNA;
			//workingDNA = substitutionDNA;
			workingDNA = population[i];
			
			DNA father = population[fatherIdx];
			DNA mother = population[motherIdx];
			newPopulation[i].childrenize( father, mother );
			newPopulation[i].mutate( harmonicRange, formantRange, maxFitness );
		}
		
		workingPopulation = population;
		population = newPopulation;
		newPopulation = workingPopulation;
	}
	
	
	private void generateRoulette()
	{
		int globalFitness = 0;
		
		for( DNA dna: population ) globalFitness += dna.fitness;
		
		int startingPosition = 0;
		for( int idx = 0; idx < populationSize; idx++ )
		{
			int positions = (int)Math.rint((double)(population[idx].fitness * ROULETTE_SIZE) / (double)globalFitness);
			
			for( int i = startingPosition; i < startingPosition + positions; i++ )
			{
				roulette[i] = populationSize - idx - 1;
			}
			
			startingPosition = positions;
		}
	}
	
	
	public void addGAListener( GAListener listener )
	{
		listeners.add(listener);
	}
	
	
	private void fireGAEvolved( GAEvent event )
	{
		for( GAListener l: listeners ) l.gaEvolved(event);
	}
}