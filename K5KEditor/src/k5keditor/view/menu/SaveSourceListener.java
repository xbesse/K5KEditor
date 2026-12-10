package k5keditor.view.menu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.plaf.basic.BasicFileChooserUI;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.model.ModelManager;
import k5keditor.utils.Constant;
import k5keditor.view.MainWindow;
import k5keditor.view.toolbar.SourceSelectorToolbar;
import xc.utils.XcLogger;

public class SaveSourceListener implements ActionListener {

	@Override
	public void actionPerformed(ActionEvent evt) {
		final JFileChooser chooser = new JFileChooser(Constant.getLastDirectory());
		final FileNameExtensionFilter filter = new FileNameExtensionFilter(Constant.getI18n("FileFilter"), "K5K");
		chooser.setFileFilter(filter);
		new BasicFileChooserUI(chooser);

		final int returnVal = chooser.showOpenDialog(null);
		if (returnVal == JFileChooser.APPROVE_OPTION) {
			Constant.setLastDirectory(chooser.getSelectedFile());
			final AbstractK5KObject toneModel = ModelManager.getInstance().getToneModel();
			final AbstractK5KObject object = toneModel.get(K5KType.SOURCES[SourceSelectorToolbar.getInstance().getSelectedSourceNumber()]);
			try {
				ModelManager.getInstance().save(object, chooser.getSelectedFile());
			} catch (final IOException e) {
				JOptionPane.showMessageDialog(null, e.getMessage(), Constant.getI18n("FileSaveException"), JOptionPane.ERROR_MESSAGE);
				XcLogger.error(MainWindow.class, e, Constant.getI18n("FileSaveException"));
			}
		}
	}
}
