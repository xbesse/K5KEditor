package k5keditor.view.formantFilter;

import java.text.ParseException;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.utils.Constant;
import k5keditor.view.K5KObjectRetreiver;
import k5keditor.view.K5kPanel;
import k5keditor.view.model.StringDataModel;
import k5keditor.view.model.ValueModel;

public class FormantParameterPanel extends K5kPanel {

	private static final long serialVersionUID = 1L;

	// Objects
	private ValueModel biasModel;
	private StringDataModel controlModel;

	private ValueModel veloDepthModel;
	private ValueModel ksDepthModel;
	private StringDataModel waveformModel;
	private ValueModel speedModel;
	private ValueModel lfoDepthModel;

	// indexes
	private static int biasIndex = 0;
	private static int controlIndex = 1;

	private static int veloDepthIndex = 12;
	private static int ksDepthIndex = 13;
	private static int speedIndex = 14;
	private static int waveformIndex = 15;
	private static int lfoDepthIndex = 16;

	// init Data
	private static String[] controls = { "ENV", "LFO" };
	private static String[] waveforms = { "Tri", "Saw", "Rndm" };

	public FormantParameterPanel() {
		super(Constant.getI18n("formantparameterTitle"));
	}

	@Override
	protected void initGUI() throws ParseException {
		// Bias
		addLabel("formantBias", DEFAULT_COMP_WIDTH);
		biasModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(biasModel, biasIndex, K5KType.FORMANT_PARAMETER, DEPTH_64_DELTA));

		// Env/LFO
		addLabel("formantControl", DEFAULT_COMP_WIDTH);
		controlModel = new StringDataModel(controls);
		addFinalComponent(getComponent(controlModel, controlIndex, K5KType.FORMANT_PARAMETER));

		// Envelope
		addTitle("formantEnvelope");

		// Velo Sense Env Depth
		addLabel("formantVeloSenseEnvDepth", DEFAULT_COMP_WIDTH);
		veloDepthModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(veloDepthModel, veloDepthIndex, K5KType.FORMANT_PARAMETER, DEPTH_64_DELTA));

		// KS Env Depth
		addLabel("formantKSSenseEnvDepth", DEFAULT_COMP_WIDTH);
		ksDepthModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(ksDepthModel, ksDepthIndex, K5KType.FORMANT_PARAMETER, DEPTH_64_DELTA));

		// Envelope
		addTitle("formantLFO");

		// Speed
		addLabel("formantSpeed", DEFAULT_COMP_WIDTH);
		speedModel = new ValueModel(DEPTH_0_LOW, DEPTH_127_HIGH);
		addFinalComponent(getComponent(speedModel, speedIndex, K5KType.FORMANT_PARAMETER, DEPTH_0_DELTA));

		// Waveform
		addLabel("formantlfoWaveform", DEFAULT_COMP_WIDTH);
		waveformModel = new StringDataModel(waveforms);
		addFinalComponent(getComponent(waveformModel, waveformIndex, K5KType.FORMANT_PARAMETER));

		// Delay
		addLabel("formantLfoDepth", DEFAULT_COMP_WIDTH);
		lfoDepthModel = new ValueModel(DEPTH_0_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(lfoDepthModel, lfoDepthIndex, K5KType.FORMANT_PARAMETER, DEPTH_0_DELTA));
	}

	@Override
	public void refreshData() {
		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(K5KType.FORMANT_PARAMETER);

		// Bias
		biasModel.setSelectedItem(k5kObject.getData(biasIndex) - DEPTH_64_DELTA);

		// Env/LFO
		controlModel.setSelectedItem(controlModel.getElementAt(k5kObject.getData(controlIndex)));

		// Release Level
		veloDepthModel.setSelectedItem(k5kObject.getData(veloDepthIndex) - DEPTH_64_DELTA);

		// Release Level
		ksDepthModel.setSelectedItem(k5kObject.getData(ksDepthIndex) - DEPTH_64_DELTA);

		// WaveForm
		waveformModel.setSelectedItem(waveformModel.getElementAt(k5kObject.getData(waveformIndex)));

		// Speed
		speedModel.setSelectedItem(k5kObject.getData(speedIndex) - DEPTH_0_DELTA);

		// Delay
		lfoDepthModel.setSelectedItem(k5kObject.getData(lfoDepthIndex) - DEPTH_0_DELTA);

		updateUI();
	}

	@Override
	public void refreshView() {

	}
}
