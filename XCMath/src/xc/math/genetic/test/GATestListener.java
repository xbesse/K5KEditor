package xc.math.genetic.test;

import xc.math.genetic.GAEvent;
import xc.math.genetic.GAListener;

public class GATestListener
implements GAListener
{

	public void gaEvolved( GAEvent event )
	{
		System.out.println(event.getPrecision());
	}
}
