package k5keditor.view.lfo;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.text.ParseException;

import javax.swing.JPanel;

import k5keditor.utils.Constant;
import k5keditor.view.K5kInternalFrame;
import k5keditor.view.toolbar.SourceSelectorToolbar;

public class LfoWindow extends K5kInternalFrame {

	private static final long serialVersionUID = 1L;
	private LfoPanel lfoPanel;
	private LfoControlPanel lfoControlPanel;

	public LfoWindow() {
		super(Constant.getI18n("lfoWindowTitle"), 300, 200);

	}

	@Override
	public void refreshData() {
		lfoPanel.refreshData();
		lfoControlPanel.refreshData();
		updateUI();
	}

	@Override
	protected void initGUI() throws ParseException {
		this.setLayout(new BorderLayout());

		this.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
		final SourceSelectorToolbar toolBar = SourceSelectorToolbar.getInstance();

		toolBar.addFrame(this);
		lfoPanel = new LfoPanel();
		lfoControlPanel = new LfoControlPanel();

		final JPanel innerPanel = new JPanel();
		final GridBagLayout layout = new GridBagLayout();
		final GridBagConstraints constraints = new GridBagConstraints();
		innerPanel.setLayout(layout);

		constraints.gridwidth = 1;
		constraints.gridheight = 1;
		constraints.ipadx = 0;
		constraints.ipady = 0;
		layout.setConstraints(lfoPanel, constraints);
		layout.setConstraints(lfoControlPanel, constraints);

		innerPanel.add(lfoPanel);
		innerPanel.add(lfoControlPanel);

		this.getContentPane().add(innerPanel, BorderLayout.CENTER);
	}
}
