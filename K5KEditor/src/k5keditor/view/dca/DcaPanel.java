package k5keditor.view.dca;

import java.text.ParseException;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.utils.Constant;
import k5keditor.view.K5KObjectRetreiver;
import k5keditor.view.K5kPanel;
import k5keditor.view.menu.PopupMenu;
import k5keditor.view.model.ValueModel;
import xc.widget.Histogram;
import xc.widget.model.GradientPalette;
import xc.widget.model.IntegerModel;

public class DcaPanel extends K5kPanel {

	private static final long serialVersionUID = 1L;

	// Objects
	private ValueModel veloCurveModel;
	private ValueModel envAttackTimeModel;
	private ValueModel envDecay1TimeModel;
	private ValueModel envDecay1LevelModel;
	private ValueModel envDecay2TimeModel;
	private ValueModel envDecay2LevelModel;
	private ValueModel envReleaseTimeModel;
	private IntegerModel envViewModel;
	private Histogram envViewHisto;

	private PopupMenu popupMenu;

	// indexes
	private static int veloCurveIndex = 0;
	private static int envAttackTimeIndex = 1;
	private static int envDecay1TimeIndex = 2;
	private static int envDecay1LevelIndex = 3;
	private static int envDecay2TimeIndex = 4;
	private static int envDecay2LevelIndex = 5;
	private static int envReleaseTimeIndex = 6;

	// init Data
	private static int envSize = 512;
	private static int envMaxvalue = 128;
	private static int lineWidth = 1;

	public DcaPanel() {
		super(Constant.getI18n("dcaPanelTitle"));
	}

	@Override
	protected void initGUI() throws ParseException {

		// Env
		envViewModel = new IntegerModel(envSize, envMaxvalue);
		final GradientPalette pal = GradientPalette.DEFAULT_GRADIENT;
		envViewHisto = new Histogram(envViewModel, pal, lineWidth, envMaxvalue);
		addHistoComponent(envViewHisto, DEFAULT_COMP_WIDTH, 7);

		// Velo Curve
		addLabel("dcfVeloCurve", DEFAULT_COMP_WIDTH);
		veloCurveModel = new ValueModel(DEPTH_0_LOW, DEPTH_11_HIGH);
		addFinalComponent(getComponent(veloCurveModel, veloCurveIndex, K5KType.DCA, DEPTH_M1_DELTA));

		// Env Attack Time
		addLabel("dcfEnvAttackTime", DEFAULT_COMP_WIDTH);
		envAttackTimeModel = new ValueModel(DEPTH_0_LOW, DEPTH_127_HIGH);
		addFinalComponent(getComponentAndUpdateView(envAttackTimeModel, envAttackTimeIndex, K5KType.DCA, DEPTH_0_DELTA));

		// Env Decay1 Time
		addLabel("dcfEnvDecay1Time", DEFAULT_COMP_WIDTH);
		envDecay1TimeModel = new ValueModel(DEPTH_0_LOW, DEPTH_127_HIGH);
		addFinalComponent(getComponentAndUpdateView(envDecay1TimeModel, envDecay1TimeIndex, K5KType.DCA, DEPTH_0_DELTA));

		// Env Decay1 Level
		addLabel("dcfEnvDecay1Level", DEFAULT_COMP_WIDTH);
		envDecay1LevelModel = new ValueModel(DEPTH_0_LOW, DEPTH_127_HIGH);
		addFinalComponent(getComponentAndUpdateView(envDecay1LevelModel, envDecay1LevelIndex, K5KType.DCA, DEPTH_0_DELTA));

		// Env Decay2 Time
		addLabel("dcfEnvDecay2Time", DEFAULT_COMP_WIDTH);
		envDecay2TimeModel = new ValueModel(DEPTH_0_LOW, DEPTH_127_HIGH);
		addFinalComponent(getComponentAndUpdateView(envDecay2TimeModel, envDecay2TimeIndex, K5KType.DCA, DEPTH_0_DELTA));

		// Env Decay2 Level
		addLabel("dcfEnvDecay2Level", DEFAULT_COMP_WIDTH);
		envDecay2LevelModel = new ValueModel(DEPTH_0_LOW, DEPTH_127_HIGH);
		addFinalComponent(getComponentAndUpdateView(envDecay2LevelModel, envDecay2LevelIndex, K5KType.DCA, DEPTH_0_DELTA));

		// Env Release Time
		addLabel("dcfEnvReleaseTime", DEFAULT_COMP_WIDTH);
		envReleaseTimeModel = new ValueModel(DEPTH_0_LOW, DEPTH_127_HIGH);
		addFinalComponent(getComponentAndUpdateView(envReleaseTimeModel, envReleaseTimeIndex, K5KType.DCA, DEPTH_0_DELTA));

		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(K5KType.DCA);

		popupMenu = new PopupMenu(k5kObject);
		setComponentPopupMenu(envViewHisto, popupMenu);
	}

	@Override
	public void refreshData() {
		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(K5KType.DCA);

		// Velo Curve
		veloCurveModel.setSelectedItem(k5kObject.getData(veloCurveIndex) - DEPTH_M1_DELTA);

		// Env Attack Time
		envAttackTimeModel.setSelectedItem(k5kObject.getData(envAttackTimeIndex) - DEPTH_0_DELTA);

		// Env Decay1 Time
		envDecay1TimeModel.setSelectedItem(k5kObject.getData(envDecay1TimeIndex) - DEPTH_0_DELTA);

		// Env Decay1 level
		envDecay1LevelModel.setSelectedItem(k5kObject.getData(envDecay1LevelIndex) - DEPTH_0_DELTA);

		// Env Decay2 Time
		envDecay2TimeModel.setSelectedItem(k5kObject.getData(envDecay2TimeIndex) - DEPTH_0_DELTA);

		// Env Decay2 level
		envDecay2LevelModel.setSelectedItem(k5kObject.getData(envDecay2LevelIndex) - DEPTH_0_DELTA);

		// Env release Time
		envReleaseTimeModel.setSelectedItem(k5kObject.getData(envReleaseTimeIndex) - DEPTH_0_DELTA);

		popupMenu.setModel(k5kObject);
		refreshView();
	}

	@Override
	public void refreshView() {
		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(K5KType.DCA);

		final int envAttackTime = k5kObject.getData(envAttackTimeIndex);
		final int envDecay1Time = k5kObject.getData(envDecay1TimeIndex) + envAttackTime;
		final int envDecay1Level = k5kObject.getData(envDecay1LevelIndex);
		final int envDecay2Time = k5kObject.getData(envDecay2TimeIndex) + envDecay1Time;
		final int envDecay2Level = k5kObject.getData(envDecay2LevelIndex);
		final int envReleaseTime = k5kObject.getData(envReleaseTimeIndex) + envDecay2Time;

		final int startTime = 0;
		final int maxLevel = 127;
		final int startEndlevel = 0;

		envViewModel.setSegment(startTime, startEndlevel, envAttackTime, maxLevel);
		envViewModel.setSegment(envAttackTime, maxLevel, envDecay1Time, envDecay1Level);
		envViewModel.setSegment(envDecay1Time, envDecay1Level, envDecay2Time, envDecay2Level);
		envViewModel.setSegment(envDecay2Time, envDecay2Level, envReleaseTime, startEndlevel);
		envViewModel.setSegment(envReleaseTime, startEndlevel, envSize, startEndlevel);

		updateUI();
	}
}
