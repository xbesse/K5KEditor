package k5keditor.view.contrib.generator;

public class Triangle implements SignalFunction {

	@Override
	public double f(double f, double t, double m) {
		double q = 4.0 * (t * f % 1.0);
		q = q > 1.0 ? 2 - q : q;
		return q < -1 ? -2 - q : q;
	}
}
