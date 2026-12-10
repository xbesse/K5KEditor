package k5keditor.view.dcf;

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

public class DcfEnvPanel extends K5kPanel {

	private static final long serialVersionUID = 1L;

	// Objects
	private ValueModel envDepthModel;
	private ValueModel envAttackTimeModel;
	private ValueModel envDecay1TimeModel;
	private ValueModel envDecay1LevelModel;
	private ValueModel envDecay2TimeModel;
	private ValueModel envDecay2LevelModel;
	private ValueModel envReleaseTimeModel;
	private IntegerModel dcfEnvViewModel;
	private Histogram dcfEnvViewHisto;

	private PopupMenu popupMenu;

	// indexes
	private static int envDepthIndex = 8;
	private static int envAttackTimeIndex = 9;
	private static int envDecay1TimeIndex = 10;
	private static int envDecay1LevelIndex = 11;
	private static int envDecay2TimeIndex = 12;
	private static int envDecay2LevelIndex = 13;
	private static int envReleaseTimeIndex = 14;

	// init Data
	private static int envSize = 512;
	private static int envMaxvalue = 128;
	private static int lineWidth = 1;

	public DcfEnvPanel() {
		super(Constant.getI18n("dcfEnvPanelTitle"));
	}

	@Override
	protected void initGUI() throws ParseException {

		// Env
		dcfEnvViewModel = new IntegerModel(envSize, envMaxvalue);
		final GradientPalette pal = GradientPalette.DEFAULT_GRADIENT;
		dcfEnvViewHisto = new Histogram(dcfEnvViewModel, pal, lineWidth, envMaxvalue);
		addHistoComponent(dcfEnvViewHisto, DEFAULT_COMP_WIDTH, 7);

		// Env Depth
		addLabel("dcfEnvDepth", DEFAULT_COMP_WIDTH);
		envDepthModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponentAndUpdateView(envDepthModel, envDepthIndex, K5KType.DCF, DEPTH_64_DELTA));

		// Env Attack Time
		addLabel("dcfEnvAttackTime", DEFAULT_COMP_WIDTH);
		envAttackTimeModel = new ValueModel(DEPTH_0_LOW, DEPTH_127_HIGH);
		addFinalComponent(getComponentAndUpdateView(envAttackTimeModel, envAttackTimeIndex, K5KType.DCF, DEPTH_0_DELTA));

		// Env Decay1 Time
		addLabel("dcfEnvDecay1Time", DEFAULT_COMP_WIDTH);
		envDecay1TimeModel = new ValueModel(DEPTH_0_LOW, DEPTH_127_HIGH);
		addFinalComponent(getComponentAndUpdateView(envDecay1TimeModel, envDecay1TimeIndex, K5KType.DCF, DEPTH_0_DELTA));

		// Env Decay1 Level
		addLabel("dcfEnvDecay1Level", DEFAULT_COMP_WIDTH);
		envDecay1LevelModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponentAndUpdateView(envDecay1LevelModel, envDecay1LevelIndex, K5KType.DCF, DEPTH_64_DELTA));

		// Env Decay2 Time
		addLabel("dcfEnvDecay2Time", DEFAULT_COMP_WIDTH);
		envDecay2TimeModel = new ValueModel(DEPTH_0_LOW, DEPTH_127_HIGH);
		addFinalComponent(getComponentAndUpdateView(envDecay2TimeModel, envDecay2TimeIndex, K5KType.DCF, DEPTH_0_DELTA));

		// Env Decay2 Level
		addLabel("dcfEnvDecay2Level", DEFAULT_COMP_WIDTH);
		envDecay2LevelModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponentAndUpdateView(envDecay2LevelModel, envDecay2LevelIndex, K5KType.DCF, DEPTH_64_DELTA));

		// Env Release Time
		addLabel("dcfEnvReleaseTime", DEFAULT_COMP_WIDTH);
		envReleaseTimeModel = new ValueModel(DEPTH_0_LOW, DEPTH_127_HIGH);
		addFinalComponent(getComponentAndUpdateView(envReleaseTimeModel, envReleaseTimeIndex, K5KType.DCF, DEPTH_0_DELTA));

		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(K5KType.DCF);

		popupMenu = new PopupMenu(k5kObject);
		setComponentPopupMenu(dcfEnvViewHisto, popupMenu);
	}

	@Override
	public void refreshData() {
		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(K5KType.DCF);

		// Env Depth
		envDepthModel.setSelectedItem(k5kObject.getData(envDepthIndex) - DEPTH_64_DELTA);

		// Env Attack Time
		envAttackTimeModel.setSelectedItem(k5kObject.getData(envAttackTimeIndex) - DEPTH_0_DELTA);

		// Env Decay1 Time
		envDecay1TimeModel.setSelectedItem(k5kObject.getData(envDecay1TimeIndex) - DEPTH_0_DELTA);

		// Env Decay1 level
		envDecay1LevelModel.setSelectedItem(k5kObject.getData(envDecay1LevelIndex) - DEPTH_64_DELTA);

		// Env Decay2 Time
		envDecay2TimeModel.setSelectedItem(k5kObject.getData(envDecay2TimeIndex) - DEPTH_0_DELTA);

		// Env Decay2 level
		envDecay2LevelModel.setSelectedItem(k5kObject.getData(envDecay2LevelIndex) - DEPTH_64_DELTA);

		// Env release Time
		envReleaseTimeModel.setSelectedItem(k5kObject.getData(envReleaseTimeIndex) - DEPTH_0_DELTA);

		popupMenu.setModel(k5kObject);
		refreshView();
	}

	@Override
	public void refreshView() {
		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(K5KType.DCF);

		// int envDepth = k5kObject.getData(envDepthIndex);
		final int envAttackTime = k5kObject.getData(envAttackTimeIndex);
		final int envDecay1Time = k5kObject.getData(envDecay1TimeIndex) + envAttackTime;
		final int envDecay1Level = k5kObject.getData(envDecay1LevelIndex);
		final int envDecay2Time = k5kObject.getData(envDecay2TimeIndex) + envDecay1Time;
		final int envDecay2Level = k5kObject.getData(envDecay2LevelIndex);
		final int envReleaseTime = k5kObject.getData(envReleaseTimeIndex) + envDecay2Time;

		final int startTime = 0;
		final int maxLevel = 127;
		final int startEndlevel = 64;

		dcfEnvViewModel.setSegment(startTime, startEndlevel, envAttackTime, maxLevel);
		dcfEnvViewModel.setSegment(envAttackTime, maxLevel, envDecay1Time, envDecay1Level);
		dcfEnvViewModel.setSegment(envDecay1Time, envDecay1Level, envDecay2Time, envDecay2Level);
		dcfEnvViewModel.setSegment(envDecay2Time, envDecay2Level, envReleaseTime, startEndlevel);
		dcfEnvViewModel.setSegment(envReleaseTime, startEndlevel, envSize, 64);

		updateUI();
	}
}
