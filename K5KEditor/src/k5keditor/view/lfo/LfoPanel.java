package k5keditor.view.lfo;

import java.text.ParseException;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.utils.Constant;
import k5keditor.view.K5KObjectRetreiver;
import k5keditor.view.K5kPanel;
import k5keditor.view.model.StringDataModel;
import k5keditor.view.model.ValueModel;

public class LfoPanel extends K5kPanel {

	private static final long serialVersionUID = 1L;

	// Objects
	private StringDataModel waveformModel;
	private ValueModel speedModel;
	private ValueModel delayModel;
	private ValueModel fadeInTimeModel;
	private ValueModel fadeInToSpeedModel;

	// indexes
	private static int waveformIndex = 0;
	private static int speedIndex = 1;
	private static int delayIndex = 2;
	private static int fadeInTimeIndex = 3;
	private static int fadeInToSpeedIndex = 4;

	// init Data
	private static String[] waveforms = { "Tri", "Sqr", "Saw", "Sin", "Rndm" };

	public LfoPanel() {
		super(Constant.getI18n("lfoPanelTitle"));
	}

	@Override
	protected void initGUI() throws ParseException {

		// Waveform
		addLabel("lfoWaveform", DEFAULT_COMP_WIDTH);
		waveformModel = new StringDataModel(waveforms);
		addFinalComponent(getComponent(waveformModel, waveformIndex, K5KType.LFO));

		// Speed
		addLabel("lfoSpeed", DEFAULT_COMP_WIDTH);
		speedModel = new ValueModel(DEPTH_0_LOW, DEPTH_127_HIGH);
		addFinalComponent(getComponent(speedModel, speedIndex, K5KType.LFO, DEPTH_0_DELTA));

		// Delay
		addLabel("lfoDelay", DEFAULT_COMP_WIDTH);
		delayModel = new ValueModel(DEPTH_0_LOW, DEPTH_127_HIGH);
		addFinalComponent(getComponent(delayModel, delayIndex, K5KType.LFO, DEPTH_0_DELTA));

		// Fade In Time
		addLabel("lfoFadeInTime", DEFAULT_COMP_WIDTH);
		fadeInTimeModel = new ValueModel(DEPTH_0_LOW, DEPTH_127_HIGH);
		addFinalComponent(getComponent(fadeInTimeModel, fadeInTimeIndex, K5KType.LFO, DEPTH_0_DELTA));

		// Fade In to Speed
		addLabel("lfoFadeInToSpeed", DEFAULT_COMP_WIDTH);
		fadeInToSpeedModel = new ValueModel(DEPTH_0_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(fadeInToSpeedModel, fadeInToSpeedIndex, K5KType.LFO, DEPTH_0_DELTA));

	}

	@Override
	public void refreshData() {
		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(K5KType.LFO);

		// WaveForm
		waveformModel.setSelectedItem(waveformModel.getElementAt(k5kObject.getData(waveformIndex)));

		// Speed
		speedModel.setSelectedItem(k5kObject.getData(speedIndex) - DEPTH_0_DELTA);

		// Delay
		delayModel.setSelectedItem(k5kObject.getData(delayIndex) - DEPTH_0_DELTA);

		// fade In Time
		fadeInTimeModel.setSelectedItem(k5kObject.getData(fadeInTimeIndex) - DEPTH_0_DELTA);

		// fade In To Speed
		fadeInToSpeedModel.setSelectedItem(k5kObject.getData(fadeInToSpeedIndex) - DEPTH_0_DELTA);

		updateUI();
	}

	@Override
	public void refreshView() {

	}
}
