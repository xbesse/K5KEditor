package k5keditor.view.menu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JInternalFrame;
import javax.swing.JOptionPane;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KObjectException;
import k5keditor.model.K5KType;
import k5keditor.model.ModelManager;
import k5keditor.utils.Constant;
import k5keditor.view.K5kInternalFrame;
import k5keditor.view.MainWindow;
import k5keditor.view.toolbar.SourceSelectorToolbar;

public class PasteSourceListener implements ActionListener {

	@Override
	public void actionPerformed(ActionEvent evt) {
		final AbstractK5KObject toneModel = ModelManager.getInstance().getToneModel();
		final AbstractK5KObject object = toneModel.get(K5KType.SOURCES[SourceSelectorToolbar.getInstance().getSelectedSourceNumber()]);

		try {
			ModelManager.getInstance().pasteTo(object);
		} catch (final K5KObjectException e1) {
			JOptionPane.showMessageDialog(null, e1.getMessage(), Constant.getI18n("popupPasteError"), JOptionPane.ERROR_MESSAGE);
		}

		SourceSelectorToolbar.getInstance().refreshData();

		for (final JInternalFrame frame : MainWindow.desktopPane.getAllFrames()) {
			((K5kInternalFrame) frame).refreshData();
		}
	}
}
