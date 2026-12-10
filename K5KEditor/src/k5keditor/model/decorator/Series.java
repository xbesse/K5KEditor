package k5keditor.model.decorator;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KObjectDecorator;

public class Series extends K5KObjectDecorator {

	public Series(final AbstractK5KObject packed) {
		super(packed);
	}

	public int getMaxValue() {
		int value;
		switch (packed.getType().getType()) {
		case LEVEL:
			value = 64;
			break;
		case RATE:
			value = 128;
			break;
		case LOUD_SOFT:
			value = 128;
			break;
		case FORMANT_BAND:
			value = 128;
			break;
		default:
			value = 0;
		}
		return value;
	}

	public void setLine(final int index, final int offset) {

		int xMin = index - Math.abs(offset);
		int xMax = index + Math.abs(offset);

		if (xMin < 0) {
			xMin = 0;
		}

		if (xMax >= packed.size()) {
			xMax = packed.size() - 1;
		}

		final int minLength = index - xMin;
		final double minInter = (double) offset / (double) minLength;
		int count = 0;
		for (int i = xMin; i < index; i++) {
			packed.setData(i, (int) ((double) packed.getData(i) + minInter * count));
			count++;
		}

		final int maxLength = xMax - index;
		final double maxInter = (double) offset / (double) maxLength;
		count = 0;
		for (int i = xMax; i > index; i--) {
			packed.setData(i, (int) ((double) packed.getData(i) + maxInter * count));
			count++;
		}
	}

	private void setOffset(final int index, final int theValue) {
		final int max = getMaxValue();

		final int nuValue = theValue + packed.getData(index);
		if (nuValue >= 0 && nuValue < max) {
			packed.setData(index, nuValue);
		}
		if (nuValue < 0) {
			packed.setData(index, 0);
		}
		if (nuValue >= max) {
			packed.setData(index, max - 1);
		}
	}

	public void setLargeValue(final int index, final int offset) {
		setLine(index, offset);
		setOffset(index, offset);
	}

	public void setOctave(final int offset) {
		final int length = packed.size();

		for (int i = 1; i < length; i *= 2) {
			setOffset(i - 1, offset);
		}
	}

	public void set5th(final int offset) {
		final int length = packed.size();

		for (int i = 3; i < length; i *= 2) {
			setOffset(i - 1, offset);
		}
	}

	public void setOdd(final int offset) {
		final int length = packed.size();

		for (int i = 0; i < length; i += 2) {
			setOffset(i, offset);
		}
	}

	public void setEven(final int offset) {
		final int length = packed.size();

		for (int i = 1; i < length; i += 2) {
			setOffset(i, offset);
		}
	}

	public void setBright(final int offset) {
		final int length = packed.size();

		final int middle = length / 2;

		for (int i = 0; i < middle; i++) {
			final int newValue = offset - i * offset / middle;
			setOffset(length - 1 - i, newValue);
		}
	}

	public void setDark(final int offset) {
		final int length = packed.size();

		final int middle = length / 2;

		for (int i = 0; i < middle; i++) {
			final int newValue = offset - i * offset / middle;
			setOffset(i, newValue);
		}
	}

	public void setAll(final int offset) {
		final int length = packed.size();

		for (int i = 0; i < length; i++) {
			setOffset(i, offset);
		}
	}

	public void invert() {
		final int length = packed.size();
		final int max = getMaxValue();

		for (int i = 0; i < length; i++) {
			packed.setData(i, max - packed.getData(i) - 1);
		}
	}

	public final void reverse() {
		final int length = packed.size();

		for (int i = 0; i < length / 2; i++) {
			final int buffer = packed.getData(i);
			packed.setData(i, packed.getData(length - i - 1));
			packed.setData(length - i - 1, buffer);
		}
	}

	public final void moveRight(final int offset) {
		final int length = packed.size();

		if (offset < 0) {
			moveLeft(Math.abs(offset));
			return;
		}

		if (offset >= length) {
			return;
		}

		final int width = length - 1;
		for (int i = width; i >= offset; i--) {
			packed.setData(i, packed.getData(i - offset));
		}

		for (int i = 0; i < offset; i++) {
			packed.setData(i, packed.getData(offset));
		}
	}

	public final void moveLeft(final int offset) {
		final int length = packed.size();

		if (offset < 0) {
			moveRight(Math.abs(offset));
			return;
		}

		if (offset >= length) {
			return;
		}

		final int width = length - offset;
		for (int i = 0; i < width; i++) {
			packed.setData(i, packed.getData(i + offset));
		}

		for (int i = width; i < length; i++) {
			packed.setData(i, packed.getData(width - 1));
		}
	}

	public final void multiply(final int theValue) {
		final int length = packed.size();
		final int max = getMaxValue();

		final int value = Math.abs(theValue);
		int newValue = 0;

		for (int i = 0; i < length; i++) {
			newValue = value * packed.getData(i);
			if (newValue >= 0 && newValue < max) {
				packed.setData(i, packed.getData(newValue));
				continue;
			}
			if (newValue < 0) {
				packed.setData(i, 0);
				continue;
			}
			if (newValue >= max) {
				packed.setData(i, max - 1);
			}
		}
	}

	public final void divide(final int theValue) {
		final int length = packed.size();
		final int max = getMaxValue();

		if (theValue == 0) {
			return;
		}

		final int value = Math.abs(theValue);
		int newValue = 0;

		for (int i = 0; i < length; i++) {
			newValue = packed.getData(i) / value;
			if (newValue >= 0 && newValue < max) {

				packed.setData(i, newValue);
				continue;
			}
			if (newValue < 0) {
				packed.setData(i, 0);
				continue;
			}
			if (newValue >= max) {
				packed.setData(i, max - 1);
			}
		}
	}

	public final void normalizeMul() {
		final int length = packed.size();
		final int max = getMaxValue();

		int maxValue = 0;

		for (int i = 0; i < length; i++) {
			if (packed.getData(i) > maxValue) {
				maxValue = packed.getData(i);
			}
		}

		final double coef = (double) max / (double) maxValue;

		for (int i = 0; i < length; i++) {
			setData(i, (int) ((double) packed.getData(i) * coef));
		}
	}

	public final void normalizeAdd() {
		final int length = packed.size();
		final int max = getMaxValue();

		int maxValue = 0;

		for (int i = 0; i < length; i++) {
			if (packed.getData(i) > maxValue) {
				maxValue = packed.getData(i);
			}
		}
		final int coef = max - maxValue;

		for (int i = 0; i < length; i++) {
			setData(i, packed.getData(i) + coef);
		}
	}

	public final void addNoise(final int depth) {
		final int length = packed.size();
		final int max = getMaxValue();
		int newValue = 0;

		for (int i = 0; i < length; i++) {
			newValue = packed.getData(i) - depth;
			newValue += (int) Math.rint(Math.random() * depth * 2);

			if (newValue >= 0 && newValue < max) {
				packed.setData(i, newValue);
				continue;
			}
			if (newValue < 0) {
				packed.setData(i, 0);
				continue;
			}
			if (newValue >= max) {
				packed.setData(i, max - 1);
			}
		}
	}
}
