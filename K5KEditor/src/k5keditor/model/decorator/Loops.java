package k5keditor.model.decorator;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KObjectDecorator;

public class Loops extends K5KObjectDecorator {

	public Loops(AbstractK5KObject packed) {
		super(packed);
	}

	public void setData(final int index, final EnumLoop value) {
		packed.setData(index, value.getValue());
	}

	public EnumLoop getLoopData(final int index) {
		return EnumLoop.getLoop(getData(index));
	}
}
