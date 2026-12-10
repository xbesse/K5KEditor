package k5keditor.view.contrib.leiter;

import k5keditor.view.DataCalculator;

public class OscCalculator implements DataCalculator {

	private double a, b, c, d, e, X, Y;
	private final int nbHarmonic = 64;
	private final double[] harmonics = new double[nbHarmonic];

	public final void setA(double a) {
		this.a = a;
	}

	public final void setB(double b) {
		this.b = b;
	}

	public final void setC(double c) {
		this.c = c;
	}

	public final void setD(double d) {
		this.d = d;
	}

	public final void setE(double e) {
		this.e = e;
	}

	public final void setX(double x) {
		X = x;
	}

	public final void setY(double y) {
		Y = y;
	}

	private double getOneHarmonic(double rank) {

		double value;

		value = 1 / (rank * Math.exp(a));
		if (X > 0.0) {
			value *= Math.sin(rank * Math.PI * X) * Math.exp(b);
			value *= Math.cos(rank * Math.PI * X) * Math.exp(c);
		}
		if (Y > 0.0) {
			value *= Math.sin(rank * Math.PI * Y) * Math.exp(d);
			value *= Math.cos(rank * Math.PI * Y) * Math.exp(e);
		}

		return value;
	}

	// private double getFM(double rank, double modulator, double modAmplitude,
	// double carrier) {
	// double value;
	// // sin(2*pi*d*(i/256)*(1+m*sin(2*pi*n*(i/256))))
	//
	// double xt = 2.0 * Math.PI * modulator * (rank / 128.0);
	// double yt = Math.sin(2.0 * Math.PI * carrier * (rank / 128.0));
	// value = Math.sin(xt + xt * modAmplitude * yt);
	//
	// return value;
	// }

	@Override
	public int[] getHarmonics() {

		int maxValueIndex = 0;

		for (int i = 0; i < harmonics.length; i++) {
			harmonics[i] = getOneHarmonic(i + 1);
			if (harmonics[i] > harmonics[maxValueIndex]) {
				maxValueIndex = i;
			}
		}

		final int[] values = new int[nbHarmonic];

		for (int i = 0; i < values.length; i++) {
			final double inter = Math.rint(8.0 * Math.log(Math.abs(harmonics[i] / harmonics[maxValueIndex])));
			values[i] = 128 + (int) inter;
		}

		return values;
	}
}
