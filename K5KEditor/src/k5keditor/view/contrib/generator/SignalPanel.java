package k5keditor.view.contrib.generator;

import java.text.ParseException;
import java.util.HashMap;

import javax.swing.JButton;

import k5keditor.model.K5KType;
import k5keditor.utils.Constant;
import k5keditor.view.K5kPanel;
import k5keditor.view.listener.ContribButtonListener;
import k5keditor.view.model.StringDataModel;
import k5keditor.view.model.ValueModel;
import xc.widget.Histogram;
import xc.widget.model.GradientPalette;
import xc.widget.model.IntegerModel;

public class SignalPanel extends K5kPanel {

	private static final long serialVersionUID = 1L;

	// Objects
	private ValueModel carrierAmplitude;
	private IntegerModel editViewModel;
	private Histogram editViewHisto;
	private SignalGenerator calc;

	private StringDataModel carrierWaveforms;

	private StringDataModel modulationOn;

	private StringDataModel modulationAMFM;

	private StringDataModel modulatorWaveforms;

	private ValueModel modulatorAmplitude;

	private ValueModel modulatorRatio;

	private ValueModel carrierPWM;

	private ValueModel modulatorPWM;

	private ValueModel signalNoise;

	// indexes

	// init Data
	private static int max128 = 128;
	private static int histoSize = 128;
	private static int editLineWidth = 3;
	private static int editViewMaxValue = 180;
	private static HashMap<String, Integer> waves = new HashMap<String, Integer>();
	private static SignalFunction[] functions = { new Sine(), new Triangle(), new Square(), new SawTooth(), new Cosine(), new Tangent(), new ArcSine() };
	private static String[] waveforms = { "Sine", "Triangle", "Square", "SawTooth", "Cosine", "Tangent", "Arc Sine" };
	private static String[] OnOff = { "Off", "On" };
	private static String[] modulationType = { "AM", "FM" };

	public SignalPanel() {
		super(Constant.getI18n("signalPanelTitle"));
	}

	@Override
	protected void initGUI() throws ParseException {
		waves.put("Sine", 0);
		waves.put("Triangle", 1);
		waves.put("Square", 2);
		waves.put("SawTooth", 3);
		waves.put("Cosine", 4);
		waves.put("Tangent", 5);
		waves.put("Arc Sine", 6);

		calc = new SignalGenerator();

		editViewModel = new IntegerModel(histoSize, max128);
		final GradientPalette pal = GradientPalette.DEFAULT_GRADIENT;
		editViewHisto = new Histogram(editViewModel, pal, editLineWidth, editViewMaxValue);
		addHistoComponent(editViewHisto, DEFAULT_COMP_WIDTH, 14);

		addLabel("signalCarrierWaveform", DEFAULT_COMP_WIDTH);
		carrierWaveforms = new StringDataModel(waveforms);
		addFinalComponent(getContribComponent(carrierWaveforms));
		carrierWaveforms.setSelectedItem(waveforms[0]);

		addLabel("signalCarrierPWM", DEFAULT_COMP_WIDTH);
		carrierPWM = new ValueModel(1, 99);
		addFinalComponent(getContribComponent(carrierPWM));
		carrierPWM.setSelectedItem(50);

		addLabel("signalCarrierAmplitude", DEFAULT_COMP_WIDTH);
		carrierAmplitude = new ValueModel(0, 99);
		addFinalComponent(getContribComponent(carrierAmplitude));
		carrierAmplitude.setSelectedItem(99);

		addLabel("signalModulationOn", DEFAULT_COMP_WIDTH);
		modulationOn = new StringDataModel(OnOff);
		addFinalComponent(getContribComponent(modulationOn));
		modulationOn.setSelectedItem(OnOff[0]);

		addLabel("signalModulationType", DEFAULT_COMP_WIDTH);
		modulationAMFM = new StringDataModel(modulationType);
		addFinalComponent(getContribComponent(modulationAMFM));
		modulationAMFM.setSelectedItem(modulationType[1]);

		addLabel("signalModulatorWaveform", DEFAULT_COMP_WIDTH);
		modulatorWaveforms = new StringDataModel(waveforms);
		addFinalComponent(getContribComponent(modulatorWaveforms));
		modulatorWaveforms.setSelectedItem(waveforms[0]);

		addLabel("signalModulatorPWM", DEFAULT_COMP_WIDTH);
		modulatorPWM = new ValueModel(1, 99);
		addFinalComponent(getContribComponent(modulatorPWM));
		modulatorPWM.setSelectedItem(50);

		addLabel("signalModulatorAmplitude", DEFAULT_COMP_WIDTH);
		modulatorAmplitude = new ValueModel(0, 99);
		addFinalComponent(getContribComponent(modulatorAmplitude));
		modulatorAmplitude.setSelectedItem(20);

		addLabel("signalModulatorRatio", DEFAULT_COMP_WIDTH);
		modulatorRatio = new ValueModel(0, 1000);
		addFinalComponent(getContribComponent(modulatorRatio));
		modulatorRatio.setSelectedItem(50);
		
		addLabel("signalNoise", DEFAULT_COMP_WIDTH);
		signalNoise = new ValueModel(0, 100);
		addFinalComponent(getContribComponent(signalNoise));
		signalNoise.setSelectedItem(0);

		final JButton button = new JButton(Constant.getI18n("leiterButtonSoft"));
		button.addActionListener(new ContribButtonListener(K5KType.SOFT, calc));
		addInnerComponent(button);

		final JButton button2 = new JButton(Constant.getI18n("leiterButtonLoud"));
		button2.addActionListener(new ContribButtonListener(K5KType.LOUD, calc));
		addFinalComponent(button2);
	}

	@Override
	public void refreshData() {
		calc.setCarrier(functions[waves.get(carrierWaveforms.getSelectedItem())]);
		calc.setHarmonicNumber(histoSize);
		calc.setCarrierPWM((Integer) carrierPWM.getSelectedItem());
		calc.setCarrierAmplitude((Integer) carrierAmplitude.getSelectedItem());
		final int on = 1;
		if (((String) modulationOn.getSelectedItem()).equalsIgnoreCase(OnOff[on])) {
			calc.setModulator(true);
		} else {
			calc.setModulator(false);
		}
		final int fm = 1;
		if (((String) modulationAMFM.getSelectedItem()).equalsIgnoreCase(modulationType[fm])) {
			calc.setFM(true);
		} else {
			calc.setFM(false);
		}
		calc.setModulatorPWM((Integer) modulatorPWM.getSelectedItem());
		calc.setModulator(functions[waves.get(modulatorWaveforms.getSelectedItem())]);
		calc.setModulatorAmplitude((Integer) modulatorAmplitude.getSelectedItem());
		calc.setModulatorRatio((Integer) modulatorRatio.getSelectedItem() / 100.);
		calc.setNoiseAmplitude((Integer)signalNoise.getSelectedItem());

		final int[] harmonics = calc.getHarmonics();
		for (int i = 0; i < harmonics.length; i++) {
			editViewModel.setData(i, harmonics[i]);
		}

		editViewHisto.updateUI();
		refreshView();
	}

	@Override
	public void refreshView() {
		updateUI();
	}
}
