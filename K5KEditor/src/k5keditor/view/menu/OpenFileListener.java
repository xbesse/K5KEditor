package k5keditor.view.menu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

import javax.swing.JFileChooser;
import javax.swing.JInternalFrame;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.plaf.basic.BasicFileChooserUI;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.ModelManager;
import k5keditor.utils.Constant;
import k5keditor.view.K5kInternalFrame;
import k5keditor.view.MainWindow;
import k5keditor.view.toolbar.SourceSelectorToolbar;
import xc.utils.XcLogger;

public class OpenFileListener implements ActionListener {

	AbstractK5KObject object;

	public OpenFileListener(final AbstractK5KObject object) {
		this.object = object;
	}

	@Override
	public void actionPerformed(ActionEvent evt) {
		final JFileChooser chooser = new JFileChooser(Constant.getLastDirectory());
		final FileNameExtensionFilter filter = new FileNameExtensionFilter(Constant.getI18n("FileFilter"), "K5K", "k5k", "wav");
		chooser.setFileFilter(filter);
		new BasicFileChooserUI(chooser);

		final int returnVal = chooser.showOpenDialog(null);
		if (returnVal == JFileChooser.APPROVE_OPTION) {
			Constant.setLastDirectory(chooser.getSelectedFile());
			try {
				ModelManager.getInstance().load(object, chooser.getSelectedFile());
			} catch (final IOException e) {
				XcLogger.error(MainWindow.class, e, Constant.getI18n("FileOpenException"));
				JOptionPane.showMessageDialog(null, e.getMessage(), Constant.getI18n("FileOpenException"), JOptionPane.ERROR_MESSAGE);
			}

			SourceSelectorToolbar.getInstance().initializeSelection();
			SourceSelectorToolbar.getInstance().refreshData();

			for (final JInternalFrame frame : MainWindow.desktopPane.getAllFrames()) {
				((K5kInternalFrame) frame).refreshData();
			}
		}
	}
}
