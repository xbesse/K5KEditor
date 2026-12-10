package k5keditor.view.dca;

import java.text.ParseException;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.utils.Constant;
import k5keditor.view.K5KObjectRetreiver;
import k5keditor.view.K5kPanel;
import k5keditor.view.model.ValueModel;

public class DcaKstoEnvPanel extends K5kPanel {

	private static final long serialVersionUID = 1L;

	// Objects
	private ValueModel ksLevelModel;
	private ValueModel ksAttackTimeModel;
	private ValueModel ksDecay1TimeModel;
	private ValueModel releaseModel;

	// indexes
	private static int ksLevelIndex = 7;
	private static int ksAttackTimeIndex = 8;
	private static int ksDecay1TimeIndex = 9;
	private static int releaseIndex = 10;

	// init Data

	public DcaKstoEnvPanel() {
		super(Constant.getI18n("dcaKStoEnvPanelTitle"));
	}

	@Override
	protected void initGUI() throws ParseException {

		// Level
		addLabel("dcaksLevel", DEFAULT_COMP_WIDTH);
		ksLevelModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(ksLevelModel, ksLevelIndex, K5KType.DCA, DEPTH_64_DELTA));

		// Env Attack Time
		addLabel("dcaksAttackTime", DEFAULT_COMP_WIDTH);
		ksAttackTimeModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(ksAttackTimeModel, ksAttackTimeIndex, K5KType.DCA, DEPTH_64_DELTA));

		// Env Decay 1 Time
		addLabel("dcaksDecay1Time", DEFAULT_COMP_WIDTH);
		ksDecay1TimeModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(ksDecay1TimeModel, ksDecay1TimeIndex, K5KType.DCA, DEPTH_64_DELTA));

		// Release
		addLabel("dcaksRelease", DEFAULT_COMP_WIDTH);
		releaseModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(releaseModel, releaseIndex, K5KType.DCA, DEPTH_64_DELTA));
	}

	@Override
	public void refreshData() {
		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(K5KType.DCA);

		// Level
		ksLevelModel.setSelectedItem(k5kObject.getData(ksLevelIndex) - DEPTH_64_DELTA);

		// Env Attack time
		ksAttackTimeModel.setSelectedItem(k5kObject.getData(ksAttackTimeIndex) - DEPTH_64_DELTA);

		// Env Decay1 Time
		ksDecay1TimeModel.setSelectedItem(k5kObject.getData(ksDecay1TimeIndex) - DEPTH_64_DELTA);

		// Release
		releaseModel.setSelectedItem(k5kObject.getData(releaseIndex) - DEPTH_64_DELTA);

		updateUI();
	}

	@Override
	public void refreshView() {

	}
}
