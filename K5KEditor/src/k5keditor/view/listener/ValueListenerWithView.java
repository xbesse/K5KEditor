package k5keditor.view.listener;

import java.awt.AWTEvent;

import javax.swing.JComponent;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.view.K5KObjectRetreiver;
import k5keditor.view.K5kPanel;
import k5keditor.view.model.ValueModel;

public class ValueListenerWithView extends AbstractValueListener {

	public ValueListenerWithView(final K5KType type, final int dataIndex, final ValueModel model, final int delta) {
		super(type, dataIndex, model, delta);
	}

	@Override
	void updateData(AWTEvent arg0) {
		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(type);
		k5kObject.setData(dataIndex, (Integer) model.getSelectedItem() + delta);

		final JComponent comp = (JComponent) arg0.getSource();
		final K5kPanel panel = (K5kPanel) comp.getParent();
		panel.refreshView();
	}
}
