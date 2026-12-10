package k5keditor.view.dca;

import java.text.ParseException;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.utils.Constant;
import k5keditor.view.K5KObjectRetreiver;
import k5keditor.view.K5kPanel;
import k5keditor.view.model.ValueModel;

public class DcaVelotoEnvPanel extends K5kPanel {

	private static final long serialVersionUID = 1L;

	// Objects
	private ValueModel veloLevelModel;
	private ValueModel veloAttackTimeModel;
	private ValueModel veloDecay1TimeModel;
	private ValueModel veloleaseModel;

	// indexes
	private static int veloLevelIndex = 11;
	private static int veloAttackTimeIndex = 12;
	private static int veloDecay1TimeIndex = 13;
	private static int releaseIndex = 14;

	// init Data

	public DcaVelotoEnvPanel() {
		super(Constant.getI18n("dcaVelotoEnvPanelTitle"));
	}

	@Override
	protected void initGUI() throws ParseException {

		// Level
		addLabel("dcaveloLevel", DEFAULT_COMP_WIDTH);
		veloLevelModel = new ValueModel(DEPTH_0_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(veloLevelModel, veloLevelIndex, K5KType.DCA, DEPTH_0_DELTA));

		// Env Attack Time
		addLabel("dcaveloAttackTime", DEFAULT_COMP_WIDTH);
		veloAttackTimeModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(veloAttackTimeModel, veloAttackTimeIndex, K5KType.DCA, DEPTH_64_DELTA));

		// Env Decay 1 Time
		addLabel("dcaveloDecay1Time", DEFAULT_COMP_WIDTH);
		veloDecay1TimeModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(veloDecay1TimeModel, veloDecay1TimeIndex, K5KType.DCA, DEPTH_64_DELTA));

		// Release
		addLabel("dcaveloRelease", DEFAULT_COMP_WIDTH);
		veloleaseModel = new ValueModel(DEPTH_63_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(veloleaseModel, releaseIndex, K5KType.DCA, DEPTH_64_DELTA));
	}

	@Override
	public void refreshData() {
		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(K5KType.DCA);

		// Level
		veloLevelModel.setSelectedItem(k5kObject.getData(veloLevelIndex) - DEPTH_0_DELTA);

		// Env Attack time
		veloAttackTimeModel.setSelectedItem(k5kObject.getData(veloAttackTimeIndex) - DEPTH_64_DELTA);

		// Env Decay1 Time
		veloDecay1TimeModel.setSelectedItem(k5kObject.getData(veloDecay1TimeIndex) - DEPTH_64_DELTA);

		// Release
		veloleaseModel.setSelectedItem(k5kObject.getData(releaseIndex) - DEPTH_64_DELTA);

		updateUI();
	}

	@Override
	public void refreshView() {

	}
}
