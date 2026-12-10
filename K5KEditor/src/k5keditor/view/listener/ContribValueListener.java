package k5keditor.view.listener;

import java.awt.AWTEvent;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;

import javax.swing.JComboBox;

import k5keditor.view.K5kPanel;
import k5keditor.view.model.ValueModel;

public class ContribValueListener implements MouseWheelListener, ActionListener {

	@Override
	public void mouseWheelMoved(MouseWheelEvent evt) {
		if (evt.getScrollType() == MouseWheelEvent.WHEEL_UNIT_SCROLL) {
			final JComboBox combo = (JComboBox) evt.getSource();
			final ValueModel model = (ValueModel) combo.getModel();
			final int currentValue = (Integer) model.getSelectedItem();
			if (evt.getWheelRotation() > 0) {
				model.setSelectedItem(new Integer(currentValue - 1));
			} else {
				model.setSelectedItem(new Integer(currentValue + 1));
			}

			updateData(evt);
		}
	}

	public void updateData(AWTEvent arg0) {
		final JComboBox combo = (JComboBox) arg0.getSource();
		((K5kPanel) combo.getParent()).refreshData();
		combo.updateUI();
	}

	@Override
	public void actionPerformed(ActionEvent arg0) {
		updateData(arg0);
	}
}
