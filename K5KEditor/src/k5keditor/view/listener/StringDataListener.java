package k5keditor.view.listener;

import java.awt.AWTEvent;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;

import javax.swing.JComboBox;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.view.K5KObjectRetreiver;
import k5keditor.view.model.StringDataModel;

public class StringDataListener implements ActionListener, MouseWheelListener {

	private final K5KType type;
	private final int dataIndex;

	public StringDataListener(final K5KType type, final int dataIndex) {
		this.type = type;
		this.dataIndex = dataIndex;
	}

	@Override
	public void actionPerformed(ActionEvent arg0) {
		updateData(arg0);
	}

	private void updateData(AWTEvent arg0) {
		final int value = ((JComboBox) arg0.getSource()).getSelectedIndex();

		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(type);

		k5kObject.setData(dataIndex, value);
	}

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
			combo.updateUI();
		}

	}
}
