package k5keditor.view.menu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JInternalFrame;

import k5keditor.model.ModelManager;
import k5keditor.view.K5kInternalFrame;
import k5keditor.view.MainWindow;
import k5keditor.view.toolbar.SourceSelectorToolbar;

public class NewToneListener implements ActionListener {

	@Override
	public void actionPerformed(ActionEvent evt) {

		ModelManager.getInstance().newToneModel();

		SourceSelectorToolbar.getInstance().initializeSelection();
		SourceSelectorToolbar.getInstance().refreshData();

		for (final JInternalFrame frame : MainWindow.desktopPane.getAllFrames()) {
			((K5kInternalFrame) frame).refreshData();
		}
	}
}
