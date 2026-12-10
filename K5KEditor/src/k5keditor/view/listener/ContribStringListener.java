package k5keditor.view.listener;

import java.awt.AWTEvent;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;

import javax.swing.JComboBox;

import k5keditor.view.K5kPanel;
import k5keditor.view.model.StringDataModel;

public class ContribStringListener implements MouseWheelListener, ActionListener {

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

			updateData(arg0);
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
