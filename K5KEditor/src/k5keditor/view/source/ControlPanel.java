package k5keditor.view.source;

import java.text.ParseException;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.utils.Constant;
import k5keditor.view.K5KObjectRetreiver;
import k5keditor.view.K5kPanel;
import k5keditor.view.model.StringDataModel;
import k5keditor.view.model.ValueModel;

public class ControlPanel extends K5kPanel {

	private static final long serialVersionUID = 1L;
	private static final String[] ZONES = { "C-2", "C#-2", "D-2", "D#-2", "E-2", "F-2", "F#-2", "G-2", "G#-2", "A-2", "A#-2", "B-2", "C-1", "C#-1",
			"D-1", "D#-1", "E-1", "F-1", "F#-1", "G-1", "G#-1", "A-1", "A#-1", "B-1", "C-0", "C#-0", "D-0", "D#-0", "E-0", "F-0", "F#-0", "G-0",
			"G#-0", "A-0", "A#-0", "B-0", "C1", "C#1", "D1", "D#1", "E1", "F1", "F#1", "G1", "G#1", "A1", "A#1", "B1", "C2", "C#2", "D2", "D#2",
			"E2", "F2", "F#2", "G2", "G#2", "A2", "A#2", "B2", "C3", "C#3", "D3", "D#3", "E3", "F3", "F#3", "G3", "G#3", "A3", "A#3", "B3", "C4",
			"C#4", "D4", "D#4", "E4", "F4", "F#4", "G4", "G#4", "A4", "A#4", "B4", "C5", "C#5", "D5", "D#5", "E5", "F5", "F#5", "G5", "G#5", "A5",
			"A#5", "B5", "C6", "C#6", "D6", "D#6", "E6", "F6", "F#6", "G6", "G#6", "A6", "A#6", "B6", "C7", "C#7", "D7", "D#7", "E7", "F7", "F#7",
			"G7", "G#7", "A7", "A#7", "B7", "C8", "C#8", "D8", "D#8", "E8", "F8", "F#8", "G8" };
	static final String[] DESTINATIONS = { "Pitch", "Cutoff", "Level", "Vibrato", "Growl", "Tremolo", "LFO", "Attack time", "Decay1 time", "Release",
			"Velocity", "Resonance", "Panpot", "FF bias", "FF env/lfo depth", "FF env/lfo speed", "Harmonic lo", "Harmonic hi", "Harmonic even",
			"Harmonic odd" };
	private static final String[] CONTROL_SOURCES = { "Bender", "Ch pressure", "Wheel", "Expression", "MIDI volume", "Panpot",
			"General controller 1", "General controller 2", "General controller 3", "General controller 4", "General controller 5",
			"General controller 6", "General controller 7", "General controller 8" };
	private static final String[] PAN_TYPE = { "Normal", "KS", "-KS", "Random" };

	private static int zoneLoIndex = 0;
	private static int zoneHiIndex = 1;
	private static int volumeIndex = 4;
	private static int pitchIndex = 5;
	private static int cutOffIndex = 6;
	private static int pressIndex = 7;
	private static int wheelIndex = 11;
	private static int expIndex = 15;
	private static int assignableIndex = 19;
	private static int keyIndex = 25;
	private static int panTypeIndex = 26;
	private static int panNormalIndex = 27;

	StringDataModel zoneLo;
	StringDataModel zoneHi;
	StringDataModel pressDest1Model;
	StringDataModel pressDest2Model;
	StringDataModel wheelDest1Model;
	StringDataModel wheelDest2Model;
	StringDataModel expDest1Model;
	StringDataModel expDest2Model;
	StringDataModel source1Model;
	StringDataModel sourceDest1Model;
	StringDataModel source2Model;
	StringDataModel sourceDest2Model;
	StringDataModel panTypeModel;

	ValueModel volumeModel;
	ValueModel pitchModel;
	ValueModel cutOffModel;
	ValueModel pressDepth1Model;
	ValueModel pressDepth2Model;
	ValueModel wheelDepth1Model;
	ValueModel wheelDepth2Model;
	ValueModel expDepth1Model;
	ValueModel expDepth2Model;
	ValueModel sourceDepth1Model;
	ValueModel sourceDepth2Model;
	ValueModel keyModel;
	ValueModel panNormalModel;

	public ControlPanel() {
		super(Constant.getI18n("sourceControlPanelTitle"));
	}

	@Override
	protected void initGUI() throws ParseException {

		// ZoneLo
		addLabel("sourceZone", DEFAULT_COMP_WIDTH);
		zoneLo = new StringDataModel(ZONES);
		addInnerComponent(getComponent(zoneLo, zoneLoIndex, K5KType.SOURCE_CONTROL));

		// ZoneHi
		zoneHi = new StringDataModel(ZONES);
		addFinalComponent(getComponent(zoneHi, zoneHiIndex, K5KType.SOURCE_CONTROL));

		// Volume
		addLabel("sourceVolume", DEFAULT_COMP_WIDTH);
		volumeModel = new ValueModel(DEPTH_0_LOW, DEPTH_127_HIGH);
		addFinalComponent(getComponent(volumeModel, volumeIndex, K5KType.SOURCE_CONTROL, DEPTH_0_DELTA));

		// Bender
		addTitle("sourceBender");

		// Pitch
		addLabel("sourcePitch", DEFAULT_COMP_WIDTH);
		pitchModel = new ValueModel(DEPTH_0_LOW, DEPTH_24_HIGH);
		addFinalComponent(getComponent(pitchModel, pitchIndex, K5KType.SOURCE_CONTROL, DEPTH_0_DELTA));

		// Pitch
		addLabel("sourceCutOff", DEFAULT_COMP_WIDTH);
		cutOffModel = new ValueModel(DEPTH_0_LOW, DEPTH_31_HIGH);
		addFinalComponent(getComponent(cutOffModel, cutOffIndex, K5KType.SOURCE_CONTROL, DEPTH_0_DELTA));

		// KeyOnDelay
		addLabel("sourcekeyOnDelay", DEFAULT_COMP_WIDTH);
		keyModel = new ValueModel(DEPTH_0_LOW, DEPTH_127_HIGH);
		addFinalComponent(getComponent(keyModel, keyIndex, K5KType.SOURCE_CONTROL, DEPTH_0_DELTA));

		// Press
		addTitle("sourcePressure");
		// Destination 1
		addLabel("sourceDestination1", DEFAULT_COMP_WIDTH);
		pressDest1Model = new StringDataModel(DESTINATIONS);
		addInnerComponent(getComponent(pressDest1Model, pressIndex, K5KType.SOURCE_CONTROL));
		// Depth 1
		pressDepth1Model = new ValueModel(DEPTH_31_LOW, DEPTH_31_HIGH);
		addFinalComponent(getComponent(pressDepth1Model, pressIndex + 1, K5KType.SOURCE_CONTROL, DEPTH_64_DELTA));
		// Destination 2
		addLabel("sourceDestination2", DEFAULT_COMP_WIDTH);
		pressDest2Model = new StringDataModel(DESTINATIONS);
		addInnerComponent(getComponent(pressDest2Model, pressIndex + 2, K5KType.SOURCE_CONTROL));
		// Depth 2
		pressDepth2Model = new ValueModel(DEPTH_31_LOW, DEPTH_31_HIGH);
		addFinalComponent(getComponent(pressDepth2Model, pressIndex + 3, K5KType.SOURCE_CONTROL, DEPTH_64_DELTA));

		// Wheel
		addTitle("sourceWheel");
		// Destination 1
		addLabel("sourceDestination1", DEFAULT_COMP_WIDTH);
		wheelDest1Model = new StringDataModel(DESTINATIONS);
		addInnerComponent(getComponent(wheelDest1Model, wheelIndex, K5KType.SOURCE_CONTROL));
		// Depth 1
		wheelDepth1Model = new ValueModel(DEPTH_31_LOW, DEPTH_31_HIGH);
		addFinalComponent(getComponent(wheelDepth1Model, wheelIndex + 1, K5KType.SOURCE_CONTROL, DEPTH_64_DELTA));
		// Destination 2
		addLabel("sourceDestination2", DEFAULT_COMP_WIDTH);
		wheelDest2Model = new StringDataModel(DESTINATIONS);
		addInnerComponent(getComponent(wheelDest2Model, wheelIndex + 2, K5KType.SOURCE_CONTROL));
		// Depth 2
		wheelDepth2Model = new ValueModel(DEPTH_31_LOW, DEPTH_31_HIGH);
		addFinalComponent(getComponent(wheelDepth2Model, wheelIndex + 3, K5KType.SOURCE_CONTROL, DEPTH_64_DELTA));

		// Express
		addTitle("sourceExpress");
		// Destination 1
		addLabel("sourceDestination1", DEFAULT_COMP_WIDTH);
		expDest1Model = new StringDataModel(DESTINATIONS);
		addInnerComponent(getComponent(expDest1Model, expIndex, K5KType.SOURCE_CONTROL));
		// Depth 1
		expDepth1Model = new ValueModel(DEPTH_31_LOW, DEPTH_31_HIGH);
		addFinalComponent(getComponent(expDepth1Model, expIndex + 1, K5KType.SOURCE_CONTROL, DEPTH_64_DELTA));
		// Destination 2
		addLabel("sourceDestination2", DEFAULT_COMP_WIDTH);
		expDest2Model = new StringDataModel(DESTINATIONS);
		addInnerComponent(getComponent(expDest2Model, expIndex + 2, K5KType.SOURCE_CONTROL));
		// Depth 2
		expDepth2Model = new ValueModel(DEPTH_31_LOW, DEPTH_31_HIGH);
		addFinalComponent(getComponent(expDepth2Model, expIndex + 3, K5KType.SOURCE_CONTROL, DEPTH_64_DELTA));

		// Assignables
		addTitle("sourceAssignable");
		// Source 1
		addLabel("sourceSourceControl1", DEFAULT_COMP_WIDTH);
		source1Model = new StringDataModel(CONTROL_SOURCES);
		addFinalComponent(getComponent(source1Model, assignableIndex, K5KType.SOURCE_CONTROL));
		// Destination 1
		addLabel("sourceDestination1", DEFAULT_COMP_WIDTH);
		sourceDest1Model = new StringDataModel(DESTINATIONS);
		addInnerComponent(getComponent(sourceDest1Model, assignableIndex + 1, K5KType.SOURCE_CONTROL));
		// Depth 1
		sourceDepth1Model = new ValueModel(DEPTH_31_LOW, DEPTH_31_HIGH);
		addFinalComponent(getComponent(sourceDepth1Model, assignableIndex + 2, K5KType.SOURCE_CONTROL, DEPTH_64_DELTA));
		// Source 2
		addLabel("sourceSourceControl2", DEFAULT_COMP_WIDTH);
		source2Model = new StringDataModel(CONTROL_SOURCES);
		addFinalComponent(getComponent(source2Model, assignableIndex + 3, K5KType.SOURCE_CONTROL));
		// Destination 1
		addLabel("sourceDestination2", DEFAULT_COMP_WIDTH);
		sourceDest2Model = new StringDataModel(DESTINATIONS);
		addInnerComponent(getComponent(sourceDest2Model, assignableIndex + 4, K5KType.SOURCE_CONTROL));
		// Depth 1
		sourceDepth2Model = new ValueModel(DEPTH_31_LOW, DEPTH_31_HIGH);
		addFinalComponent(getComponent(sourceDepth2Model, assignableIndex + 5, K5KType.SOURCE_CONTROL, DEPTH_64_DELTA));

		// Panoramique
		addTitle("sourcePanoramique");

		addLabel("sourceType", DEFAULT_COMP_WIDTH);
		panTypeModel = new StringDataModel(PAN_TYPE);
		addFinalComponent(getComponent(panTypeModel, panTypeIndex, K5KType.SOURCE_CONTROL));

		addLabel("sourceNormal", DEFAULT_COMP_WIDTH);
		panNormalModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(panNormalModel, panNormalIndex, K5KType.SOURCE_CONTROL, DEPTH_64_DELTA));
	}

	@Override
	public void refreshData() {
		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(K5KType.SOURCE_CONTROL);

		// ZoneLo
		zoneLo.setSelectedItem(zoneLo.getElementAt(k5kObject.getData(zoneLoIndex)));

		// ZoneHi
		zoneHi.setSelectedItem(zoneHi.getElementAt(k5kObject.getData(zoneHiIndex)));

		// Volume
		volumeModel.setSelectedItem(k5kObject.getData(volumeIndex));

		// Bender
		pitchModel.setSelectedItem(k5kObject.getData(pitchIndex));
		cutOffModel.setSelectedItem(k5kObject.getData(cutOffIndex));

		// Key
		keyModel.setSelectedItem(k5kObject.getData(keyIndex));

		// Press
		refreshControl(k5kObject, pressIndex, pressDest1Model, pressDepth1Model, pressDest2Model, pressDepth2Model);

		// Wheel
		refreshControl(k5kObject, wheelIndex, wheelDest1Model, wheelDepth1Model, wheelDest2Model, wheelDepth2Model);

		// Express
		refreshControl(k5kObject, expIndex, expDest1Model, expDepth1Model, expDest2Model, expDepth2Model);

		// Assignable
		source1Model.setSelectedItem(source1Model.getElementAt(k5kObject.getData(assignableIndex)));
		sourceDest1Model.setSelectedItem(sourceDest1Model.getElementAt(k5kObject.getData(assignableIndex + 1)));
		sourceDepth1Model.setSelectedItem(k5kObject.getData(assignableIndex + 2) - DEPTH_64_DELTA);
		source2Model.setSelectedItem(source2Model.getElementAt(k5kObject.getData(assignableIndex + 3)));
		sourceDest2Model.setSelectedItem(sourceDest2Model.getElementAt(k5kObject.getData(assignableIndex + 4)));
		sourceDepth2Model.setSelectedItem(k5kObject.getData(assignableIndex + 5) - DEPTH_64_DELTA);

		// Pan
		panTypeModel.setSelectedItem(panTypeModel.getElementAt(k5kObject.getData(panTypeIndex)));
		panNormalModel.setSelectedItem(k5kObject.getData(panNormalIndex) - DEPTH_64_DELTA);

		updateUI();
	}

	private void refreshControl(final AbstractK5KObject k5kObject, final int dataIndex, final StringDataModel model1, final ValueModel model2,
			final StringDataModel model3, final ValueModel model4) {
		model1.setSelectedItem(model1.getElementAt(k5kObject.getData(dataIndex)));
		model2.setSelectedItem(k5kObject.getData(dataIndex + 1) - DEPTH_64_DELTA);
		model3.setSelectedItem(model3.getElementAt(k5kObject.getData(dataIndex + 2)));
		model4.setSelectedItem(k5kObject.getData(dataIndex + 3) - DEPTH_64_DELTA);
	}

	@Override
	public void refreshView() {
		// TODO Auto-generated method stub

	}
}
