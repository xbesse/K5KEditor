package k5keditor.view.toolbar;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.util.HashSet;

import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import javax.swing.JToolBar;

import k5keditor.model.K5KType;
import k5keditor.model.ModelManager;
import k5keditor.model.decorator.Common;
import k5keditor.utils.Constant;
import k5keditor.view.K5kInternalFrame;
import xc.sound.midi.sysexmanager.SysexManager;
import xc.utils.XcLogger;

public final class SourceSelectorToolbar extends JToolBar {

	private static final long serialVersionUID = 1L;
	private int selectedSourceNumber = 0;
	private final K5kRadioSource[] sources = new K5kRadioSource[Common.MAX_SOURCE];
	private final HashSet<K5kInternalFrame> frames = new HashSet<K5kInternalFrame>();

	private static SourceSelectorToolbar toolBar = null;

	private SourceSelectorToolbar() {
		try {
			initGUI();
			refreshData();
		} catch (final ParseException e) {
			XcLogger.fatal(SysexManager.class, e, Constant.getI18n("GUIError"));
		}
		setPreferredSize(new java.awt.Dimension(600, K5kInternalFrame.TOOLBAR_HEIGHT));
		setFloatable(false);
	}

	public final static SourceSelectorToolbar getInstance() {
		if (toolBar == null) {
			toolBar = new SourceSelectorToolbar();
		}

		return toolBar;
	}

	public int getSelectedSourceNumber() {
		return selectedSourceNumber;
	}

	public void addFrame(K5kInternalFrame frame) {
		frames.add(frame);
	}

	public void initializeSelection() {
		selectedSourceNumber = 0;
		sources[selectedSourceNumber].setSelected(true);
	}

	private void initGUI() throws ParseException {
		this.setLayout(new FlowLayout(FlowLayout.LEFT));

		final JLabel name = new JLabel("Source ");
		this.add(name);

		final ButtonGroup group = new ButtonGroup();
		for (int i = 0; i < sources.length; i++) {
			sources[i] = new K5kRadioSource(i);
			this.add(sources[i]);
			sources[i].addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent arg0) {
					selectedSourceNumber = ((K5kRadioSource) arg0.getSource()).getSource();
					for (final K5kInternalFrame frame : frames) {
						frame.refreshData();
					}
				}

			});
			group.add(sources[i]);
		}
		initializeSelection();
	}

	public void refreshData() {
		final Common common = new Common(ModelManager.getInstance().getToneModel().get(K5KType.COMMON));
		final int nbSources = common.getData(Common.SOURCE_INDEX);
		for (int i = 0; i < nbSources; i++) {
			sources[i].setEnabled(true);
		}

		for (int i = nbSources; i < sources.length; i++) {
			sources[i].setEnabled(false);
		}

		updateUI();
	}
}
