package k5keditor.view.formantFilter;

import java.text.ParseException;

import javax.swing.JComboBox;
import javax.swing.JTextField;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.utils.Constant;
import k5keditor.view.K5KObjectRetreiver;
import k5keditor.view.K5kPanel;
import k5keditor.view.listener.EditMouseScrollListener;
import k5keditor.view.listener.EmptyStringDataListener;
import k5keditor.view.listener.EmptyValueListener;
import k5keditor.view.listener.ViewMouseMouvementListener;
import k5keditor.view.menu.PopupMenu;
import k5keditor.view.model.StringDataModel;
import k5keditor.view.model.ValueModel;
import xc.widget.Histogram;
import xc.widget.model.GradientPalette;
import xc.widget.model.IntegerModel;

public class FormantBandPanel extends K5kPanel {

	private static final long serialVersionUID = 1L;

	// Objects

	private IntegerModel envViewModel;
	private Histogram envViewHisto;
	private JTextField index;
	private JTextField value;
	private PopupMenu popupMenu;

	private EditMouseScrollListener editScroll;

	private StringDataModel editTypeModel;

	private JComboBox typeEdit;

	private ValueModel depthEditModel;

	private JComboBox typeDepth;

	// indexes

	// init Data
	private static int envSize = 128;
	private static int envMaxvalue = 128;
	private static int lineWidth = 4;
	private static int max128 = 128;
	private static String[] editionList = { "Normal", "Octave", "5th", "Odd", "Even", "Bright", "Dark", "All", "Move Right/Left", "Add Noise",
			"Multiply", "Divide" };

	public FormantBandPanel() {
		super(Constant.getI18n("formantBandTitle"));
	}

	@Override
	protected void initGUI() throws ParseException {

		envViewModel = new IntegerModel(envSize, envMaxvalue);
		final GradientPalette pal = GradientPalette.DEFAULT_GRADIENT;
		envViewHisto = new Histogram(envViewModel, pal, lineWidth, envMaxvalue);
		addHistoComponent(envViewHisto, DEFAULT_COMP_WIDTH, 7);

		// value Index
		addLabel("formantBandIndex", DEFAULT_COMP_WIDTH);
		index = new JTextField("000");
		index.setEditable(false);
		addFinalComponent(index);

		// Value
		addLabel("formantBandValue", DEFAULT_COMP_WIDTH);
		value = new JTextField("000");
		value.setEditable(false);
		addFinalComponent(value);

		// edition Type
		addLabel("formantEditType", DEFAULT_COMP_WIDTH);
		editTypeModel = new StringDataModel(editionList);
		typeEdit = new JComboBox(editTypeModel);
		typeEdit.addMouseWheelListener(new EmptyStringDataListener());
		addFinalComponent(typeEdit);

		// Depth Edit
		addLabel("formantDepthEdit", DEFAULT_COMP_WIDTH);
		depthEditModel = new ValueModel(1, 10);
		typeDepth = new JComboBox(depthEditModel);
		typeDepth.addMouseWheelListener(new EmptyValueListener());
		addFinalComponent(typeDepth);

		// Env view mouse listener
		editScroll = new EditMouseScrollListener(K5KType.FORMANT_BAND, max128, index, value, typeEdit, depthEditModel);
		envViewHisto.addMouseWheelListener(editScroll);
		envViewHisto.addMouseMotionListener(new ViewMouseMouvementListener(K5KType.FORMANT_BAND, index, value, null));

		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(K5KType.FORMANT_BAND);

		popupMenu = new PopupMenu(k5kObject);
		setComponentPopupMenu(envViewHisto, popupMenu);
	}

	@Override
	public void refreshData() {
		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(K5KType.FORMANT_BAND);

		popupMenu.setModel(k5kObject);
		refreshView();
	}

	@Override
	public void refreshView() {
		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(K5KType.FORMANT_BAND);

		for (int i = 0; i < k5kObject.size(); i++) {
			final int nextValue = k5kObject.getData(i);
			if (nextValue != envViewModel.getData(i)) {
				index.setText(Integer.toString(i));
				value.setText(Integer.toString(nextValue));
			}
			envViewModel.setData(i, nextValue);
		}

		updateUI();
	}
}
