package k5keditor.view.dcf;

import java.text.ParseException;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.utils.Constant;
import k5keditor.view.K5KObjectRetreiver;
import k5keditor.view.K5kPanel;
import k5keditor.view.model.StringDataModel;
import k5keditor.view.model.ValueModel;

public class DcfPanel extends K5kPanel {

	private static final long serialVersionUID = 1L;

	// Objects
	private ValueModel veloCurveModel;
	private ValueModel resoModel;
	private StringDataModel levelModel;
	private ValueModel cutoffModel;
	private ValueModel cutoffKsDepthModel;
	private ValueModel cutoffVeloDepthModel;

	private StringDataModel activeModel;

	private StringDataModel modeModel;

	private static String[] levelData = { "7", "6", "5", "4", "3", "2", "1", "0" };

	// indexes
	private static int activeIndex = 0;
	private static int modeIndex = 1;
	private static int veloCurveIndex = 2;
	private static int resoIndex = 3;
	private static int levelIndex = 4;
	private static int cutOffIndex = 5;
	private static int cutoffKsDepthIndex = 6;
	private static int cutoffVeloDepthIndex = 7;

	// init Data
	private static String[] activeData = { Constant.getI18n("DCFActive"), Constant.getI18n("DCFBypass") };
	private static String[] modeData = { Constant.getI18n("DCFLopass"), Constant.getI18n("DCFHipass") };

	public DcfPanel() {
		super(Constant.getI18n("dcfPanelTitle"));
	}

	@Override
	protected void initGUI() throws ParseException {

		// Filter Active
		addLabel("dcfActiveLabel", DEFAULT_COMP_WIDTH);
		activeModel = new StringDataModel(activeData);
		addFinalComponent(getComponent(activeModel, activeIndex, K5KType.DCF));

		// Filter Active
		addLabel("dcfModeLabel", DEFAULT_COMP_WIDTH);
		modeModel = new StringDataModel(modeData);
		addFinalComponent(getComponent(modeModel, modeIndex, K5KType.DCF));

		// Velo Curve
		addLabel("dcfVeloCurve", DEFAULT_COMP_WIDTH);
		veloCurveModel = new ValueModel(DEPTH_0_LOW, DEPTH_11_HIGH);
		addFinalComponent(getComponent(veloCurveModel, veloCurveIndex, K5KType.DCF, DEPTH_M1_DELTA));

		// Resonance
		addLabel("dcfReso", DEFAULT_COMP_WIDTH);
		resoModel = new ValueModel(DEPTH_0_LOW, DEPTH_7_HIGH);
		addFinalComponent(getComponent(resoModel, resoIndex, K5KType.DCF, DEPTH_0_DELTA));

		// Level
		addLabel("dcfLevel", DEFAULT_COMP_WIDTH);
		levelModel = new StringDataModel(levelData);
		addFinalComponent(getComponent(levelModel, levelIndex, K5KType.DCF));

		// CutOff
		addLabel("dcfCutOff", DEFAULT_COMP_WIDTH);
		cutoffModel = new ValueModel(DEPTH_0_LOW, DEPTH_127_HIGH);
		addFinalComponent(getComponent(cutoffModel, cutOffIndex, K5KType.DCF, DEPTH_0_DELTA));

		// CutOff KS Depth
		addLabel("dcfCutOffKSDepth", DEFAULT_COMP_WIDTH);
		cutoffKsDepthModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(cutoffKsDepthModel, cutoffKsDepthIndex, K5KType.DCF, DEPTH_64_DELTA));

		// CutOff Velo Depth
		addLabel("dcfCutOffVeloDepth", DEFAULT_COMP_WIDTH);
		cutoffVeloDepthModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(cutoffVeloDepthModel, cutoffVeloDepthIndex, K5KType.DCF, DEPTH_64_DELTA));
	}

	@Override
	public void refreshData() {
		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(K5KType.DCF);

		// Filter
		activeModel.setSelectedItem(activeModel.getElementAt(k5kObject.getData(activeIndex)));

		// Mode
		modeModel.setSelectedItem(modeModel.getElementAt(k5kObject.getData(modeIndex)));

		// veloCurve
		veloCurveModel.setSelectedItem(k5kObject.getData(veloCurveIndex) - DEPTH_M1_DELTA);

		// Resonance
		resoModel.setSelectedItem(k5kObject.getData(resoIndex) - DEPTH_0_DELTA);

		// Level
		levelModel.setSelectedItem(levelModel.getElementAt(k5kObject.getData(levelIndex)));

		// CutOff
		cutoffModel.setSelectedItem(k5kObject.getData(cutOffIndex) - DEPTH_0_DELTA);

		// CutOffKsDepth
		cutoffKsDepthModel.setSelectedItem(k5kObject.getData(cutoffKsDepthIndex) - DEPTH_64_DELTA);

		// CutOffVeloDepth
		cutoffVeloDepthModel.setSelectedItem(k5kObject.getData(cutoffVeloDepthIndex) - DEPTH_64_DELTA);

		updateUI();
	}

	@Override
	public void refreshView() {
		// TODO Auto-generated method stub

	}
}
