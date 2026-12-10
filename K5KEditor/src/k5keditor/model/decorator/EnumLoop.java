package k5keditor.model.decorator;

import k5keditor.model.K5KType;

public enum EnumLoop {
	OFF(0), LOOP1(1), LOOP2(2);

	private static int max = 64;
	private int value;

	private EnumLoop(int value) {
		this.value = value;
	}

	public static final EnumLoop getLoopFromKa1(final int level1, final int level2) {

		if (level1 >= max && level2 >= max) {
			return LOOP1;
		}
		if (level1 < max && level2 >= max) {
			return LOOP2;
		}

		return OFF;
	}

	private static final int getLevel1ToStore(final int level, final EnumLoop loop) {

		if (loop == LOOP1) {
			return level + max;
		}

		return level;
	}

	private static final int getLevel2ToStore(final int level, final EnumLoop loop) {
		if (loop != OFF) {
			return level + max;
		}

		return level;
	}

	public static final int getLevelToStore(final K5KType type, final int level, final EnumLoop loop) {
		switch (type) {
		case LEVEL_1:
			return getLevel1ToStore(level, loop);
		case LEVEL_2:
			return getLevel2ToStore(level, loop);
		default:
			return level;
		}
	}

	public static final int getlevelToDisplay(final int level) {
		if (level >= max) {
			return level - max;
		}

		return level;
	}

	public static final EnumLoop getLoop(final int value) {
		for (final EnumLoop loop : EnumLoop.values()) {
			if (loop.value == value) {
				return loop;
			}
		}

		return null;
	}

	public int getValue() {
		return value;
	}
}
