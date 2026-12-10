package k5keditor.view.listener;

import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;

import javax.swing.JComponent;
import javax.swing.JTextField;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.view.K5KObjectRetreiver;
import k5keditor.view.K5kPanel;
import xc.widget.Histogram;

public class ViewMouseScrollListener implements MouseWheelListener {

	private final K5KType type;
	private final int maxValue;
	private final JTextField indexView;
	private final JTextField valueView;

	public ViewMouseScrollListener(final K5KType type, final int maxValue, final JTextField indexView, final JTextField valueView) {
		this.type = type;
		this.maxValue = maxValue;
		this.indexView = indexView;
		this.valueView = valueView;
	}

	@Override
	public void mouseWheelMoved(MouseWheelEvent e) {
		if (e.getScrollType() == MouseWheelEvent.WHEEL_UNIT_SCROLL) {
			final Histogram histo = (Histogram) e.getSource();
			final int lineIdx = e.getX() / histo.getLineWidth();

			final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(type);

			final int currentValue = k5kObject.getData(lineIdx);
			int nextValue;
			if (e.getWheelRotation() > 0) {
				nextValue = currentValue - 1;
			} else {
				nextValue = currentValue + 1;
			}

			if (nextValue >= 0 && nextValue < maxValue) {
				k5kObject.setData(lineIdx, nextValue);

				final JComponent comp = (JComponent) e.getSource();
				final K5kPanel panel = (K5kPanel) comp.getParent();
				panel.refreshView();
				histo.updateUI();
			}
			indexView.setText(Integer.toString(lineIdx));
			valueView.setText(Integer.toString(k5kObject.getData(lineIdx)));
		}
	}
}
