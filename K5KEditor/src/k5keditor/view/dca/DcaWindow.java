package k5keditor.view.dca;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.text.ParseException;

import javax.swing.JPanel;

import k5keditor.utils.Constant;
import k5keditor.view.K5kInternalFrame;
import k5keditor.view.toolbar.SourceSelectorToolbar;

public class DcaWindow extends K5kInternalFrame {

	private static final long serialVersionUID = 1L;
	private DcaPanel dcaPanel;
	private DcaKstoEnvPanel dcaKsPanel;
	private DcaVelotoEnvPanel dcaVeloPanel;

	public DcaWindow() {
		super(Constant.getI18n("dcaWindowTitle"), 700, 400);

	}

	@Override
	public void refreshData() {
		dcaPanel.refreshData();
		dcaKsPanel.refreshData();
		dcaVeloPanel.refreshData();
		updateUI();

	}

	@Override
	protected void initGUI() throws ParseException {
		this.setLayout(new BorderLayout());

		this.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
		final SourceSelectorToolbar toolBar = SourceSelectorToolbar.getInstance();

		toolBar.addFrame(this);
		dcaPanel = new DcaPanel();
		dcaKsPanel = new DcaKstoEnvPanel();
		dcaVeloPanel = new DcaVelotoEnvPanel();

		final JPanel innerPanel = new JPanel();
		final GridBagLayout layout = new GridBagLayout();
		final GridBagConstraints constraints = new GridBagConstraints();
		innerPanel.setLayout(layout);

		constraints.gridwidth = GridBagConstraints.REMAINDER;
		constraints.gridheight = 1;
		constraints.ipadx = 0;
		constraints.ipady = 0;
		layout.setConstraints(dcaPanel, constraints);

		innerPanel.add(dcaPanel);

		constraints.gridwidth = 1;
		layout.setConstraints(dcaKsPanel, constraints);
		layout.setConstraints(dcaVeloPanel, constraints);

		innerPanel.add(dcaKsPanel);
		innerPanel.add(dcaVeloPanel);

		this.getContentPane().add(innerPanel, BorderLayout.CENTER);

	}
}
