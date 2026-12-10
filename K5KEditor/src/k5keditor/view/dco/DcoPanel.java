package k5keditor.view.dco;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;

import javax.swing.JComboBox;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.utils.Constant;
import k5keditor.view.K5KObjectRetreiver;
import k5keditor.view.K5kPanel;
import k5keditor.view.model.StringDataModel;
import k5keditor.view.model.ValueModel;
import xc.widget.Histogram;
import xc.widget.model.GradientPalette;
import xc.widget.model.IntegerModel;

public class DcoPanel extends K5kPanel {

	private static final long serialVersionUID = 1L;
	private ValueModel coarseModel;
	private ValueModel fineModel;
	private StringDataModel fixKeyModel;
	private StringDataModel ksPitchModel;
	private IntegerModel pitchEnvViewModel;
	private ValueModel pitchStartLevelModel;
	private ValueModel pitchAttacktimeModel;
	private ValueModel pitchAttackLevelModel;
	private ValueModel pitchDecaytimeModel;
	private ValueModel pitchTimeVeloSenseModel;
	private ValueModel pitchLevelVeloSenseModel;

	private static int pitchLevelVeloSenseIndex = 11;
	private static int pitchStartLevelIndex = 6;
	private static int pitchAttacktimeIndex = 7;
	private static int pitchAttackLevelIndex = 8;
	private static int pitchDecayTimeIndex = 9;
	private static int pitchTimeVeloSenseIndex = 10;
	private static int pitchEnvSize = 256;
	private static int pitchEnvMaxValue = 127;
	private static int lineWidth = 1;
	private static int pitchEnvViewHeight = 128;

	private static int coarseIndex = 2;
	private static int fineIndex = 3;
	private static int fixKeyIndex = 4;
	private static int ksPitchIndex = 5;
	private static int fixKeyDelta = 21;

	private static final String[] FIX_KEY = { "OFF", "A-1", "A#-1", "B-1", "C-0", "C#-0", "D-0", "D#-0", "E-0", "F-0", "F#-0", "G-0", "G#-0", "A-0",
			"A#-0", "B-0", "C1", "C#1", "D1", "D#1", "E1", "F1", "F#1", "G1", "G#1", "A1", "A#1", "B1", "C2", "C#2", "D2", "D#2", "E2", "F2", "F#2",
			"G2", "G#2", "A2", "A#2", "B2", "C3", "C#3", "D3", "D#3", "E3", "F3", "F#3", "G3", "G#3", "A3", "A#3", "B3", "C4", "C#4", "D4", "D#4",
			"E4", "F4", "F#4", "G4", "G#4", "A4", "A#4", "B4", "C5", "C#5", "D5", "D#5", "E5", "F5", "F#5", "G5", "G#5", "A5", "A#5", "B5", "C6",
			"C#6", "D6", "D#6", "E6", "F6", "F#6", "G6", "G#6", "A6", "A#6", "B6", "C7" };

	private static String[] KS_PITCH = { "0 Cent", "25 Cent", "33 Cent", "50 Cent" };

	public DcoPanel() {
		super(Constant.getI18n("dcoPanelTitle"));
	}

	@Override
	protected void initGUI() throws ParseException {
		// Coarse
		addLabel("dcoCoarse", DEFAULT_COMP_WIDTH);
		coarseModel = new ValueModel(DEPTH_24_LOW, DEPTH_24_HIGH);
		addFinalComponent(getComponent(coarseModel, coarseIndex, K5KType.DCO, DEPTH_64_DELTA));

		// Fine
		addLabel("dcoFine", DEFAULT_COMP_WIDTH);
		fineModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(fineModel, fineIndex, K5KType.DCO, DEPTH_64_DELTA));

		// Fixed Key
		addLabel("dcoFixKey", DEFAULT_COMP_WIDTH);
		fixKeyModel = new StringDataModel(FIX_KEY);
		final JComboBox fixKeyEdit = new JComboBox(fixKeyModel);
		fixKeyEdit.addActionListener(new FixedKeyListener());
		addFinalComponent(fixKeyEdit);

		// KS Pitch
		addLabel("dcoksPitch", DEFAULT_COMP_WIDTH);
		ksPitchModel = new StringDataModel(KS_PITCH);
		addFinalComponent(getComponent(ksPitchModel, ksPitchIndex, K5KType.DCO));

		// Picth Env
		addTitle("dcoPitchEnvTitle");

		addLabel("dcoPitchStartlevel", DEFAULT_COMP_WIDTH);
		pitchStartLevelModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponentAndUpdateView(pitchStartLevelModel, pitchStartLevelIndex, K5KType.DCO, DEPTH_64_DELTA));

		addLabel("dcoPitchAttacktime", DEFAULT_COMP_WIDTH);
		pitchAttacktimeModel = new ValueModel(0, 127);
		addFinalComponent(getComponentAndUpdateView(pitchAttacktimeModel, pitchAttacktimeIndex, K5KType.DCO, 0));

		addLabel("dcoPitchAttacklevel", DEFAULT_COMP_WIDTH);
		pitchAttackLevelModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponentAndUpdateView(pitchAttackLevelModel, pitchAttackLevelIndex, K5KType.DCO, DEPTH_64_DELTA));

		addLabel("dcoPitchDecaytime", DEFAULT_COMP_WIDTH);
		pitchDecaytimeModel = new ValueModel(0, 127);
		addFinalComponent(getComponentAndUpdateView(pitchDecaytimeModel, pitchDecayTimeIndex, K5KType.DCO, 0));

		addLabel("dcoPitchTimeVeloSense", DEFAULT_COMP_WIDTH);
		pitchTimeVeloSenseModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(pitchTimeVeloSenseModel, pitchTimeVeloSenseIndex, K5KType.DCO, DEPTH_64_DELTA));

		addLabel("dcoPitchLevelVeloSense", DEFAULT_COMP_WIDTH);
		pitchLevelVeloSenseModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(pitchLevelVeloSenseModel, pitchLevelVeloSenseIndex, K5KType.DCO, DEPTH_64_DELTA));

		// Enveloppe view
		addTitle("dcoPitchEnvViewTitle");
		pitchEnvViewModel = new IntegerModel(pitchEnvSize, pitchEnvMaxValue);
		final GradientPalette pal = GradientPalette.DEFAULT_GRADIENT;
		final Histogram pitchEnvViewHisto = new Histogram(pitchEnvViewModel, pal, lineWidth, pitchEnvViewHeight);
		addFinalComponent(pitchEnvViewHisto);
	}

	@Override
	public void refreshData() {
		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(K5KType.DCO);

		coarseModel.setSelectedItem(k5kObject.getData(coarseIndex) - DEPTH_64_DELTA);
		fineModel.setSelectedItem(k5kObject.getData(fineIndex) - DEPTH_64_DELTA);

		final int fixkey = k5kObject.getData(fixKeyIndex);
		if (fixkey == 0) {
			fixKeyModel.setSelectedItem(fixKeyModel.getElementAt(fixkey));
		} else {
			fixKeyModel.setSelectedItem(fixKeyModel.getElementAt(fixkey - fixKeyDelta));
		}

		ksPitchModel.setSelectedItem(ksPitchModel.getElementAt(k5kObject.getData(ksPitchIndex)));

		pitchStartLevelModel.setSelectedItem(k5kObject.getData(pitchStartLevelIndex) - DEPTH_64_DELTA);
		pitchAttacktimeModel.setSelectedItem(k5kObject.getData(pitchAttacktimeIndex));
		pitchAttackLevelModel.setSelectedItem(k5kObject.getData(pitchAttackLevelIndex) - DEPTH_64_DELTA);
		pitchDecaytimeModel.setSelectedItem(k5kObject.getData(pitchDecayTimeIndex));

		pitchTimeVeloSenseModel.setSelectedItem(k5kObject.getData(pitchTimeVeloSenseIndex) - DEPTH_64_DELTA);
		pitchLevelVeloSenseModel.setSelectedItem(k5kObject.getData(pitchLevelVeloSenseIndex) - DEPTH_64_DELTA);

		refreshView();
	}

	@Override
	public void refreshView() {
		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(K5KType.DCO);

		final int startLevel = k5kObject.getData(pitchStartLevelIndex);
		final int attacktime = k5kObject.getData(pitchAttacktimeIndex);
		final int attackLevel = k5kObject.getData(pitchAttackLevelIndex);
		final int decayTime = k5kObject.getData(pitchDecayTimeIndex);
		final int startTime = 0;
		final int endLevel = 64;

		pitchEnvViewModel.setSegment(startTime, startLevel, attacktime, attackLevel);
		pitchEnvViewModel.setSegment(attacktime, attackLevel, attacktime + decayTime, endLevel);
		pitchEnvViewModel.setSegment(attacktime + decayTime, endLevel, pitchEnvSize, endLevel);

		updateUI();
	}

	public class FixedKeyListener implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent arg0) {
			final int value = ((JComboBox) arg0.getSource()).getSelectedIndex();
			final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(K5KType.DCO);

			if (value == 0) {
				k5kObject.setData(fixKeyIndex, value);
			} else {
				k5kObject.setData(fixKeyIndex, value + fixKeyDelta);
			}
		}

	}
}
