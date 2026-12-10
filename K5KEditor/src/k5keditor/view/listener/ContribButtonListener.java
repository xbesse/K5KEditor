package k5keditor.view.listener;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JInternalFrame;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.utils.K5KUtil;
import k5keditor.view.DataCalculator;
import k5keditor.view.K5KObjectRetreiver;
import k5keditor.view.K5kInternalFrame;
import k5keditor.view.MainWindow;

public final class ContribButtonListener implements ActionListener {

	private final K5KType type;
	private final DataCalculator calc;

	public ContribButtonListener(K5KType type, DataCalculator calc) {
		this.type = type;
		this.calc = calc;
	}

	@Override
	public void actionPerformed(ActionEvent arg0) {
		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(type);		
		K5KUtil.applyHarmonics(calc.getHarmonics(), k5kObject);
		
		for (final JInternalFrame frame : MainWindow.desktopPane.getAllFrames()) {
			((K5kInternalFrame) frame).refreshData();
		}
	}
}
