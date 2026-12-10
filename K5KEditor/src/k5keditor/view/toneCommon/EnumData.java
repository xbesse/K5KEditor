package k5keditor.view.toneCommon;

public enum EnumData {
	POLY(0, "POLY"), SOLO1(1, "SOLO 1"), SOLO2(2, "SOLO 2"), AM_OFF(0, "OFF"), AM_12(1, "1->2"), AM_23(2, "2->3"), AM_34(3, "3->4"), AM_45(4, "4->5"), AM_56(
			5, "5->6"), SOURCE_CTL01(0, "Bender"), SOURCE_CTL02(1, "Ch pressure"), SOURCE_CTL03(2, "Wheel"), SOURCE_CTL04(3, "Expression"), SOURCE_CTL05(
			4, "MIDI volume"), SOURCE_CTL06(5, "Panpot"), SOURCE_CTL07(6, "General controller 1"), SOURCE_CTL08(7, "General controller 2"), SOURCE_CTL09(
			8, "General controller 3"), SOURCE_CTL10(9, "General controller 4"), SOURCE_CTL11(10, "General controller 5"), SOURCE_CTL12(11,
			"General controller 6"), SOURCE_CTL13(12, "General controller 7"), SOURCE_CTL14(13, "General controller 8"), DEST01(0, "Effect1 dry/wet"), DEST02(
			1, "Effect1 para"), DEST03(2, "Effect2 dry/wet"), DEST04(3, "Effect2 para"), DEST05(4, "Effect3 dry/wet"), DEST06(5, "Effect3 para"), DEST07(
			6, "Effect4 dry/wet"), DEST08(7, "Effect4 para"), DEST09(8, "Reverb dry/wet1"), DEST10(9, "Reverb dry/wet1");

	public final static EnumData[] POLYPHONY = new EnumData[3];
	static {
		POLYPHONY[0] = POLY;
		POLYPHONY[1] = SOLO1;
		POLYPHONY[2] = SOLO2;
	}

	public final static EnumData[] AM = new EnumData[6];
	static {
		AM[0] = AM_OFF;
		AM[1] = AM_12;
		AM[2] = AM_23;
		AM[3] = AM_34;
		AM[4] = AM_45;
		AM[5] = AM_56;
	}

	public final static EnumData[] SOURCE_CTRL = new EnumData[14];
	static {
		SOURCE_CTRL[0] = SOURCE_CTL01;
		SOURCE_CTRL[1] = SOURCE_CTL02;
		SOURCE_CTRL[2] = SOURCE_CTL03;
		SOURCE_CTRL[3] = SOURCE_CTL04;
		SOURCE_CTRL[4] = SOURCE_CTL05;
		SOURCE_CTRL[5] = SOURCE_CTL06;
		SOURCE_CTRL[6] = SOURCE_CTL07;
		SOURCE_CTRL[7] = SOURCE_CTL08;
		SOURCE_CTRL[8] = SOURCE_CTL09;
		SOURCE_CTRL[9] = SOURCE_CTL10;
		SOURCE_CTRL[10] = SOURCE_CTL11;
		SOURCE_CTRL[11] = SOURCE_CTL12;
		SOURCE_CTRL[12] = SOURCE_CTL13;
		SOURCE_CTRL[13] = SOURCE_CTL14;
	}

	public final static EnumData[] DESTINATIONS = new EnumData[10];
	static {
		DESTINATIONS[0] = DEST01;
		DESTINATIONS[1] = DEST02;
		DESTINATIONS[2] = DEST03;
		DESTINATIONS[3] = DEST04;
		DESTINATIONS[4] = DEST05;
		DESTINATIONS[5] = DEST06;
		DESTINATIONS[6] = DEST07;
		DESTINATIONS[7] = DEST08;
		DESTINATIONS[8] = DEST09;
		DESTINATIONS[9] = DEST10;
	}

	private int data;
	private String name;

	private EnumData(final int data, final String name) {
		this.data = data;
		this.name = name;
	}

	public int getData() {
		return data;
	}

	@Override
	public String toString() {
		return name;
	}
}
