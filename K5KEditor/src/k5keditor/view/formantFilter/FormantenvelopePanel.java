package k5keditor.view.formantFilter;

import java.text.ParseException;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.utils.Constant;
import k5keditor.view.K5KObjectRetreiver;
import k5keditor.view.K5kPanel;
import k5keditor.view.menu.PopupMenu;
import k5keditor.view.model.StringDataModel;
import k5keditor.view.model.ValueModel;
import xc.widget.Histogram;
import xc.widget.model.GradientPalette;
import xc.widget.model.IntegerModel;

public class FormantenvelopePanel extends K5kPanel {

	private static final long serialVersionUID = 1L;

	// Objects

	private ValueModel attackRateModel;
	private ValueModel attackLevelModel;
	private ValueModel decay1RateModel;
	private ValueModel decay1LevelModel;
	private ValueModel decay2RateModel;
	private ValueModel decay2LevelModel;
	private ValueModel releaseRateModel;
	private ValueModel releaseLevelModel;
	private IntegerModel envViewModel;
	private Histogram envViewHisto;
	private StringDataModel loopModel;
	private ValueModel envDepthModel;
	private PopupMenu popupMenu;

	// indexes
	private static int attackRateIndex = 3;
	private static int attackLevelIndex = 4;
	private static int decay1RateIndex = 5;
	private static int decay1LevelIndex = 6;
	private static int decay2RateIndex = 7;
	private static int decay2LevelIndex = 8;
	private static int releaseRateIndex = 9;
	private static int releaseLevelIndex = 10;
	private static int envDepthIndex = 2;
	private static int loopIndex = 11;

	// init Data
	private static int envSize = 512;
	private static int envMaxvalue = 128;
	private static int lineWidth = 1;
	private static String[] loops = { "OFF", "LP1", "LP2" };

	public FormantenvelopePanel() {
		super(Constant.getI18n("formantEnvelopeTitle"));
	}

	@Override
	protected void initGUI() throws ParseException {

		envViewModel = new IntegerModel(envSize, envMaxvalue);
		final GradientPalette pal = GradientPalette.DEFAULT_GRADIENT;
		envViewHisto = new Histogram(envViewModel, pal, lineWidth, envMaxvalue);
		addHistoComponent(envViewHisto, DEFAULT_COMP_WIDTH, 7);

		// Attack Rate
		addLabel("formantAttack", DEFAULT_COMP_WIDTH);
		attackRateModel = new ValueModel(DEPTH_0_LOW, DEPTH_127_HIGH);
		addInnerComponent(getComponentAndUpdateView(attackRateModel, attackRateIndex, K5KType.FORMANT_PARAMETER, DEPTH_0_DELTA));

		// Attack level
		attackLevelModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponentAndUpdateView(attackLevelModel, attackLevelIndex, K5KType.FORMANT_PARAMETER, DEPTH_64_DELTA));

		// Decay1 Rate
		addLabel("formantDecay1", DEFAULT_COMP_WIDTH);
		decay1RateModel = new ValueModel(DEPTH_0_LOW, DEPTH_127_HIGH);
		addInnerComponent(getComponentAndUpdateView(decay1RateModel, decay1RateIndex, K5KType.FORMANT_PARAMETER, DEPTH_0_DELTA));

		// Decay1 level
		decay1LevelModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponentAndUpdateView(decay1LevelModel, decay1LevelIndex, K5KType.FORMANT_PARAMETER, DEPTH_64_DELTA));

		// Decay2 Rate
		addLabel("formantDecay2", DEFAULT_COMP_WIDTH);
		decay2RateModel = new ValueModel(DEPTH_0_LOW, DEPTH_127_HIGH);
		addInnerComponent(getComponentAndUpdateView(decay2RateModel, decay2RateIndex, K5KType.FORMANT_PARAMETER, DEPTH_0_DELTA));

		// Decay2 level
		decay2LevelModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponentAndUpdateView(decay2LevelModel, decay2LevelIndex, K5KType.FORMANT_PARAMETER, DEPTH_64_DELTA));

		// Release Rate
		addLabel("formantRelease", DEFAULT_COMP_WIDTH);
		releaseRateModel = new ValueModel(DEPTH_0_LOW, DEPTH_127_HIGH);
		addInnerComponent(getComponentAndUpdateView(releaseRateModel, releaseRateIndex, K5KType.FORMANT_PARAMETER, DEPTH_0_DELTA));

		// Release level
		releaseLevelModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponentAndUpdateView(releaseLevelModel, releaseLevelIndex, K5KType.FORMANT_PARAMETER, DEPTH_64_DELTA));

		// Env Depth
		addLabel("formantEnvDepth", DEFAULT_COMP_WIDTH);
		envDepthModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(envDepthModel, envDepthIndex, K5KType.FORMANT_PARAMETER, DEPTH_64_DELTA));

		// Loop
		addLabel("formantloop", DEFAULT_COMP_WIDTH);
		loopModel = new StringDataModel(loops);
		addFinalComponent(getComponent(loopModel, loopIndex, K5KType.FORMANT_PARAMETER));

		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(K5KType.FORMANT_PARAMETER);

		popupMenu = new PopupMenu(k5kObject);
		setComponentPopupMenu(envViewHisto, popupMenu);
	}

	@Override
	public void refreshData() {
		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(K5KType.FORMANT_PARAMETER);

		// Attack Rate
		attackRateModel.setSelectedItem(k5kObject.getData(attackRateIndex) - DEPTH_0_DELTA);

		// Attack Level
		attackLevelModel.setSelectedItem(k5kObject.getData(attackLevelIndex) - DEPTH_64_DELTA);

		// Decay1 Rate
		decay1RateModel.setSelectedItem(k5kObject.getData(decay1RateIndex) - DEPTH_0_DELTA);

		// Decay1 Level
		decay1LevelModel.setSelectedItem(k5kObject.getData(decay1LevelIndex) - DEPTH_64_DELTA);

		// Decay2 Rate
		decay2RateModel.setSelectedItem(k5kObject.getData(decay2RateIndex) - DEPTH_0_DELTA);

		// Decay2 Level
		decay2LevelModel.setSelectedItem(k5kObject.getData(decay2LevelIndex) - DEPTH_64_DELTA);

		// Release Rate
		releaseRateModel.setSelectedItem(k5kObject.getData(releaseRateIndex) - DEPTH_0_DELTA);

		// Release Level
		releaseLevelModel.setSelectedItem(k5kObject.getData(releaseLevelIndex) - DEPTH_64_DELTA);

		// Env Depth
		envDepthModel.setSelectedItem(k5kObject.getData(envDepthIndex) - DEPTH_64_DELTA);

		// Loop
		loopModel.setSelectedItem(loopModel.getElementAt(k5kObject.getData(loopIndex)));

		popupMenu.setModel(k5kObject);

		refreshView();
	}

	@Override
	public void refreshView() {
		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(K5KType.FORMANT_PARAMETER);
		
		final int envRateMax = 127;
		final int envAttackTime = envRateMax - k5kObject.getData(attackRateIndex);
		final int envAttackLevel = k5kObject.getData(attackLevelIndex);
		final int envDecay1Time = (envRateMax - k5kObject.getData(decay1RateIndex)) + envAttackTime;
		final int envDecay1Level = k5kObject.getData(decay1LevelIndex);
		final int envDecay2Time = (envRateMax - k5kObject.getData(decay2RateIndex)) + envDecay1Time;
		final int envDecay2Level = k5kObject.getData(decay2LevelIndex);
		final int envReleaseTime = (envRateMax -k5kObject.getData(releaseRateIndex)) + envDecay2Time;
		final int envReleaseLevel = k5kObject.getData(releaseLevelIndex);

		final int startTime = 0;
		final int startEndlevel = 64;

		envViewModel.setSegment(startTime, startEndlevel, envAttackTime, envAttackLevel);
		envViewModel.setSegment(envAttackTime, envAttackLevel, envDecay1Time, envDecay1Level);
		envViewModel.setSegment(envDecay1Time, envDecay1Level, envDecay2Time, envDecay2Level);
		envViewModel.setSegment(envDecay2Time, envDecay2Level, envReleaseTime, envReleaseLevel);
		envViewModel.setSegment(envReleaseTime, envReleaseLevel, envSize, envReleaseLevel);

		updateUI();
	}
}
