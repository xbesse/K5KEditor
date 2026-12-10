package k5keditor.view.formantFilter;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.text.ParseException;

import javax.swing.JPanel;

import k5keditor.utils.Constant;
import k5keditor.view.K5kInternalFrame;
import k5keditor.view.toolbar.SourceSelectorToolbar;

public class FormantFilterWindow extends K5kInternalFrame {

	private static final long serialVersionUID = 1L;
	private FormantParameterPanel commonPanel;
	private FormantenvelopePanel envPanel;
	private FormantBandPanel bandPanel;

	public FormantFilterWindow() {
		super(Constant.getI18n("FormantFilterWindowTitle"), 1000, 480);

	}

	@Override
	public void refreshData() {
		commonPanel.refreshData();
		envPanel.refreshData();
		bandPanel.refreshData();
		updateUI();
	}

	@Override
	protected void initGUI() throws ParseException {
		this.setLayout(new BorderLayout());

		this.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
		final SourceSelectorToolbar toolBar = SourceSelectorToolbar.getInstance();

		toolBar.addFrame(this);
		commonPanel = new FormantParameterPanel();
		envPanel = new FormantenvelopePanel();
		bandPanel = new FormantBandPanel();

		final JPanel innerPanel = new JPanel();
		final GridBagLayout layout = new GridBagLayout();
		final GridBagConstraints constraints = new GridBagConstraints();
		innerPanel.setLayout(layout);

		constraints.gridwidth = 1;
		constraints.gridheight = 1;
		constraints.ipadx = 0;
		constraints.ipady = 0;

		layout.setConstraints(commonPanel, constraints);

		constraints.gridwidth = GridBagConstraints.REMAINDER;
		layout.setConstraints(envPanel, constraints);
		layout.setConstraints(bandPanel, constraints);

		innerPanel.add(commonPanel);
		innerPanel.add(envPanel);
		innerPanel.add(bandPanel);

		this.getContentPane().add(innerPanel, BorderLayout.CENTER);
	}
}
