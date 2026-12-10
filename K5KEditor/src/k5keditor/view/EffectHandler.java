package k5keditor.view;

import k5keditor.utils.Constant;

public final class EffectHandler {

	public final static int EFFECT_NUMBER = 48;
	private static EffectHandler[] list = null;
	private final int index;

	private EffectHandler(final int index) {
		this.index = index;
	}

	public String getType() {
		return toString();
	}

	public String getParameter(int num) {
		return Constant.getI18n("effectParameter" + index + "-" + num);
	}

	@Override
	public String toString() {
		return Constant.getI18n("effectType" + index);
	}

	public final static EffectHandler[] getList() {

		if (list == null) {
			list = new EffectHandler[EFFECT_NUMBER];
			for (int i = 0; i < EFFECT_NUMBER; i++) {
				list[i] = new EffectHandler(i);
			}
		}

		return list;
	}

	public final static EffectHandler get(final int index) {
		if (list == null) {
			getList();
		}

		return list[index];
	}
}
