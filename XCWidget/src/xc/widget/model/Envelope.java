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
package xc.widget.model;


/**
 * This class handle data logic for envelope. It is imutable.<br>
 * The number of data should be an odd number. If not, sets it to closest number.
 * Data are ordered :<br>
 * Level 1, Time 1, Level 2, Time 2, ...., Level 3<p>
 * Level value should be lower than <code>#getMaxLevelValue()</code>.
 * Time value sould be lower than <code>#getMaxTimeValue()</code>.
 * All values are positives
 * 
 * @author Xavier Besse 
 */
public final class Envelope
{
	public final static int MINIMUM_TIME_SIZE = 1;
	public final static int MINIMUM_LEVEL_SIZE = MINIMUM_TIME_SIZE + 1;
	public final static int MINIMUM_VALUE = 0;
	
	private final int[] levels;
	private final int[] times;
	private final int maxLevelValue;
	private final int maxTimeValue;
	
	
	/**
	 * Constructs a new <code>Envelope</code> with <code>MINIMUM_TIME_SIZE</code>,
	 * <code>MINIMUM_LEVEL_SIZE</code> and <code>MINIMUM_VALUE</code> as default values.
	 */
	public Envelope()
	{
		levels = new int[MINIMUM_LEVEL_SIZE];
		times = new int[MINIMUM_TIME_SIZE];
		maxLevelValue = MINIMUM_VALUE;
		maxTimeValue = MINIMUM_VALUE;
	}
	
	
	/**
	 * Constructs a new <code>Envelope</code> given the parameters.
	 * Verifies that <code>maxLevelValue</code> and <code>maxTimeValue</code>
	 * are > <code>MINIMUM_VALUE</code>.
	 * Verifies levels and times.
	 * 
	 * @param maxLevelValue - the maximum level value
	 * @param maxTimeValue - the maximum time value
	 * @param levels - the level values
	 * @param times - the time values
	 */
	public Envelope( int maxLevelValue, int maxTimeValue, int[] levels, int[] times )
	{
		//Verify maximum value
		this.maxLevelValue = verifyMaximum( maxLevelValue );
		this.maxTimeValue = verifyMaximum( maxTimeValue );
		
		if( (levels == null) || (times == null) || times.length + 1 != levels.length )
		{
			this.times = new int[MINIMUM_TIME_SIZE];
			this.levels = new int[MINIMUM_LEVEL_SIZE];
		}
		else
		{
			this.times = boundValues( times, maxTimeValue );
			this.levels = boundValues( levels, maxLevelValue );
		}
	}
	
	
	private int verifyMaximum( int max )
	{
		if( max < MINIMUM_VALUE ) return MINIMUM_VALUE;
		return max;
	}
	
	
	private int[] boundValues( int[] data, int maxDataValue )
	{
		int[] workingData = new int[data.length]; 
		
		for( int i = 0; i < data.length; i++ )
		{
			workingData[i] = verifyValue( data[i], maxDataValue );
		}
		
		return workingData;
	}
	
	
	private int verifyValue( int value, int maxValue )
	{
		if( value > maxValue ) return maxValue;
		if( value < MINIMUM_VALUE ) return MINIMUM_VALUE;
		return value;
	}
	
	
	/**
	 * Obtains the level value at the given <code>index</code>
	 * 
	 * @param index - the index
	 * @return the level value
	 * @exception ArrayIndexOutOfBoundsException if an invalid index was given
	 */
	public int getLevel( int index )
	{
		return levels[index];
	}
	
	
	/**
	 * Obtains the time value at the given <code>index</code>
	 * 
	 * @param index - the index
	 * @return the time value
	 * @exception ArrayIndexOutOfBoundsException if an invalid index was given
	 */
	public int getTime( int index )
	{
		return times[index];
	}
	
	
	/**
	 * Obtains the maximum value that <code>#getLevel(int)</code> can return.
	 * 
	 * @return the maximum level value
	 */
	public int getMaxLevelValue()
	{
		return maxLevelValue;
	}
	
	
	/**
	 * Obtains the maximum value that <code>#getTime(int)</code> can return.
	 * 
	 * @return the maximum time value
	 */
	public int getMaxTimeValue()
	{
		return maxTimeValue;
	}
	
	
	/**
	 * Obtains the number of time value handled by this <code>Envelope</code>.
	 * 
	 * @return the number of time value
	 */
	public int getTimeSize()
	{
		return times.length;
	}
	
	
	/**
	 * Obtains the number of level value handled by this <code>Envelope</code>.
	 * 
	 * @return the number of level value
	 */
	public int getLevelSize()
	{
		return levels.length;
	}
}