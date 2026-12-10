package k5keditor.view.preference;

import java.awt.BorderLayout;
import java.text.ParseException;

import javax.swing.JPanel;

import k5keditor.utils.Constant;
import k5keditor.view.K5kInternalFrame;
import k5keditor.view.toolbar.SourceSelectorToolbar;

public class SettingsWindow extends K5kInternalFrame {

	private static final long serialVersionUID = 1L;
	private SettingsPanel settingsPanel;

	public SettingsWindow() {
		super(Constant.getI18n("settingWindowTitle"), 320, 150);

	}

	@Override
	public void refreshData() {
		settingsPanel.refreshData();
		updateUI();

	}

	@Override
	protected void initGUI() throws ParseException {
		this.setLayout(new BorderLayout());

		this.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
		final SourceSelectorToolbar toolBar = SourceSelectorToolbar.getInstance();

		toolBar.addFrame(this);
		settingsPanel = new SettingsPanel();
		final JPanel innerPanel = new JPanel();
		this.getContentPane().add(innerPanel, BorderLayout.CENTER);
		innerPanel.add(settingsPanel);
	}
}
