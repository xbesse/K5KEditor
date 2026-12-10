package k5keditor.view.harmonic;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.text.ParseException;

import javax.swing.JPanel;

import k5keditor.utils.Constant;
import k5keditor.view.K5kInternalFrame;
import k5keditor.view.K5kPanel;
import k5keditor.view.toolbar.SourceSelectorToolbar;

public class HarmonicWindow extends K5kInternalFrame {

	private static final long serialVersionUID = 1L;
	private HarmonicCommonPanel commonPanel;
	private HarmonicViewPanel viewPanel;
	private SpectrogramViewPanel spectroPanel;

	public HarmonicWindow() {
		super(Constant.getI18n("HarmonicWindowTitle"), 850, 550);

	}

	@Override
	public void refreshData() {
		commonPanel.refreshData();
		viewPanel.refreshData();
		spectroPanel.refreshData();
		updateUI();

	}

	public K5kPanel getSpectro() {
		return spectroPanel;
	}

	@Override
	protected void initGUI() throws ParseException {
		this.setLayout(new BorderLayout());

		this.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
		final SourceSelectorToolbar toolBar = SourceSelectorToolbar.getInstance();

		toolBar.addFrame(this);
		commonPanel = new HarmonicCommonPanel();
		viewPanel = new HarmonicViewPanel();
		spectroPanel = new SpectrogramViewPanel();

		final JPanel innerPanel = new JPanel();
		final GridBagLayout layout = new GridBagLayout();
		final GridBagConstraints constraints = new GridBagConstraints();
		innerPanel.setLayout(layout);

		constraints.gridwidth = 1;
		constraints.gridheight = 1;
		constraints.ipadx = 0;
		constraints.ipady = 0;
		layout.setConstraints(commonPanel, constraints);
		constraints.gridwidth = 2;
		layout.setConstraints(viewPanel, constraints);
		constraints.gridwidth = GridBagConstraints.REMAINDER;
		layout.setConstraints(spectroPanel, constraints);

		innerPanel.add(commonPanel);
		innerPanel.add(spectroPanel);
		innerPanel.add(viewPanel);

		this.getContentPane().add(innerPanel, BorderLayout.CENTER);

	}
}
