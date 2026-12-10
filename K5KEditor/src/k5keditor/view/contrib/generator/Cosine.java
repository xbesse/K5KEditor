package k5keditor.view.contrib.generator;

public class Cosine implements SignalFunction {

	@Override
	public double f(double f, double t, double m) {
		return Math.tan(2.0 * Math.PI * f * t);
	}
}
