/*
 * K5KMath.java - V0.9
 * xavier BESSE ( xbesse@wanadoo.fr )
 *
 * This program is free software; you can redistribute it and/or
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

import xc.math.Complex;

public final class K5KMath {
	private static Complex arg = new Complex(1., 0.);
	private static Complex value = new Complex(1., 0.);
	private static Complex[] zComplex1 = null;
	private static Complex[] zComplex2 = null;
	private static Integer inzee;
	private static int hcNumber = 0;

	private K5KMath() {
	};

	public static double[] hcExtractor(final int[] waveData, final int hcNum) {
		hcNumber = hcNum + 1;
		final double[] harmonic = new double[hcNum];
		inzee = Integer.valueOf(1);
		final int count = waveData.length;
		zComplex1 = new Complex[count];
		zComplex2 = new Complex[count];

		for (int j = 0; j < count; j++) {
			zComplex1[j] = new Complex(waveData[j], 0.);
			zComplex2[j] = new Complex(0., 0.);
		}

		fft(count);

		if (inzee.intValue() == 1) {
			for (int i = 1; i < hcNumber; i++) {
				harmonic[i - 1] = Complex.abs(zComplex1[i]);
			}
		} else {
			for (int i = 1; i < hcNumber; i++) {
				harmonic[i - 1] = Complex.abs(zComplex2[i]);
			}
		}

		return harmonic;
	}

	private static void fft(final int theCount) {
		final int[] prime = { 2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71 };
		int next = 1, after = 1;
		int now;
		boolean flag = true;
		int count = theCount;

		while (flag) {
			while (count / Math.pow(prime[next - 1], 2) < count) {
				++next;
				if (next > prime.length) {
					flag = false;
					break;
				}
			}

			if (flag) {
				now = prime[next - 1];
				count /= prime[next - 1];
			} else {
				now = count;
				count = 1;
			}

			if (inzee.intValue() == 1) {
				fftStep(zComplex1, after, now, count, zComplex2);
			} else {
				fftStep(zComplex2, after, now, count, zComplex1);
			}

			inzee = Integer.valueOf(3 - inzee.intValue());
			after *= now;
		}
	}

	private static void fftStep(final Complex[] zin, final int after, final int now, final int before, Complex[] zout) {
		final double twopi = Math.PI * 2;
		final double angle = twopi / (now * after);
		final Complex omega = new Complex(Math.cos(angle), -Math.sin(angle));

		final int zin_offset = after * (before + 1) + 1;
		final int zout_offset = after * (now + 1) + 1;
		int i__2, i__3, i__4;

		for (int j = 1; j <= now; ++j) {
			i__2 = after;
			for (int k = 1; k <= i__2; ++k) {
				i__3 = before;
				for (int l = 1; l <= i__3; ++l) {
					i__4 = k + (l + now * before) * after;
					value = new Complex(zin[i__4 - zin_offset].real(), zin[i__4 - zin_offset].imag());
					for (int m = now - 1; m >= 1; --m) {
						i__4 = k + (l + m * before) * after;
						value.mul(arg);
						value.plus(zin[i__4 - zin_offset]);
					}
					i__4 = k + (j + l * now) * after;
					zout[i__4 - zout_offset] = value;
				}
				arg.mul(omega);
			}
		}
	}

	private static int getAbsoluteScale(final int expectedMax, final double currentMax, final double value) {
		final double ratio = Math.log(Math.abs(value / currentMax)) / Math.log(2.);
		final int scaledValue = (int) Math.ceil(expectedMax - 1 + expectedMax / 16 * ratio);
		return scaledValue > 0 ? scaledValue : 0;
	}

	public static int[] getAbsoluteScale(final int expectedMax, final double[] array) {
		final int[] result = new int[array.length];
		final double currentMax = getMax(array);

		for (int i = 0; i < array.length; i++) {
			result[i] = getAbsoluteScale(expectedMax, currentMax, array[i]);
		}

		return result;
	}

	private static double getMax(final double[] array) {
		double max = 0.;

		for (final double value : array) {
			if (value > max) {
				max = value;
			}
		}

		return max;
	}
}
