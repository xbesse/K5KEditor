package k5keditor.view.toolbar;

import java.text.ParseException;

import javax.swing.JTextField;
import javax.swing.JToolBar;

import k5keditor.utils.Constant;
import k5keditor.view.K5kInternalFrame;
import xc.sound.midi.sysexmanager.SysexBufferEvent;
import xc.sound.midi.sysexmanager.SysexBufferListener;
import xc.sound.midi.sysexmanager.SysexManager;
import xc.utils.XcLogger;

public final class Infobar extends JToolBar {

	private static final long serialVersionUID = 1L;
	private JTextField bufferTextField;

	private static Infobar toolBar = null;

	private Infobar() {
		try {
			initGUI();
			refreshData();
		} catch (final ParseException e) {
			XcLogger.fatal(SysexManager.class, e, Constant.getI18n("GUIError"));
		}
		setPreferredSize(new java.awt.Dimension(600, K5kInternalFrame.TOOLBAR_HEIGHT));
		setFloatable(false);
	}

	public final static Infobar getInstance() {
		if (toolBar == null) {
			toolBar = new Infobar();
		}

		return toolBar;
	}

	private void initGUI() throws ParseException {

		bufferTextField = new JTextField();
		SysexManager.getInstance().addSysexBufferListener(new BufferStatusListener());
		add(bufferTextField);
		bufferTextField.setText("0");
		bufferTextField.setEditable(false);
	}

	public void refreshData() {

		updateUI();
	}

	class BufferStatusListener implements SysexBufferListener {

		@Override
		public void bufferStatusChanged(final SysexBufferEvent evt) {
			bufferTextField.setText(evt.getBufferStatus() + " " + Constant.getI18n("infoByteRemaining"));
		}
	}
}
