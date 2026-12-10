package k5keditor.view.contrib.generator;

public class Tangent implements SignalFunction {

	@Override
	public double f(double f, double t, double m) {
		return Math.cos(2.0 * Math.PI * f * t);
	}
}
