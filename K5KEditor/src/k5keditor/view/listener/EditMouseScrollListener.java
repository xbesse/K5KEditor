package k5keditor.view.listener;

import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;

import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JInternalFrame;
import javax.swing.JTextField;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.model.decorator.EnumLoop;
import k5keditor.model.decorator.Loops;
import k5keditor.model.decorator.Series;
import k5keditor.utils.Constant;
import k5keditor.view.K5KObjectRetreiver;
import k5keditor.view.K5kPanel;
import k5keditor.view.MainWindow;
import k5keditor.view.harmonic.HarmonicWindow;
import k5keditor.view.model.ValueModel;
import xc.widget.Histogram;

public class EditMouseScrollListener implements MouseWheelListener {

	private K5KType type;
	private int maxValue;
	private final JTextField indexView;
	private final JTextField valueView;
	private int offset;
	private AbstractK5KObject object;
	private final ValueModel depthEditModel;
	private final JComboBox typeEdit;
	private final int NORMAL = 0;
	private final int OCTAVE = 1;
	private final int THE5 = 2;
	private final int ODD = 3;
	private final int EVEN = 4;
	private final int BRIGHT = 5;
	private final int DARK = 6;
	private final int ALL = 7;
	private final int MOVE_RIGHT = 8;
	private final int ADD_NOISE = 9;
	private final int MULTIPLY = 10;
	private final int DIVIDE = 11;
	private final int LOOP_OFF = 12;
	private final int LOOP_1 = 13;
	private final int LOOP_2 = 14;
	

	public EditMouseScrollListener(final K5KType type, final int maxValue, final JTextField indexView, final JTextField valueView,
			final JComboBox typeEdit, final ValueModel depthEditModel) {
		this.type = type;
		this.maxValue = maxValue;
		this.indexView = indexView;
		this.valueView = valueView;
		this.depthEditModel = depthEditModel;
		this.typeEdit = typeEdit;
	}

	@Override
	public void mouseWheelMoved(MouseWheelEvent e) {
		if (e.getScrollType() == MouseWheelEvent.WHEEL_UNIT_SCROLL) {
			object = K5KObjectRetreiver.getModel(type);

			if (e.getWheelRotation() > 0) {
				offset = -(Integer) depthEditModel.getSelectedItem();
			} else {
				offset = (Integer) depthEditModel.getSelectedItem();
			}

			switch (typeEdit.getSelectedIndex()) {
			case NORMAL:
				largeNormalEdit(e);
				break;
			case OCTAVE:
				octaveEdit(e);
				break;
			case THE5:
				th5Edit(e);
				break;
			case ODD:
				oddEdit(e);
				break;
			case EVEN:
				evenEdit(e);
				break;
			case BRIGHT:
				brightEdit(e);
				break;
			case DARK:
				darkEdit(e);
				break;
			case MOVE_RIGHT:
				moveRightEdit(e);
				break;
			case ADD_NOISE:
				addNoiseEdit(e);
				break;
			case ALL:
				allEdit(e);
				break;
			case MULTIPLY:
				multiplyEdit(e);
				break;
			case DIVIDE:
				divideEdit(e);
				break;
			case LOOP_OFF:
				LoopEdit(e, EnumLoop.OFF);
				break;
			case LOOP_1:
				LoopEdit(e, EnumLoop.LOOP1);
				break;
			case LOOP_2:
				LoopEdit(e, EnumLoop.LOOP2);
				break;
			default:
				normalEdit(e);
			}
		}

		if (type != K5KType.FORMANT_BAND) {
			for (final JInternalFrame frame : MainWindow.desktopPane.getAllFrames()) {
				if (frame.getTitle().equalsIgnoreCase(Constant.getI18n("HarmonicWindowTitle"))) {
					((HarmonicWindow) frame).getSpectro().refreshData();
				}
			}
		}

	}

	private void normalEdit(MouseWheelEvent e) {
		final Histogram histo = (Histogram) e.getSource();
		final int lineIdx = e.getX() / histo.getLineWidth();

		final int currentValue = object.getData(lineIdx);
		final int nextValue = currentValue + offset;

		if (nextValue >= 0 && nextValue < maxValue) {
			object.setData(lineIdx, nextValue);

			updateHisto(e);
		}

		indexView.setText(Integer.toString(lineIdx));
		valueView.setText(Integer.toString(object.getData(lineIdx)));
	}

	private void largeNormalEdit(MouseWheelEvent e) {
		final Histogram histo = (Histogram) e.getSource();
		final int lineIdx = e.getX() / histo.getLineWidth();

		final int currentValue = object.getData(lineIdx);
		final int nextValue = currentValue + offset;

		if (nextValue >= 0 && nextValue < maxValue) {
			final Series series = new Series(object);
			series.setLargeValue(lineIdx, offset);
			updateHisto(e);
		}

		indexView.setText(Integer.toString(lineIdx));
		valueView.setText(Integer.toString(object.getData(lineIdx)));
	}

	private void octaveEdit(MouseWheelEvent e) {
		final Series series = new Series(object);
		series.setOctave(offset);
		updateHisto(e);
	}

	private void th5Edit(MouseWheelEvent e) {
		final Series series = new Series(object);
		series.set5th(offset);
		updateHisto(e);
	}

	private void oddEdit(MouseWheelEvent e) {
		final Series series = new Series(object);
		series.setOdd(offset);
		updateHisto(e);
	}

	private void evenEdit(MouseWheelEvent e) {
		final Series series = new Series(object);
		series.setEven(offset);
		updateHisto(e);
	}

	private void brightEdit(MouseWheelEvent e) {
		final Series series = new Series(object);
		series.setBright(offset);
		updateHisto(e);
	}

	private void darkEdit(MouseWheelEvent e) {
		final Series series = new Series(object);
		series.setDark(offset);
		updateHisto(e);
	}

	private void moveRightEdit(MouseWheelEvent e) {
		final Series series = new Series(object);
		series.moveRight(offset);
		updateHisto(e);
	}

	private void addNoiseEdit(MouseWheelEvent e) {
		final Series series = new Series(object);
		series.addNoise(offset);
		updateHisto(e);
	}

	private void allEdit(MouseWheelEvent e) {
		final Series series = new Series(object);
		series.setAll(offset);
		updateHisto(e);
	}

	private void multiplyEdit(MouseWheelEvent e) {
		final Series series = new Series(object);
		series.multiply(offset);
		updateHisto(e);
	}

	private void divideEdit(MouseWheelEvent e) {
		final Series series = new Series(object);
		series.divide(offset);
		updateHisto(e);
	}

	private void LoopEdit(MouseWheelEvent e, EnumLoop loopType) {
		AbstractK5KObject object = K5KObjectRetreiver.getModel(K5KType.LOOP);
		Loops loop = new Loops(object);

		final Histogram histo = (Histogram) e.getSource();
		final int lineIdx = e.getX() / histo.getLineWidth();
		
		int start = lineIdx-offset;
		if( start < 0 ) {
			start = 0;
		}
		
		int end = lineIdx+offset;
		if( end > 64 ) {
			end = 64;
		}
		
		for( int i = start; i < end; i++  ) {
			loop.setData(i, loopType);
		}
		
		updateHisto(e);
	}
	
	private void updateHisto(MouseWheelEvent e) {
		final Histogram histo = (Histogram) e.getSource();
		final JComponent comp = (JComponent) e.getSource();
		final K5kPanel panel = (K5kPanel) comp.getParent();
		panel.refreshView();
		histo.updateUI();
	}

	public void setType(final K5KType type) {
		this.type = type;
	}

	public void setmaxValue(final int max) {
		maxValue = max;
	}
}
