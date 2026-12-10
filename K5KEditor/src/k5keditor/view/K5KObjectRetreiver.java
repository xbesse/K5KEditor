package k5keditor.view;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.model.ModelManager;
import k5keditor.model.NullK5KObject;
import k5keditor.view.toolbar.SourceSelectorToolbar;

public class K5KObjectRetreiver {
	public final static AbstractK5KObject getModel(K5KType type) {
		final int source = SourceSelectorToolbar.getInstance().getSelectedSourceNumber();
		AbstractK5KObject k5kObject = ModelManager.getInstance().findFirst(K5KType.SOURCES[source], type);

		if (k5kObject == NullK5KObject.getInstance()) {
			k5kObject = ModelManager.getInstance().getToneModel().get(type);
		}

		return k5kObject;
	}
}
