package k5keditor.view.dcf;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.text.ParseException;

import javax.swing.JPanel;

import k5keditor.utils.Constant;
import k5keditor.view.K5kInternalFrame;
import k5keditor.view.toolbar.SourceSelectorToolbar;

public class DcfWindow extends K5kInternalFrame {

	private static final long serialVersionUID = 1L;
	private DcfPanel dcfPanel;
	private DcfEnvPanel dcfEnvpanel;
	private DcfKstoEnvPanel ksVeloPanel;

	public DcfWindow() {
		super(Constant.getI18n("dcfWindowTitle"), 700, 400);

	}

	@Override
	public void refreshData() {
		dcfPanel.refreshData();
		dcfEnvpanel.refreshData();
		ksVeloPanel.refreshData();
		updateUI();

	}

	@Override
	protected void initGUI() throws ParseException {
		this.setLayout(new BorderLayout());

		this.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
		final SourceSelectorToolbar toolBar = SourceSelectorToolbar.getInstance();

		toolBar.addFrame(this);
		dcfPanel = new DcfPanel();
		ksVeloPanel = new DcfKstoEnvPanel();
		dcfEnvpanel = new DcfEnvPanel();

		final JPanel innerPanel = new JPanel();
		final GridBagLayout layout = new GridBagLayout();
		final GridBagConstraints constraints = new GridBagConstraints();
		innerPanel.setLayout(layout);

		constraints.gridwidth = 1;
		constraints.gridheight = 1;
		constraints.ipadx = 0;
		constraints.ipady = 0;
		layout.setConstraints(dcfPanel, constraints);

		constraints.gridwidth = GridBagConstraints.REMAINDER;
		layout.setConstraints(ksVeloPanel, constraints);
		layout.setConstraints(dcfEnvpanel, constraints);

		innerPanel.add(dcfPanel);
		innerPanel.add(ksVeloPanel);
		innerPanel.add(dcfEnvpanel);

		this.getContentPane().add(innerPanel, BorderLayout.CENTER);

	}
}
