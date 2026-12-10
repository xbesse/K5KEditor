package k5keditor.view.toneCommon;

import javax.swing.ComboBoxModel;
import javax.swing.event.ListDataListener;

public class DataModel implements ComboBoxModel {

	private EnumData selectedItem;
	private final EnumData[] dataModel;

	public DataModel(EnumData[] dataModel) {
		selectedItem = dataModel[0];
		this.dataModel = dataModel;
	}

	@Override
	public void addListDataListener(ListDataListener arg0) {
		// TODO Auto-generated method stub

	}

	@Override
	public EnumData getElementAt(int elm) {
		return dataModel[elm];
	}

	@Override
	public int getSize() {
		return dataModel.length;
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
		if (item instanceof EnumData) {
			selectedItem = (EnumData) item;
		}
	}
}
