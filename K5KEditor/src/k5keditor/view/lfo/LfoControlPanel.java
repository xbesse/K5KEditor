package k5keditor.view.lfo;

import java.text.ParseException;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.utils.Constant;
import k5keditor.view.K5KObjectRetreiver;
import k5keditor.view.K5kPanel;
import k5keditor.view.model.ValueModel;

public class LfoControlPanel extends K5kPanel {

	private static final long serialVersionUID = 1L;

	// Objects
	private ValueModel pitchDepthModel;
	private ValueModel pitchKSModel;
	private ValueModel dcfDepthModel;
	private ValueModel dcfKSModel;
	private ValueModel dcaDepthModel;
	private ValueModel dcaKSModel;

	// indexes
	private static int pitchDepthIndex = 5;
	private static int pitchKSIndex = 6;
	private static int dcfDepthIndex = 7;
	private static int dcfKSIndex = 8;
	private static int dcaDepthIndex = 9;
	private static int dcaKSIndex = 10;

	// init Data

	public LfoControlPanel() {
		super(Constant.getI18n("lfoControlPanelTitle"));
	}

	@Override
	protected void initGUI() throws ParseException {

		// Pitch Depth
		addLabel("lfoPitchDepth", DEFAULT_COMP_WIDTH);
		pitchDepthModel = new ValueModel(DEPTH_0_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(pitchDepthModel, pitchDepthIndex, K5KType.LFO, DEPTH_0_DELTA));

		// Pitch KS
		addLabel("lfoPitchKS", DEFAULT_COMP_WIDTH);
		pitchKSModel = new ValueModel(DEPTH_63_LOW, DEPTH_127_HIGH);
		addFinalComponent(getComponent(pitchKSModel, pitchKSIndex, K5KType.LFO, DEPTH_64_DELTA));

		// DCF Depth
		addLabel("lfoDcfDepth", DEFAULT_COMP_WIDTH);
		dcfDepthModel = new ValueModel(DEPTH_0_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(dcfDepthModel, dcfDepthIndex, K5KType.LFO, DEPTH_0_DELTA));

		// DCF KS
		addLabel("lfoDcfKS", DEFAULT_COMP_WIDTH);
		dcfKSModel = new ValueModel(DEPTH_63_LOW, DEPTH_127_HIGH);
		addFinalComponent(getComponent(dcfKSModel, dcfKSIndex, K5KType.LFO, DEPTH_64_DELTA));

		// DCA Depth
		addLabel("lfoDcaDepth", DEFAULT_COMP_WIDTH);
		dcaDepthModel = new ValueModel(DEPTH_0_LOW, DEPTH_63_HIGH);
		addFinalComponent(getComponent(dcaDepthModel, dcaDepthIndex, K5KType.LFO, DEPTH_0_DELTA));

		// DCA KS
		addLabel("lfoDcaKS", DEFAULT_COMP_WIDTH);
		dcaKSModel = new ValueModel(DEPTH_63_LOW, DEPTH_127_HIGH);
		addFinalComponent(getComponent(dcaKSModel, dcaKSIndex, K5KType.LFO, DEPTH_64_DELTA));
	}

	@Override
	public void refreshData() {
		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(K5KType.LFO);

		// Pitch Depth
		pitchDepthModel.setSelectedItem(k5kObject.getData(pitchDepthIndex) - DEPTH_0_DELTA);

		// Pitch KS
		pitchKSModel.setSelectedItem(k5kObject.getData(pitchKSIndex) - DEPTH_64_DELTA);

		// DCF Depth
		dcfDepthModel.setSelectedItem(k5kObject.getData(dcfDepthIndex) - DEPTH_0_DELTA);

		// DCF KS
		dcfKSModel.setSelectedItem(k5kObject.getData(dcfKSIndex) - DEPTH_64_DELTA);

		// DCF Depth
		dcaDepthModel.setSelectedItem(k5kObject.getData(dcaDepthIndex) - DEPTH_0_DELTA);

		// DCF KS
		dcaKSModel.setSelectedItem(k5kObject.getData(dcaKSIndex) - DEPTH_64_DELTA);

		updateUI();
	}

	@Override
	public void refreshView() {

	}
}
