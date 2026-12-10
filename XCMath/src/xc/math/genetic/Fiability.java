package xc.math.genetic;

import java.util.ArrayList;

public class Fiability
{
	public final int[] harmonics;
	public final int[] formants;
	private final ArrayList<ArrayList<Integer>> formantsList = new ArrayList<ArrayList<Integer>>();
	
	public Fiability( Period[] periods )
	{
		harmonics = new int[DNA.HARMONICS];
		formants = new int[DNA.FORMANTS];
		for( int i = 0; i < DNA.FORMANTS; i++ )
		{
			formantsList.add( i, new ArrayList<Integer>() );
		}
		
		calculateFormants( periods );
		calculateHarmonics();
	}
	
	
	private void calculateFormants( Period[] periods )
	{
		for( Period aPeriod : periods )
		{
			int frequency = aPeriod.getFrequency();

			for( int i = 0; i < harmonics.length; i++ )
			{
				int formantIndex = Period.getFormantIndex( i ) + frequency;
				
				if( formantIndex > formants.length - 1 ) formantIndex = formants.length - 1;

				formants[formantIndex]++;
				ArrayList<Integer> list =  formantsList.get(formantIndex);
				list.add(i);
			}
		}
	}
	
	
	private void calculateHarmonics()
	{
		for( ArrayList<Integer> list: formantsList )
			for( int i: list )
				if( list.size() > harmonics[i] ) harmonics[i] = list.size();
	}
}
