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

import xc.widget.event.ModelEvent;

/**
 * This is an implementation of <code>Model</code> that is parameterized with
 * <code>Integer</code>
 * 
 * @author Xavier Besse
 * @see Model
 */
public final class IntegerModel extends ModelSkeleton<Integer> {
	public final static Integer DEFAULT_VALUE = new Integer(0);
	private int maxValue;

	/**
	 * Constructs a new <code>IntegerModel</code> according to the given the
	 * parameters. The minimum handled value is 0.
	 * 
	 * @param size
	 *            - the data size of this <code>IntegerModel</code>
	 * @param maxValue
	 *            - the maximum value this <code>IntegerModel</code> can handle.
	 */
	public IntegerModel(int size, int maxValue) {
		this.size = size;

		data = new Integer[size];
		for (int i = 0; i < size; i++)
			data[i] = DEFAULT_VALUE;

		this.maxValue = maxValue;
	}

	/**
	 * Constructs a new DefaultIntegerDataModel. Values are bounded with a
	 * maximum value. If a value is superior to maxValue, it is set to maxValue.
	 * 
	 * @param values
	 *            - an array of values
	 * @param maxValue
	 *            - the maximum value of each line
	 * @throws NullPointerException
	 *             if values is null.
	 */
	public IntegerModel(final Integer[] values, int maxValue) {
		size = values.length;

		data = new Integer[size];
		this.maxValue = maxValue;

		for (int i = 0; i < size; i++) {
			int workingValue = values[i];
			if (workingValue > maxValue)
				workingValue = maxValue;
			data[i] = workingValue;
		}
	}

	public final @Override
	void setData(int index, Integer value) {
		if (value == null)
			return;

		if (value > maxValue)
			value = maxValue;
		if (value < 0)
			value = 0;

		if (index >= 0 && index < size) {
			data[index] = value;
			fireDataChanged(new ModelEvent(this, index));
		}
	}

	public final void setSegment(int x1, int y1, int x2, int y2) {
		if (y1 >= maxValue || y2 >= maxValue)
			return;
		int length = x2 - x1;
		int count = 0;
		double inter = ((double) y2 - (double) y1) / (double) length;

		for (int i = x1; i < x2; i++) {
			setData(i, (int) ((double) y1 + inter * (double) count));
			count++;
		}
	}

	/**
	 * @see Model#getMaxDataValue()
	 */
	public final Integer getMaxDataValue() {
		return maxValue;
	}
	
	
	/**
	 * Sets the maximum value for this model.
	 * @param max the new maximum value
	 */
	public final void setMaxDataValue(final int max) {
		this.maxValue = max;
	}
}