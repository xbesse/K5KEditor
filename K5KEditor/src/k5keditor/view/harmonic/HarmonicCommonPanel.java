package k5keditor.view.harmonic;

import java.text.ParseException;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.utils.Constant;
import k5keditor.view.K5KObjectRetreiver;
import k5keditor.view.K5kPanel;
import k5keditor.view.model.StringDataModel;
import k5keditor.view.model.ValueModel;

public class HarmonicCommonPanel extends K5kPanel {

	private static final long serialVersionUID = 1L;

	// Objects
	private ValueModel totalGainModel;
	private StringDataModel groupModel;
	private ValueModel kstoGainModel;
	private ValueModel balanceVeloCurveModel;
	private ValueModel balanceVeloDepthModel;

	// indexes
	private static int totalGainIndex = 1;
	private static int harmGroupIndex = 2;
	private static int kstoGainIndex = 3;
	private static int balanceVeloCurveIndex = 4;
	private static int balanceVeloDepthIndex = 5;

	// init Data
	private static String[] groups = { "LO", "HI" };

	public HarmonicCommonPanel() {
		super(Constant.getI18n("harmonicCommonPanelTitle"));
	}

	@Override
	protected void initGUI() throws ParseException {
		// Total gain
		addLabel("harmTotalGain", DEFAULT_COMP_WIDTH);
		totalGainModel = new ValueModel(DEPTH_0_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(totalGainModel, totalGainIndex, K5KType.HARMONIC_COMMON, DEPTH_0_DELTA));

		// group
		addLabel("harmGroup", DEFAULT_COMP_WIDTH);
		groupModel = new StringDataModel(groups);
		addFinalComponent(getComponent(groupModel, harmGroupIndex, K5KType.HARMONIC_COMMON));

		// KS to Gain
		addLabel("harmKStoGain", DEFAULT_COMP_WIDTH);
		kstoGainModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(kstoGainModel, kstoGainIndex, K5KType.HARMONIC_COMMON, DEPTH_64_DELTA));

		// balance Velo Curve
		addLabel("harmBalanceVeloCurve", DEFAULT_COMP_WIDTH);
		balanceVeloCurveModel = new ValueModel(DEPTH_0_LOW, DEPTH_11_HIGH);
		addFinalComponent(getComponent(balanceVeloCurveModel, balanceVeloCurveIndex, K5KType.HARMONIC_COMMON, DEPTH_M1_DELTA));

		// balance Velo Depth
		addLabel("harmBalanceVeloDepth", DEFAULT_COMP_WIDTH);
		balanceVeloDepthModel = new ValueModel(DEPTH_0_LOW, DEPTH_127_HIGH);
		addFinalComponent(getComponent(balanceVeloDepthModel, balanceVeloDepthIndex, K5KType.HARMONIC_COMMON, DEPTH_0_DELTA));
	}

	@Override
	public void refreshData() {
		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(K5KType.HARMONIC_COMMON);

		// Total gain
		totalGainModel.setSelectedItem(k5kObject.getData(totalGainIndex) - DEPTH_0_DELTA);

		// Group
		groupModel.setSelectedItem(groupModel.getElementAt(k5kObject.getData(harmGroupIndex)));

		// KS to Gain
		kstoGainModel.setSelectedItem(k5kObject.getData(kstoGainIndex) - DEPTH_64_DELTA);

		// balance Velo Curve
		balanceVeloCurveModel.setSelectedItem(k5kObject.getData(balanceVeloCurveIndex) - DEPTH_M1_DELTA);

		// balance Velo Depth
		balanceVeloDepthModel.setSelectedItem(k5kObject.getData(balanceVeloDepthIndex) - DEPTH_0_DELTA);

		updateUI();
	}

	@Override
	public void refreshView() {

	}
}
