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
package k5keditor.model;

/**
 * 2010/04/22
 * 
 * @author xavier Besse
 * @version 1.0 This class is part of the K5KObject model, it allows to access
 *          to an object specifying its type throw the model tree.
 */
public enum K5KType {
	COMBI(null, -1, 0), EQ(null, -1, 1), EFFECT_ALGORITHM(null, -1, 2), COMMON(null, -1, 3), TONE(null, -1, 4), ENVELOPE(null, -1, 5), LOOP(null, -1,
			6), HARMONIC(null, -1, 7), HARMONIC_COMMON(null, -1, 8), LOUD_SOFT(null, -1, 43), LOUD(LOUD_SOFT, -1, 9), SOFT(LOUD_SOFT, -1, 10), FORMANT_BAND(
			null, -1, 11), FORMANT_FILTER(null, -1, 12), FORMANT_PARAMETER(null, -1, 13), SOURCE_CONTROL(null, -1, 14), DCA(null, -1, 15), DCO(null,
			-1, 16), DCF(null, -1, 17), LFO(null, -1, 18), NULL(null, -1, 19), EFFECT(null, -1, 20), EFFECT_0(EFFECT, 0, 21), EFFECT_1(EFFECT, 1, 22), EFFECT_2(
			EFFECT, 2, 23), EFFECT_3(EFFECT, 3, 24), EFFECT_4(EFFECT, 4, 25), SOURCE(null, -1, 26), SOURCE_0(SOURCE, 0, 27), SOURCE_1(SOURCE, 1, 28), SOURCE_2(
			SOURCE, 2, 29), SOURCE_3(SOURCE, 3, 30), SOURCE_4(SOURCE, 4, 31), SOURCE_5(SOURCE, 5, 32), RATE(null, -1, 33), RATE_0(RATE, 0, 34), RATE_1(
			RATE, 1, 35), RATE_2(RATE, 2, 36), RATE_3(RATE, 3, 37), LEVEL(null, -1, 38), LEVEL_0(LEVEL, 0, 39), LEVEL_1(LEVEL, 1, 40), LEVEL_2(LEVEL,
			2, 41), LEVEL_3(LEVEL, 3, 42);

	public final static K5KType[] EFFECTS = new K5KType[5];
	static {
		EFFECTS[0] = EFFECT_0;
		EFFECTS[1] = EFFECT_1;
		EFFECTS[2] = EFFECT_2;
		EFFECTS[3] = EFFECT_3;
		EFFECTS[4] = EFFECT_4;
	}
	public final static K5KType[] SOURCES = new K5KType[6];
	static {
		SOURCES[0] = SOURCE_0;
		SOURCES[1] = SOURCE_1;
		SOURCES[2] = SOURCE_2;
		SOURCES[3] = SOURCE_3;
		SOURCES[4] = SOURCE_4;
		SOURCES[5] = SOURCE_5;
	}
	public final static K5KType[] RATES = new K5KType[4];
	static {
		RATES[0] = RATE_0;
		RATES[1] = RATE_1;
		RATES[2] = RATE_2;
		RATES[3] = RATE_3;
	}
	public final static K5KType[] LEVELS = new K5KType[4];
	static {
		LEVELS[0] = LEVEL_0;
		LEVELS[1] = LEVEL_1;
		LEVELS[2] = LEVEL_2;
		LEVELS[3] = LEVEL_3;
	}

	private final K5KType type;
	private final int index;
	private final int uniqID;

	private K5KType(final K5KType baseType, final int index, final int uniqID) {
		this.index = index;
		this.uniqID = uniqID;

		if (baseType == null) {
			type = this;
		} else {
			type = baseType;
		}
	}

	public K5KType getType() {
		return type;
	}

	public int getIndex() {
		return index;
	}

	public int getID() {
		return uniqID;
	}

	public static K5KType getType(final int uniqID) {
		K5KType returnType = NULL;

		for (final K5KType type : K5KType.values()) {
			if (type.uniqID == uniqID) {
				returnType = type;
				break;
			}
		}
		return returnType;
	}
}
