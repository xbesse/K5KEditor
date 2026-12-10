package k5keditor.view.contrib.generator;

public class SawTooth implements SignalFunction {

	@Override
	public double f(double f, double t, double m) {
		return 2.0 * ((t * f + m) % 1.0) - 1.0;
	}

}
