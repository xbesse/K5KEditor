package k5keditor.view.contrib.generator;

public class Square implements SignalFunction {

	@Override
	public double f(double f, double t, double m) {
		if (f == 0) {
			return 0;
		}
		final double q = m - t * f % 1.0;
		return q > 0 ? 1 : -1;
	}

}
