package k5keditor.view.dcf;

import java.text.ParseException;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.utils.Constant;
import k5keditor.view.K5KObjectRetreiver;
import k5keditor.view.K5kPanel;
import k5keditor.view.model.ValueModel;

public class DcfKstoEnvPanel extends K5kPanel {

	private static final long serialVersionUID = 1L;

	// Objects
	private ValueModel ksAttackTimeModel;
	private ValueModel ksDecay1TimeModel;
	private ValueModel veloEnvDepthModel;
	private ValueModel veloAttackModel;
	private ValueModel veloDecay1Model;

	// indexes
	private static int ksAttackTimeIndex = 15;
	private static int ksDecay1TimeIndex = 16;
	private static int veloEnvDepthIndex = 17;
	private static int veloAttackIndex = 18;
	private static int veloDecay1Index = 19;

	// init Data

	public DcfKstoEnvPanel() {
		super(Constant.getI18n("dcfKStoEnvPanelTitle"));
	}

	@Override
	protected void initGUI() throws ParseException {

		addTitle("dcfksFollow");
		// Env Attack Time
		addLabel("dcfksAttackTime", DEFAULT_COMP_WIDTH);
		ksAttackTimeModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(ksAttackTimeModel, ksAttackTimeIndex, K5KType.DCF, DEPTH_64_DELTA));

		// Env Decay 1 Time
		addLabel("dcfksDecay1Time", DEFAULT_COMP_WIDTH);
		ksDecay1TimeModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(ksDecay1TimeModel, ksDecay1TimeIndex, K5KType.DCF, DEPTH_64_DELTA));

		addTitle("dcfVelo");
		// Velo Env Depth
		addLabel("dcfVeloEnvDepth", DEFAULT_COMP_WIDTH);
		veloEnvDepthModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(veloEnvDepthModel, veloEnvDepthIndex, K5KType.DCF, DEPTH_64_DELTA));

		// Velo Attack
		addLabel("dcfVeloAttack", DEFAULT_COMP_WIDTH);
		veloAttackModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(veloAttackModel, veloAttackIndex, K5KType.DCF, DEPTH_64_DELTA));

		// Velo Decay1
		addLabel("dcfVeloDecay1", DEFAULT_COMP_WIDTH);
		veloDecay1Model = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(veloDecay1Model, veloDecay1Index, K5KType.DCF, DEPTH_64_DELTA));
	}

	@Override
	public void refreshData() {
		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(K5KType.DCF);

		// Env Depth
		ksAttackTimeModel.setSelectedItem(k5kObject.getData(ksAttackTimeIndex) - DEPTH_64_DELTA);

		// Env Attack Time
		ksDecay1TimeModel.setSelectedItem(k5kObject.getData(ksDecay1TimeIndex) - DEPTH_64_DELTA);

		// Velo Env Depth
		veloEnvDepthModel.setSelectedItem(k5kObject.getData(veloEnvDepthIndex) - DEPTH_64_DELTA);

		// Velo Attack
		veloAttackModel.setSelectedItem(k5kObject.getData(veloAttackIndex) - DEPTH_64_DELTA);

		// Velo Decay1
		veloDecay1Model.setSelectedItem(k5kObject.getData(veloDecay1Index) - DEPTH_64_DELTA);

		updateUI();
	}

	@Override
	public void refreshView() {

	}
}
