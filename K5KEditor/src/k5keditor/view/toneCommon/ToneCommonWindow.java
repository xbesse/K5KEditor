package k5keditor.view.toneCommon;

import java.awt.GridBagLayout;
import java.text.ParseException;

import k5keditor.utils.Constant;
import k5keditor.view.K5kInternalFrame;
import k5keditor.view.K5kPanel;

public class ToneCommonWindow extends K5kInternalFrame {
	private static final long serialVersionUID = 1;

	private K5kPanel generalPanel;
	private K5kPanel effectControl;

	public ToneCommonWindow() {
		super(Constant.getI18n("toneCommonWindowTitle"), 700, 200);
	}

	@Override
	protected void initGUI() throws ParseException {
		this.setLayout(new GridBagLayout());
		generalPanel = new GeneralPanel();
		effectControl = new EffectControlPanel();

		this.add(generalPanel);
		this.add(effectControl);
	}

	@Override
	public void refreshData() {
		generalPanel.refreshData();
		effectControl.refreshData();
		updateUI();
	}
}
