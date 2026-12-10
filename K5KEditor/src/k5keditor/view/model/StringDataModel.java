package k5keditor.view.model;

import javax.swing.ComboBoxModel;
import javax.swing.event.ListDataListener;

public class StringDataModel implements ComboBoxModel {

	private final String[] datas;
	private String selectedItem;

	public StringDataModel(String[] datas) {
		this.datas = datas;
		selectedItem = datas[0];
	}

	@Override
	public void addListDataListener(ListDataListener arg0) {
		// TODO Auto-generated method stub

	}

	@Override
	public String getElementAt(int arg0) {
		return datas[arg0];
	}

	@Override
	public int getSize() {
		return datas.length;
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
	public void setSelectedItem(Object item) {
		if (item instanceof String) {
			selectedItem = (String) item;
		}
	}

}
