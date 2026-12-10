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
package xc.math.genetic.test;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import xc.math.genetic.DNA;
import xc.math.genetic.GA;
import xc.math.genetic.Period;
import junit.framework.TestCase;


public class GeneticTestCase extends TestCase 
{
	int[] harmonicModel = { 	127, 110, 110, 110,    110, 110, 110, 110,
	100, 100, 100, 100,       90,   90,   90,   90,
	100, 100, 110, 110,    120, 121, 122, 123,
	122, 121, 120, 119,    118, 117, 116, 115,
	
	114, 113, 112, 111,    110, 110, 110, 110,
	100, 100, 100, 100,       90,   90,   90,   90,
	  80,   80,    80,   80,        70,   70,   70,   70,
	  60,   60,    60,   60,        50,   40,   30,   20 };


	int[] formantModel = {	100, 100, 100, 100,     100, 100, 100, 100,
		110, 110, 110, 110,     120, 120, 120, 120,
		110, 110, 110, 110,     100, 100, 100, 100,
		  90,   90,    90,   90,        80,   80,   80,   80,
		  
		  70,   70,    70,   70,        60,   60,   60,   60,
		  50,   50,    50,   50,        40,   40,   40,   40,
		  30,   30,    30,   30,        20,   20,   20,   20,
		  30,   40,    50,   60,        70,   80,   90,   80,
		  
		  70,   60,    50,   60,        70,   80,   90, 100,
		110, 120, 110, 100,        90,   80,   70,   60,
		  50,   40,   30,    20,         30,   40,   50,  60,
		  70,   60,    50,   60,        70,   80,   90, 100,
		  
		110, 120, 110, 100,        90,   80,   70,   60,  
		  50,   40,   30,    20,         30,   40,   50,  60,
		  70,   60,    50,   60,        70,   80,   90, 100,
		110, 120, 110, 100,        90,   80,   70,   60 };
	
	int sampleNumber = 24;
	int harmonicNumber = 64;
	Period[] p = new Period[sampleNumber];
	
	
	public void setUp()
	{
		for( int s = 0; s < sampleNumber; s++ )
		{
			int[] samples = new int[harmonicNumber];
		
			for( int h = 0; h < harmonicNumber; h++ )
			{
				int formantIndex = Period.getFormantIndex(h) + s;
				int value = harmonicModel[h] - formantModel[formantIndex];
		
				if( value < 0 ) value = 0;
		
				samples[h] = value;
			}
		
			p[s] = new Period( samples, s, 64 );
		}
	}
	
	public GeneticTestCase() 
	{
		super();
	}


	public GeneticTestCase(String arg0) 
	{
		super(arg0);
	}
	
	
	public void testWithThread()
	{
		int counterLimit = 100;
		int size = 150;
		boolean isPeriodic = true;
		double survivors = .04;
				
		GA pop = new GA( p, counterLimit, survivors, size, isPeriodic );
		GATestListener listener = new GATestListener();
		pop.addGAListener(listener);
		
		int poolSize = 1;
		ExecutorService pool = Executors.newFixedThreadPool(poolSize);
		pool.submit(pop);
		
		System.out.println("Start");
		System.out.println(pool.isTerminated());
	}
	
	
//	public void testAddFormant()
//	{
//		int count = 1;
//		
//		for( int i = 0; i < count; i++ )
//		{
//			GA pop = addFormant();
//		}
//	}
	
	
	public GA addFormant()
	{	
		int counterLimit = 100;
		int size = 150;
		boolean isPeriodic = true;
		double survivors = .04;
				
		GA pop = new GA( p, counterLimit, survivors, size, isPeriodic );
		GATestListener listener = new GATestListener();
		pop.addGAListener(listener);
		
		DNA dna = pop.call();

		int[] harmonix = dna.getHarmonics();
		int[] formanx = dna.getFormants();
		
		//print( harmonix );
		//print( formanx );
		
//		for( int i = 0; i < 64; i++ )
//		{
//			if( (i/8)*8 == i ) System.out.println(""); 
//			System.out.print( (harmonicModel[i] - harmonix[i])  + " " );
//		}
//		
//		System.out.println(""); 
//		 
//		for( int i = 0; i < 128; i++ )
//		{
//			if( (i/8)*8 == i ) System.out.println(""); 
//			System.out.print( (formantModel[i] - formanx[i]) + " " );	
//		}
		
		return pop;
	}
	
	
	void print( int[] data )
	{
		String log = "";
		
		for( int i = 0; i < data.length; i++ )
		{
			if( (i/8)*8 == i ) 
			{
				System.out.println( log );
				log = ""; 
			}
			log += data[i] + " ";	
		}
	}
}