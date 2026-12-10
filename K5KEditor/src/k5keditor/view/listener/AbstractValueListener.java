package k5keditor.view.listener;

import java.awt.AWTEvent;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;

import javax.swing.JComboBox;

import k5keditor.model.K5KType;
import k5keditor.view.model.ValueModel;

public abstract class AbstractValueListener implements ActionListener, MouseWheelListener {

	protected int dataIndex;
	protected ValueModel model;
	protected K5KType type;
	protected int delta;

	public AbstractValueListener(final K5KType type, final int dataIndex, final ValueModel model, final int delta) {
		this.dataIndex = dataIndex;
		this.model = model;
		this.type = type;
		this.delta = delta;
	}

	@Override
	public void actionPerformed(ActionEvent arg0) {
		updateData(arg0);
	}

	abstract void updateData(AWTEvent e);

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
			updateData(e);
			combo.updateUI();
		}
	}
}
