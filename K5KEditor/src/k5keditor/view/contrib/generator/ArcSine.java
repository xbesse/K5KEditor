package k5keditor.view.contrib.generator;

public class ArcSine implements SignalFunction {

	@Override
	public double f(double f, double t, double m) {
		return Math.asin(2.0 * Math.PI * f * t);
	}
}
