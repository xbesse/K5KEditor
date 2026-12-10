package xc.math.genetic;

import java.util.LinkedList;
import java.util.Queue;

public final class DNAPool
{	
	private final Queue<DNA> used = new LinkedList<DNA>();
	private final Queue<DNA> released = new LinkedList<DNA>();
	
	DNAPool(){}
	
	
	public DNA get( boolean isPeriodic )
	{
		DNA returned = released.poll();
		
		if( returned == null )
		{
			returned = new DNA( isPeriodic );
		}
		
		used.add( returned );
		
		return returned;
	}
	
	
	public void release( DNA dna )
	{
		if( !used.remove(dna) ) return;
		if( released.contains(dna) ) return;
		
		released.add(dna);
	}
	
	
	public void remove( DNA dna )
	{
		if( !used.remove(dna) ) return;
		if( released.contains(dna) ) released.remove(dna);
	}
	
	
	public int usedSize()
	{
		return used.size();
	}
	
	
	public int releasedSize()
	{
		return released.size();
	}
	
	void clear()
	{
		used.clear();
		released.clear();
	}
}