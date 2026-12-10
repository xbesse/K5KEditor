/***************************************************************************
 *   Copyright (C) 2011 by Paul Lutus                                      *
 *   lutusp@arachnoid.com                                                  *
 *                                                                         *
 *   This program is free software; you can redistribute it and/or modify  *
 *   it under the terms of the GNU General Public License as published by  *
 *   the Free Software Foundation; either version 2 of the License, or     *
 *   (at your option) any later version.                                   *
 *                                                                         *
 *   This program is distributed in the hope that it will be useful,       *
 *   but WITHOUT ANY WARRANTY; without even the implied warranty of        *
 *   MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the         *
 *   GNU General Public License for more details.                          *
 *                                                                         *
 *   You should have received a copy of the GNU General Public License     *
 *   along with this program; if not, write to the                         *
 *   Free Software Foundation, Inc.,                                       *
 *   59 Temple Place - Suite 330, Boston, MA  02111-1307, USA.             *
 ***************************************************************************/

package k5keditor.view.contrib.generator;

import k5keditor.utils.K5KMath;
import k5keditor.view.DataCalculator;

/**
 * 
 * @author lutusp
 */
public class SignalGenerator implements DataCalculator {

	private int dataRate = 100000;
	private final double signalFrequency = 100.;
	private final int[] sbuffer = new int[(int) (dataRate / signalFrequency)];

	private SignalFunction carrierFunction, modulatorFunction;

	private final double scaleMult = Math.pow(2, 15);
	private double carrierPwm = 0.5;
	private double modulatorPwm = 0.5;
	private double modulatorRatio = 0.5;
	private double modulatorAmplitude = 20. * 0.01;
	private double carrierAmplitude = 100. * 0.01;
	private boolean fm = true;
	private boolean modulator = false;
	private int maxValue = 128;
	private int harmonicNumber = 64;
	private double noiseAmplitude = 0.0001;

	public SignalGenerator() {

	}

	public void setDataRate(int dataRate) {
		this.dataRate = dataRate;
	}

	public void setCarrier(SignalFunction funct) {
		carrierFunction = funct;
	}

	public void setModulator(SignalFunction funct) {
		modulatorFunction = funct;
	}

	public void setModulatorRatio(double ratio) {
		modulatorRatio = ratio;
	}

	public void setModulatorAmplitude(double amp) {
		modulatorAmplitude = amp * 0.01;
	}

	public void setCarrierAmplitude(double amp) {
		carrierAmplitude = amp * 0.01;
	}

	public void setFM(boolean fm) {
		this.fm = fm;
	}

	public void setModulator(boolean modulator) {
		this.modulator = modulator;
	}

	public void setCarrierPWM(double pwm) {
		carrierPwm = pwm * 0.01;
	}

	public void setModulatorPWM(double pwm) {
		modulatorPwm = pwm * 0.01;
	}

	public void setMaxValue(int max) {
		maxValue = max;
	}

	public void setHarmonicNumber(int harms) {
		harmonicNumber = harms;
	}

	public void setNoiseAmplitude(double amp) {
		noiseAmplitude = amp * 0.0001;
	}

	@Override
	public int[] getHarmonics() {

		final double sampleInterval = 1.0 / dataRate;
		double timeSecond = 0;
		double osig, sig, mod, noise, fmIntegral = 0;
		short ssig;

		for (int n = 0; n < sbuffer.length; n++) {

			if (modulator) {
				// MODULATOR
				mod = modulatorFunction.f(signalFrequency * modulatorRatio, timeSecond, modulatorPwm) * modulatorAmplitude;

				if (fm) {
					// FM
					fmIntegral += mod;
					sig = carrierFunction.f(signalFrequency, timeSecond + fmIntegral * sampleInterval, carrierPwm);
				} else {
					// AM
					sig = 0.5 * carrierFunction.f(signalFrequency, timeSecond, carrierPwm) * (1.0 + mod);
				}
			} else {
				// PURE SIGNAL
				sig = carrierFunction.f(signalFrequency, timeSecond, carrierPwm);
			}

			osig = 0;
			noise = (Math.random() - 0.5) * 2;
			osig += noise * noiseAmplitude;
			osig += sig * carrierAmplitude;

			ssig = (short) (osig * scaleMult);
			sbuffer[n] = ssig;

			timeSecond += sampleInterval;
		}

		final double[] basicData = K5KMath.hcExtractor(sbuffer, harmonicNumber);
		final int[] data = K5KMath.getAbsoluteScale(maxValue, basicData);

		return data;
	}
};
