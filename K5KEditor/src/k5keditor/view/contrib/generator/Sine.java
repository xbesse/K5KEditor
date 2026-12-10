package k5keditor.view.contrib.generator;

public class Sine implements SignalFunction {

	@Override
	public double f(double f, double t, double m) {
		return Math.sin(2.0 * Math.PI * f * t);
	}
}
