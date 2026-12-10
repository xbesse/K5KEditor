/* This program is free software; you can redistribute it and/or
 * modify it under the terms of the GNU General Public License
 * as published by the Free Software Foundation; either version 2
 * of the License, or any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program; if not, write to the Free Software
 * Foundation, Inc., 59 Temple Place - Suite 330, Boston, MA  02111-1307, USA.
 */
package k5keditor.model.decorator;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KObjectDecorator;

public final class Common extends K5KObjectDecorator {
	public final static int MAX_SOURCE = 6;
	public final static int MAX_AM = 3;
	public final static int NAME_LENGTH = 8;
	public final static int NAME_INDEX = 0;
	public final static int VOLUME_INDEX = 8;
	public final static int POLY_INDEX = 9;
	public final static int SOURCE_INDEX = 11;
	public final static int SOURCE_MUTE_INDEX = 12;
	public final static int AM_INDEX = 13;
	public final static int SOURCE_CTL_1_INDEX = 14;
	public final static int SOURCE_CTL_2_INDEX = 17;

	public Common(final AbstractK5KObject packed) {
		super(packed);
	}

	public void setName(final String name) {
		for (int i = 0; i < name.length(); i++) {
			final int dataIndex = i + NAME_INDEX;
			packed.setData(dataIndex, (int) name.charAt(i));
		}

		for (int i = name.length(); i < NAME_LENGTH; i++) {
			final int dataIndex = i + NAME_INDEX;
			packed.setData(dataIndex, (int) ' ');
		}
	}

	public String getName() {
		final byte[] name = new byte[NAME_LENGTH];

		for (int i = 0; i < NAME_LENGTH; i++) {
			final int dataIndex = i + NAME_INDEX;
			name[i] = packed.getData(dataIndex).byteValue();
		}

		return new String(name);
	}

	public void setOnOff(final int source, final boolean on) {
		final boolean[] activeSource = getOnOff(SOURCE_MUTE_INDEX, MAX_SOURCE);

		activeSource[source] = on;
		final int value = getOnOff(activeSource);

		packed.setData(SOURCE_MUTE_INDEX, value);
	}

	private int getOnOff(final boolean[] bitData) {
		int value = 0;

		for (int i = 0; i < bitData.length; i++) {
			if (bitData[i]) {
				value += (int) Math.pow(2, i);
			}
		}
		return value;
	}

	private boolean[] getOnOff(final int dataIndex, final int dataLength) {
		final int data = packed.getData(dataIndex);
		String binaryValue = Integer.toBinaryString(data);

		if (binaryValue.length() < dataLength) {
			final int missingDigit = dataLength - binaryValue.length();
			String missings = "";

			for (int i = 0; i < missingDigit; i++) {
				missings += '0';
			}
			binaryValue = missings + binaryValue;
		}

		final int lastIndex = dataLength - 1;
		final boolean[] onOff = new boolean[dataLength];
		for (int i = lastIndex; i >= 0; i--) {
			if (binaryValue.charAt(i) == '1') {
				onOff[lastIndex - i] = true;
			}
		}

		return onOff;
	}

	public boolean isOn(final int source) {
		final boolean[] activeSource = getOnOff(SOURCE_MUTE_INDEX, MAX_SOURCE);
		return activeSource[source];
	}

	public boolean isAMOn(final int am) {
		final boolean[] activeAM = getOnOff(AM_INDEX, MAX_AM);
		return activeAM[am];
	}

	public void setAMOnOff(final int am, final boolean on) {
		final boolean[] activeAM = getOnOff(AM_INDEX, MAX_AM);

		activeAM[am] = on;
		final int value = getOnOff(activeAM);

		packed.setData(AM_INDEX, value);
	}
}
