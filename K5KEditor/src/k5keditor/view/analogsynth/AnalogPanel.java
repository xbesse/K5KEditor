package k5keditor.view.analogsynth;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.text.ParseException;

import javax.swing.ComboBoxModel;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.model.ModelManager;
import k5keditor.model.decorator.EnumLoop;
import k5keditor.model.decorator.Series;
import k5keditor.utils.Constant;
import k5keditor.view.K5KObjectRetreiver;
import k5keditor.view.K5kInternalFrame;
import k5keditor.view.K5kPanel;
import k5keditor.view.MainWindow;
import k5keditor.view.model.ValueModel;
import k5keditor.view.toolbar.SourceSelectorToolbar;
import xc.utils.XcLogger;

public class AnalogPanel extends K5kPanel {

	private static final long serialVersionUID = 1L;

	// Objects
	private ComboBoxModel waveformModel;
	private ValueModel stabilityModel;
	private JComboBox stabilityEdit;

	// indexes

	// init Data
	private static String[] WAVEFORMS = Constant.getAnalogWaveformList();

	public AnalogPanel() {
		super(Constant.getI18n("analogPanelTitle"));
	}

	@Override
	protected void initGUI() throws ParseException {
		// Osc Waveform
		addLabel("analogWaveform", DEFAULT_COMP_WIDTH);
		waveformModel = new DefaultComboBoxModel(WAVEFORMS);
		final JComboBox waveformEdit = new JComboBox(waveformModel);
		waveformEdit.addActionListener(new WaveformListener(K5KType.SOFT));
		addFinalComponent(waveformEdit);

		addLabel("analogOscStability", DEFAULT_COMP_WIDTH);
		stabilityModel = new ValueModel(1, 10);
		stabilityEdit = new JComboBox(stabilityModel);
		stabilityEdit.addActionListener(new StabilityListener());
		addFinalComponent(stabilityEdit);

	}

	@Override
	public void refreshData() {
		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(K5KType.LOOP);

		for (int i = 0; i < k5kObject.size(); i++) {
			k5kObject.setData(i, EnumLoop.LOOP2.getValue());
		}

		refreshView();
	}

	@Override
	public void refreshView() {

		updateUI();
	}

	public class WaveformListener implements ActionListener {

		private final K5KType type;

		WaveformListener(K5KType type) {
			this.type = type;
		}

		@Override
		public void actionPerformed(ActionEvent evt) {
			final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(type);

			try {
				ModelManager.getInstance().load(k5kObject, new File(Constant.ANALOG_WAVEFORM_DIR + "/" + waveformModel.getSelectedItem()));
			} catch (final IOException e) {
				XcLogger.error(MainWindow.class, e, Constant.getI18n("FileOpenException"));
			}

			SourceSelectorToolbar.getInstance().refreshData();

			for (final JInternalFrame frame : MainWindow.desktopPane.getAllFrames()) {
				((K5kInternalFrame) frame).refreshData();
			}
		}
	}

	public class StabilityListener implements ActionListener {
		AbstractK5KObject k5kObject;
		Series series;

		@Override
		public void actionPerformed(ActionEvent e) {
			final int start = 1;
			final int end = 4;

			for (int i = start; i < end; i++) {
				setStability(K5KType.RATES[i]);
				setStability(K5KType.LEVELS[i]);
			}

			SourceSelectorToolbar.getInstance().refreshData();

			for (final JInternalFrame frame : MainWindow.desktopPane.getAllFrames()) {
				((K5kInternalFrame) frame).refreshData();
			}
		}

		private void setStability(final K5KType type) {
			final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(type);
			series = new Series(k5kObject);

			final int size = k5kObject.size();
			for (int id = 0; id < size; id++) {
				series.setData(id, series.getMaxValue());
				series.addNoise((Integer) stabilityModel.getSelectedItem());
			}
		}

	}

}
