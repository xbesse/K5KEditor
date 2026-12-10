package k5keditor.view.menu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.model.ModelManager;
import k5keditor.view.toolbar.SourceSelectorToolbar;

public class CopySourceListener implements ActionListener {

	@Override
	public void actionPerformed(ActionEvent evt) {
		final AbstractK5KObject toneModel = ModelManager.getInstance().getToneModel();
		final AbstractK5KObject object = toneModel.get(K5KType.SOURCES[SourceSelectorToolbar.getInstance().getSelectedSourceNumber()]);

		ModelManager.getInstance().copy(object);
	}
}
