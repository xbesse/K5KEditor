package k5keditor.view.listener;

import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;

import javax.swing.JComboBox;

import k5keditor.view.model.StringDataModel;

public class EmptyStringDataListener implements MouseWheelListener {

	@Override
	public void mouseWheelMoved(MouseWheelEvent arg0) {
		if (arg0.getScrollType() == MouseWheelEvent.WHEEL_UNIT_SCROLL) {
			final JComboBox combo = (JComboBox) arg0.getSource();
			final StringDataModel model = (StringDataModel) combo.getModel();
			int index = combo.getSelectedIndex();

			if (arg0.getWheelRotation() > 0) {
				index--;
			} else {
				index++;
			}
			if (index >= 0 && index < model.getSize()) {
				model.setSelectedItem(model.getElementAt(index));
			}

			combo.updateUI();
		}
	}
}
