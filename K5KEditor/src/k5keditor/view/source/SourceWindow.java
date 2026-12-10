package k5keditor.view.source;

import java.awt.BorderLayout;
import java.text.ParseException;

import javax.swing.JPanel;

import k5keditor.utils.Constant;
import k5keditor.view.K5kInternalFrame;
import k5keditor.view.toolbar.SourceSelectorToolbar;

public class SourceWindow extends K5kInternalFrame {

	private static final long serialVersionUID = 1L;
	private ControlPanel controlPanel;

	public SourceWindow() {
		super(Constant.getI18n("sourceWindowTitle"), 350, 600);

	}

	@Override
	public void refreshData() {
		controlPanel.refreshData();
		updateUI();

	}

	@Override
	protected void initGUI() throws ParseException {
		this.setLayout(new BorderLayout());

		this.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
		final SourceSelectorToolbar toolBar = SourceSelectorToolbar.getInstance();

		toolBar.addFrame(this);
		controlPanel = new ControlPanel();
		final JPanel innerPanel = new JPanel();
		this.getContentPane().add(innerPanel, BorderLayout.CENTER);
		innerPanel.add(controlPanel);
	}
}
