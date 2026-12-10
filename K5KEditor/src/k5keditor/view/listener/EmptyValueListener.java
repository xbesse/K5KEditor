package k5keditor.view.listener;

import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;

import javax.swing.JComboBox;

import k5keditor.view.model.ValueModel;

public class EmptyValueListener implements MouseWheelListener {

	@Override
	public void mouseWheelMoved(MouseWheelEvent e) {
		if (e.getScrollType() == MouseWheelEvent.WHEEL_UNIT_SCROLL) {
			final JComboBox combo = (JComboBox) e.getSource();
			final ValueModel model = (ValueModel) combo.getModel();
			final int currentValue = (Integer) model.getSelectedItem();
			if (e.getWheelRotation() > 0) {
				model.setSelectedItem(new Integer(currentValue - 1));
			} else {
				model.setSelectedItem(new Integer(currentValue + 1));
			}

			combo.updateUI();
		}
	}
}
