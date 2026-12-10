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

package k5keditor.utils;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.model.decorator.Series;
import k5keditor.view.K5KObjectRetreiver;

public final class K5KUtil {
	private K5KUtil() {
	}

	public static String toHexString(final byte number) {
		String value;

		if (number >= 0 && number <= 15) {
			value = "0" + Integer.toHexString(number & 0xff);
		} else {
			value = Integer.toHexString(number & 0xff);
		}
		return value;
	}

	public static String toHexString(final byte[] number) {
		final StringBuffer hex = new StringBuffer(2 * number.length);

		for (final byte element : number) {
			hex.append(toHexString(element));
		}

		return hex.toString();
	}

	public static String[] toString(final int start, final int length) {
		final String[] string = new String[length];

		for (int i = 0; i < length; i++) {
			string[i] = Integer.toString(i + start);
		}

		return string;
	}
	
	public static void applyHarmonics( int[] data, AbstractK5KObject model ) {
		final AbstractK5KObject harmCommon = K5KObjectRetreiver.getModel(K5KType.HARMONIC_COMMON);
		
		int harmGroupIndex = 2;
		int harmHI = 1;
		int delta = 0;
		if (harmCommon.getData(harmGroupIndex) == harmHI) {
			delta = 64;
		}
		for (int i = 0; i < model.size(); i++) {
			model.setData(i, data[i + delta]);
		}
	}
}
