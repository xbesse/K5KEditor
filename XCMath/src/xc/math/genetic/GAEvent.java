package xc.math.genetic;

import java.util.EventObject;


public final class GAEvent
extends EventObject
{
	private int generation = 0;
	private double precision = 0.;
	private long elapsedTime = 0L;
	private static final long serialVersionUID = 1L;
	
	
	public GAEvent( GA source )
	{
		super(source);
	}
	
	
	void setGeneration( int generation )
	{
		this.generation = generation;
	}
	
	
	public int getGeneration()
	{
		return generation;
	}
	
	
	void setPrecision( double precision )
	{
		this.precision = precision;
	}
	
	
	public double getPrecision()
	{
		return precision;
	}
	
	
	void setElapsedTime( long time )
	{
		this.elapsedTime = time;
	}
	
	
	public long getElapsedTime()
	{
		return elapsedTime;
	}
}
