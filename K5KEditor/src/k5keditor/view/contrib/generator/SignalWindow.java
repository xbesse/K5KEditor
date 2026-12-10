package k5keditor.view.contrib.generator;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.text.ParseException;

import javax.swing.JPanel;

import k5keditor.utils.Constant;
import k5keditor.view.K5kInternalFrame;
import k5keditor.view.toolbar.SourceSelectorToolbar;

public class SignalWindow extends K5kInternalFrame {

	private static final long serialVersionUID = 1L;
	private SignalPanel signalPanel;

	public SignalWindow() {
		super(Constant.getI18n("signalWindowTitle"), 700, 400);

	}

	@Override
	public void refreshData() {
		signalPanel.refreshData();
		updateUI();

	}

	@Override
	protected void initGUI() throws ParseException {
		this.setLayout(new BorderLayout());

		this.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
		final SourceSelectorToolbar toolBar = SourceSelectorToolbar.getInstance();

		toolBar.addFrame(this);
		signalPanel = new SignalPanel();

		final JPanel innerPanel = new JPanel();
		final GridBagLayout layout = new GridBagLayout();
		final GridBagConstraints constraints = new GridBagConstraints();
		innerPanel.setLayout(layout);

		constraints.gridwidth = GridBagConstraints.REMAINDER;
		constraints.gridheight = 1;
		constraints.ipadx = 0;
		constraints.ipady = 0;
		layout.setConstraints(signalPanel, constraints);

		innerPanel.add(signalPanel);

		this.getContentPane().add(innerPanel, BorderLayout.CENTER);
	}
}
