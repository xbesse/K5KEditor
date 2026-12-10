package k5keditor.view.toneCommon;

import java.text.ParseException;

import k5keditor.model.K5KType;
import k5keditor.model.decorator.Common;
import k5keditor.utils.Constant;
import k5keditor.view.K5KObjectRetreiver;
import k5keditor.view.K5kPanel;
import k5keditor.view.model.StringDataModel;
import k5keditor.view.model.ValueModel;

public class EffectControlPanel extends K5kPanel {

	private static final long serialVersionUID = 1L;

	StringDataModel sourceControlModel1;
	StringDataModel sourceControlModel2;
	StringDataModel sourceDestinationModel1;
	StringDataModel sourceDestinationModel2;
	ValueModel depthModel1;
	ValueModel depthModel2;
	int depthDelta = 64;
	private final static String[] sourceControl = { "Bender", "Ch pressure", "Wheel", "Expression", "MIDI volume", "Panpot", "General controller 1",
			"General controller 2", "General controller 3", "General controller 4", "General controller 5", "General controller 6",
			"General controller 7", "General controller 8" };
	private final static String[] sourceDest = { "Effect1 dry/wet", "Effect1 para", "Effect2 dry/wet", "Effect2 para", "Effect3 dry/wet",
			"Effect3 para", "Effect4 dry/wet", "Effect4 para", "Reverb dry/wet1", "Reverb dry/wet1" };

	public EffectControlPanel() {
		super(Constant.getI18n("effectControlPanel"));
	}

	@Override
	protected void initGUI() throws ParseException {

		// Source Control 1
		addLabel("toneSourceCtl1", DEFAULT_COMP_WIDTH);
		sourceControlModel1 = new StringDataModel(sourceControl);
		addFinalComponent(getComponent(sourceControlModel1, Common.SOURCE_CTL_1_INDEX, K5KType.COMMON));

		// Source Destination 1
		addLabel("toneSourceDest1", DEFAULT_COMP_WIDTH);
		sourceDestinationModel1 = new StringDataModel(sourceDest);
		addFinalComponent(getComponent(sourceDestinationModel1, Common.SOURCE_CTL_1_INDEX + 1, K5KType.COMMON));

		// Depth 1
		addLabel("toneDestDepth1", DEFAULT_COMP_WIDTH);
		depthModel1 = new ValueModel(DEPTH_31_LOW, DEPTH_31_HIGH);
		addFinalComponent(getComponent(depthModel1, Common.SOURCE_CTL_1_INDEX + 2, K5KType.COMMON, DEPTH_64_DELTA));

		// Source Control 2
		addLabel("toneSourceCtl2", DEFAULT_COMP_WIDTH);
		sourceControlModel2 = new StringDataModel(sourceControl);
		addFinalComponent(getComponent(sourceControlModel2, Common.SOURCE_CTL_2_INDEX, K5KType.COMMON));

		// Source Destination 1
		addLabel("toneSourceDest2", DEFAULT_COMP_WIDTH);
		sourceDestinationModel2 = new StringDataModel(sourceDest);
		addFinalComponent(getComponent(sourceDestinationModel2, Common.SOURCE_CTL_2_INDEX + 1, K5KType.COMMON));

		// Depth 1
		addLabel("toneDestDepth2", DEFAULT_COMP_WIDTH);
		depthModel2 = new ValueModel(DEPTH_31_LOW, DEPTH_31_HIGH);
		addFinalComponent(getComponent(depthModel2, Common.SOURCE_CTL_2_INDEX + 2, K5KType.COMMON, DEPTH_64_DELTA));
	}

	@Override
	public void refreshData() {
		final Common common = new Common(K5KObjectRetreiver.getModel(K5KType.COMMON));
		sourceControlModel1.setSelectedItem(sourceControlModel1.getElementAt(common.getData(Common.SOURCE_CTL_1_INDEX)));
		sourceControlModel2.setSelectedItem(sourceControlModel2.getElementAt(common.getData(Common.SOURCE_CTL_2_INDEX)));
		sourceDestinationModel1.setSelectedItem(sourceDestinationModel1.getElementAt(common.getData(Common.SOURCE_CTL_1_INDEX + 1)));
		sourceDestinationModel2.setSelectedItem(sourceDestinationModel2.getElementAt(common.getData(Common.SOURCE_CTL_2_INDEX + 1)));
		depthModel1.setSelectedItem(common.getData(Common.SOURCE_CTL_1_INDEX + 2) - DEPTH_64_DELTA);
		depthModel2.setSelectedItem(common.getData(Common.SOURCE_CTL_2_INDEX + 2) - DEPTH_64_DELTA);
		updateUI();
	}

	@Override
	public void refreshView() {
		// TODO Auto-generated method stub

	}
}
