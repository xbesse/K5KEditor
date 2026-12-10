package k5keditor.view.harmonic;

import java.text.ParseException;

import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JTextField;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.utils.Constant;
import k5keditor.view.K5KObjectRetreiver;
import k5keditor.view.K5kPanel;
import k5keditor.view.MainWindow;
import k5keditor.view.listener.EditMouseScrollListener;
import k5keditor.view.listener.EmptyStringDataListener;
import k5keditor.view.listener.EmptyValueListener;
import k5keditor.view.listener.ViewMouseMouvementListener;
import k5keditor.view.menu.harmonicPopupMenu;
import k5keditor.view.model.StringDataModel;
import k5keditor.view.model.ValueModel;
import xc.widget.Histogram;
import xc.widget.model.GradientPalette;
import xc.widget.model.IntegerModel;

public class HarmonicViewPanel extends K5kPanel {

	private static final long serialVersionUID = 1L;

	// Objects

	private IntegerModel[] rateModels;
	private IntegerModel[] levelModels;
	private Histogram[] histograms;
	private Histogram softViewHisto;
	private IntegerModel softViewModel;
	private IntegerModel loudViewModel;
	private Histogram loudViewHisto;
	private JTextField index;
	private JTextField value;
	private harmonicPopupMenu[] popupMenus;
	private IntegerModel editViewModel;
	private Histogram editViewHisto;
	private EditMouseScrollListener editScroll;
	private ViewMouseMouvementListener editMouseMvmt;
	private StringDataModel editTypeModel;
	private JComboBox typeEdit;
	private JComboBox typeDepth;
	private ValueModel depthEditModel;
	private JTextField loop;

	// indexes

	// init Data
	private static int rateLevelNumber = 4;
	private static int histogramNumber = 8;
	private static int max128 = 128;
	private static int max64 = 64;
	private static int histoSize = 64;
	private static int editLineWidth = 3;
	private static int editViewMaxValue = 256;
	private static int popupMenuNb = 10;
	private static int softIndex = 8;
	private static int loudIndex = 9;
	private K5KType editedType;

	private static String[] editionList = { "Normal", "Octave", "5th", "Odd", "Even", "Bright", "Dark", "All", "Move Right/Left", "Add Noise",
			"Multiply", "Divide", "Loop Off", "Loop 1", "Loop 2" };

	public HarmonicViewPanel() {
		super(Constant.getI18n("harmonicViewPanelTitle"));
	}

	@Override
	protected void initGUI() throws ParseException {
		popupMenus = new harmonicPopupMenu[popupMenuNb];
		editedType = K5KType.SOFT;

		// value Index
		addLabel("formantBandIndex", 3);
		index = new JTextField("000");
		index.setEditable(false);
		addInnerComponent(index);

		// edition Type
		addLabel("harmEditType", DEFAULT_COMP_WIDTH);
		editTypeModel = new StringDataModel(editionList);
		typeEdit = new JComboBox(editTypeModel);
		typeEdit.addMouseWheelListener(new EmptyStringDataListener());
		addFinalComponent(typeEdit);

		// Value
		addLabel("formantBandValue", DEFAULT_COMP_WIDTH);
		value = new JTextField("000");
		value.setEditable(false);
		addInnerComponent(value);

		// Loop
		addLabel("harmLoop", DEFAULT_COMP_WIDTH);
		loop = new JTextField("OFF");
		loop.setEditable(false);
		addInnerComponent(loop);

		// Depth Edit
		addLabel("formantDepthEdit", DEFAULT_COMP_WIDTH);
		depthEditModel = new ValueModel(1, 10);
		typeDepth = new JComboBox(depthEditModel);
		typeDepth.addMouseWheelListener(new EmptyValueListener());
		addFinalComponent(typeDepth);

		// edit View
		addLabel("harmEdit", 4);

		rateModels = new IntegerModel[rateLevelNumber];
		levelModels = new IntegerModel[rateLevelNumber];
		histograms = new Histogram[histogramNumber];

		addLabel("harmSoft", DEFAULT_COMP_WIDTH);
		addLabel("harmRate0", DEFAULT_COMP_WIDTH);
		addLabel("harmRate1", DEFAULT_COMP_WIDTH);
		addLabel("harmRate2", DEFAULT_COMP_WIDTH);
		addFinalLabel("harmRate3");

		// Edit View
		editViewModel = new IntegerModel(histoSize, max128);
		final GradientPalette pal = GradientPalette.DEFAULT_GRADIENT;
		editViewHisto = new Histogram(editViewModel, pal, editLineWidth, editViewMaxValue);
		addHistoComponent(editViewHisto, 4, 5);

		// Edit View Mouse management
		editScroll = new EditMouseScrollListener(editedType, max128, index, value, typeEdit, depthEditModel);
		editViewHisto.addMouseWheelListener(editScroll);
		editMouseMvmt = new ViewMouseMouvementListener(editedType, index, value, loop);
		editViewHisto.addMouseMotionListener(editMouseMvmt);
		editViewHisto.addMouseListener(new MouseClicEdit());

		// Soft View
		softViewModel = new IntegerModel(histoSize, max128);
		softViewHisto = new Histogram(softViewModel, pal, Histogram.DEFAULT_LINE_WIDTH, max128);
		softViewHisto.addMouseListener(new MouseClic(K5KType.SOFT));
		addInnerComponent(softViewHisto);

		AbstractK5KObject popObject = null;

		for (int i = 0; i < rateLevelNumber; i++) {
			rateModels[i] = new IntegerModel(histoSize, max128);
			levelModels[i] = new IntegerModel(histoSize, max64);
			histograms[i] = new Histogram(rateModels[i], pal, Histogram.DEFAULT_LINE_WIDTH, max128);
			popObject = K5KObjectRetreiver.getModel(K5KType.RATES[i]);
			popupMenus[i] = new harmonicPopupMenu(popObject);
			setComponentPopupMenu(histograms[i], popupMenus[i]);
			histograms[i].addMouseListener(new MouseClic(K5KType.RATES[i]));

			histograms[i + rateLevelNumber] = new Histogram(levelModels[i], pal, Histogram.DEFAULT_LINE_WIDTH, max128);
			histograms[i + rateLevelNumber].addMouseListener(new MouseClic(K5KType.LEVELS[i]));
			popObject = K5KObjectRetreiver.getModel(K5KType.LEVELS[i]);
			popupMenus[i + rateLevelNumber] = new harmonicPopupMenu(popObject);
			setComponentPopupMenu(histograms[i + rateLevelNumber], popupMenus[i + rateLevelNumber]);
		}

		addInnerComponent(histograms[0]);
		addInnerComponent(histograms[1]);
		addInnerComponent(histograms[2]);
		addFinalComponent(histograms[3]);

		// Loud
		addLabel("harmLoud", DEFAULT_COMP_WIDTH);
		addLabel("harmLevel0", DEFAULT_COMP_WIDTH);
		addLabel("harmLevel1", DEFAULT_COMP_WIDTH);
		addLabel("harmLevel2", DEFAULT_COMP_WIDTH);
		addFinalLabel("harmLevel3");

		// Loud View
		loudViewModel = new IntegerModel(histoSize, max128);
		loudViewHisto = new Histogram(loudViewModel, pal, Histogram.DEFAULT_LINE_WIDTH, max128);
		loudViewHisto.addMouseListener(new MouseClic(K5KType.LOUD));
		addHistoComponent(loudViewHisto, DEFAULT_COMP_WIDTH, 2);

		addInnerComponent(histograms[4]);
		addInnerComponent(histograms[5]);
		addInnerComponent(histograms[6]);
		addFinalComponent(histograms[7]);

		popObject = K5KObjectRetreiver.getModel(K5KType.SOFT);
		popupMenus[softIndex] = new harmonicPopupMenu(popObject);
		setComponentPopupMenu(softViewHisto, popupMenus[softIndex]);

		popObject = K5KObjectRetreiver.getModel(K5KType.LOUD);
		popupMenus[loudIndex] = new harmonicPopupMenu(popObject);
		setComponentPopupMenu(loudViewHisto, popupMenus[loudIndex]);
	}

	@Override
	public void refreshData() {
		AbstractK5KObject k5kObject = null;
		for (int i = 0; i < K5KType.RATES.length; i++) {
			k5kObject = K5KObjectRetreiver.getModel(K5KType.RATES[i]);
			popupMenus[i].setModel(k5kObject);
			k5kObject = K5KObjectRetreiver.getModel(K5KType.LEVELS[i]);
			popupMenus[i + rateLevelNumber].setModel(k5kObject);
		}

		k5kObject = K5KObjectRetreiver.getModel(K5KType.SOFT);
		popupMenus[softIndex].setModel(k5kObject);

		k5kObject = K5KObjectRetreiver.getModel(K5KType.LOUD);
		popupMenus[loudIndex].setModel(k5kObject);

		refreshView();
	}

	@Override
	public void refreshView() {
		if (editedType.getType() == K5KType.LEVEL) {
			editViewModel.setMaxDataValue(max64);
			editScroll.setmaxValue(max64);
		} else {
			editViewModel.setMaxDataValue(max128);
			editScroll.setmaxValue(max128);
		}

		editMouseMvmt.setType(editedType);
		editScroll.setType(editedType);

		final AbstractK5KObject editedObject = K5KObjectRetreiver.getModel(editedType);
		for (int i = 0; i < editedObject.size(); i++) {
			editViewModel.setData(i, editedObject.getData(i));
		}

		final AbstractK5KObject sofObject = K5KObjectRetreiver.getModel(K5KType.SOFT);
		for (int i = 0; i < sofObject.size(); i++) {
			softViewModel.setData(i, sofObject.getData(i));
		}

		final AbstractK5KObject loudObject = K5KObjectRetreiver.getModel(K5KType.LOUD);
		for (int i = 0; i < loudObject.size(); i++) {
			loudViewModel.setData(i, loudObject.getData(i));
		}

		for (int i = 0; i < rateLevelNumber; i++) {
			final AbstractK5KObject rateObject = K5KObjectRetreiver.getModel(K5KType.RATES[i]);
			for (int j = 0; j < rateObject.size(); j++) {
				rateModels[i].setData(j, rateObject.getData(j));
			}
			final AbstractK5KObject levelObject = K5KObjectRetreiver.getModel(K5KType.LEVELS[i]);
			for (int j = 0; j < levelObject.size(); j++) {
				levelModels[i].setData(j, levelObject.getData(j));
			}
		}

		updateUI();
	}

	private class MouseClic extends java.awt.event.MouseAdapter {

		private final K5KType type;

		public MouseClic(final K5KType type) {
			this.type = type;
		}

		@Override
		public void mousePressed(java.awt.event.MouseEvent e) {
			if (!e.isPopupTrigger()) {
				editedType = type;
				refreshView();
			}
		}

		@Override
		public void mouseReleased(java.awt.event.MouseEvent e) {
			if (!e.isPopupTrigger()) {
				editedType = type;
				refreshView();
			}
		}
	}

	private class MouseClicEdit extends java.awt.event.MouseAdapter {

		@Override
		public void mousePressed(java.awt.event.MouseEvent e) {
			clic(e);
		}

		@Override
		public void mouseReleased(java.awt.event.MouseEvent e) {
			clic(e);
		}

		private void clic(java.awt.event.MouseEvent e) {
			if (!e.isPopupTrigger()) {
				final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(editedType);

				final Histogram histo = (Histogram) e.getSource();
				int max;
				if (editedType.getType() == K5KType.LEVEL) {
					max = histo.getHeight() / max64;
				} else {
					max = histo.getHeight() / max128;
				}

				final int lineVal = (histo.getHeight() - e.getY()) / max;

				final int lineIdx = e.getX() / histo.getLineWidth();

				k5kObject.setData(lineIdx, lineVal);
				refreshView();

				for (final JInternalFrame frame : MainWindow.desktopPane.getAllFrames()) {
					if (frame.getTitle().equalsIgnoreCase(Constant.getI18n("HarmonicWindowTitle"))) {
						((HarmonicWindow) frame).getSpectro().refreshData();
					}
				}
			}
		}
	}

}
