package k5keditor.model.decorator;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KObjectDecorator;

public final class DCO extends K5KObjectDecorator {

	public final static int MSB_INDEX = 0;
	public final static int MSB_ADD_VALUE = 127;
	public final static int LSB_ADD_VALUE = 7;
	public final static int MSB_MULTIPLICATOR = 128;
	public final static int LSB_INDEX = 1;
	public final static int ADDITIVE = 512;

	public DCO(final AbstractK5KObject packed) {
		super(packed);
	}

	public int getWaveKit() {
		return packed.getData(MSB_INDEX) * MSB_MULTIPLICATOR + getData(LSB_INDEX);
	}

	public void setWaveKit(final int waveKit) {
		final byte lsb = (byte) (waveKit & 0x7F);
		final byte msb = (byte) ((waveKit & 0x380) >> 7);

		packed.setData(MSB_INDEX, (int) msb);
		packed.setData(LSB_INDEX, (int) lsb);
	}

	public void forceADD() {
		packed.setData(MSB_INDEX, MSB_ADD_VALUE);
		packed.setData(LSB_INDEX, LSB_ADD_VALUE);
	}
}
