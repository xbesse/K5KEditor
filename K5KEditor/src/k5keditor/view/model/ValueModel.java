package k5keditor.view.model;

import java.util.Arrays;

import javax.swing.ComboBoxModel;
import javax.swing.event.ListDataListener;

public class ValueModel implements ComboBoxModel {

	Integer[] values;
	Integer selectedItem;

	public ValueModel(final int start, final int end) {
		final int length = end - start + 1;
		values = new Integer[length];

		int aValue = start;

		for (int i = 0; i < values.length; i++) {
			values[i] = aValue;
			aValue++;
		}

		selectedItem = values[0];
	}

	@Override
	public void addListDataListener(ListDataListener arg0) {
		// TODO Auto-generated method stub

	}

	@Override
	public Integer getElementAt(int arg0) {
		return values[arg0];
	}

	@Override
	public int getSize() {
		return values.length;
	}

	@Override
	public void removeListDataListener(ListDataListener arg0) {
		// TODO Auto-generated method stub

	}

	@Override
	public Object getSelectedItem() {
		return selectedItem;
	}

	@Override
	public void setSelectedItem(Object arg0) {

		if (arg0 instanceof Integer) {
			final int index = Arrays.binarySearch(values, arg0);
			if (index >= 0 && index < values.length) {
				selectedItem = (Integer) arg0;
			}
		}
	}
}
