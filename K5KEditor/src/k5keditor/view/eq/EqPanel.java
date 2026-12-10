package k5keditor.view.eq;

import java.text.ParseException;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.utils.Constant;
import k5keditor.view.K5KObjectRetreiver;
import k5keditor.view.K5kPanel;
import k5keditor.view.model.ValueModel;
import xc.widget.Histogram;
import xc.widget.model.GradientPalette;
import xc.widget.model.IntegerModel;

public class EqPanel extends K5kPanel {

	private static final long serialVersionUID = 1L;

	// Objects
	private IntegerModel envViewModel;
	private Histogram envViewHisto;

	private ValueModel[] freqModel;

	// indexes

	// init Data
	private static int nbFreq = 7;
	private static int envMaxvalue = 128;
	private static int lineWidth = 20;

	public EqPanel() {
		super(Constant.getI18n("eqPanelTitle"));
	}

	@Override
	protected void initGUI() throws ParseException {

		// Env
		envViewModel = new IntegerModel(nbFreq, 12);
		final GradientPalette pal = GradientPalette.DEFAULT_GRADIENT;
		envViewHisto = new Histogram(envViewModel, pal, lineWidth, envMaxvalue);
		addHistoComponent(envViewHisto, DEFAULT_COMP_WIDTH, 7);

		freqModel = new ValueModel[nbFreq];

		// Freq1
		for (int i = 0; i < nbFreq; i++) {
			addLabel("eqFreq" + i, DEFAULT_COMP_WIDTH);
			freqModel[i] = new ValueModel(DEPTH_6_LOW, DEPTH_6_HIGH);
			addFinalComponent(getComponentAndUpdateView(freqModel[i], i, K5KType.EQ, DEPTH_64_DELTA));
		}
	}

	@Override
	public void refreshData() {
		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(K5KType.EQ);

		// Freq1
		for (int i = 0; i < nbFreq; i++) {
			freqModel[i].setSelectedItem(k5kObject.getData(i) - DEPTH_64_DELTA);
		}

		refreshView();
	}

	@Override
	public void refreshView() {

		for (int i = 0; i < nbFreq; i++) {
			envViewModel.setData(i, (Integer) freqModel[i].getSelectedItem() + 6);
		}

		updateUI();
	}
}
