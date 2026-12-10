package k5keditor.view.dco;

import java.awt.BorderLayout;
import java.text.ParseException;

import javax.swing.JPanel;

import k5keditor.utils.Constant;
import k5keditor.view.K5kInternalFrame;
import k5keditor.view.toolbar.SourceSelectorToolbar;

public class DcoWindow extends K5kInternalFrame {

	private static final long serialVersionUID = 1L;
	private DcoPanel dcoPanel;

	public DcoWindow() {
		super(Constant.getI18n("dcoWindowTitle"), 320, 450);

	}

	@Override
	public void refreshData() {
		dcoPanel.refreshData();
		updateUI();

	}

	@Override
	protected void initGUI() throws ParseException {
		this.setLayout(new BorderLayout());

		this.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
		final SourceSelectorToolbar toolBar = SourceSelectorToolbar.getInstance();
		// this.getContentPane().add(toolBar, BorderLayout.NORTH);

		toolBar.addFrame(this);
		dcoPanel = new DcoPanel();
		final JPanel innerPanel = new JPanel();
		this.getContentPane().add(innerPanel, BorderLayout.CENTER);
		innerPanel.add(dcoPanel);
	}
}
