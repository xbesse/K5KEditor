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
package k5keditor.command;

import k5keditor.model.AbstractK5KObject;

public final class ValueEdition {
	private final AbstractK5KObject objectToEdit;
	private int index = -1;
	private boolean oneValue = true;
	private final Integer[] values;
	private Integer[] oldValues;

	public ValueEdition(final AbstractK5KObject theObject, final int index, final Integer value) {
		objectToEdit = theObject;
		this.index = index;
		values = new Integer[] { value };
		saveOldValues();
	}

	public ValueEdition(final AbstractK5KObject theObject, final Integer[] values) {
		objectToEdit = theObject;
		oneValue = false;
		this.values = new Integer[theObject.size()];
		System.arraycopy(values, 0, this.values, 0, values.length);
		saveOldValues();
	}

	private void saveOldValues() {
		oldValues = new Integer[objectToEdit.size()];
		for (int i = 0; i < objectToEdit.size(); i++) {
			oldValues[i] = Integer.valueOf(objectToEdit.getData(i));
		}
	}

	public void doIt() {
		if (oneValue) {
			objectToEdit.setData(index, values[0]);
		} else {
			for (int i = 0; i < values.length; i++) {
				objectToEdit.setData(i, values[i]);
			}
		}
	}

	public void undoIt() {
		if (oneValue) {
			objectToEdit.setData(index, oldValues[index]);
		} else {
			for (int i = 0; i < values.length; i++) {
				objectToEdit.setData(i, oldValues[i]);
			}
		}
	}
}