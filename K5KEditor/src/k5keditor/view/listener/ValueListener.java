package k5keditor.view.listener;

import java.awt.AWTEvent;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.view.K5KObjectRetreiver;
import k5keditor.view.model.ValueModel;

public class ValueListener extends AbstractValueListener {

	public ValueListener(final K5KType type, final int dataIndex, final ValueModel model, final int delta) {
		super(type, dataIndex, model, delta);
	}

	@Override
	void updateData(AWTEvent e) {
		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(type);
		k5kObject.setData(dataIndex, (Integer) model.getSelectedItem() + delta);
	}
}
