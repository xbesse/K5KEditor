package k5keditor.view.contrib.leiter;

import java.text.ParseException;

import javax.swing.JButton;

import k5keditor.model.K5KType;
import k5keditor.utils.Constant;
import k5keditor.view.K5kPanel;
import k5keditor.view.listener.ContribButtonListener;
import k5keditor.view.model.ValueModel;
import xc.widget.Histogram;
import xc.widget.model.GradientPalette;
import xc.widget.model.IntegerModel;

public class LeiterPanel extends K5kPanel {

	private static final long serialVersionUID = 1L;

	// Objects
	private ValueModel aModel;
	private ValueModel bModel;
	private ValueModel cModel;
	private ValueModel dModel;
	private ValueModel eModel;
	private ValueModel xModel;
	private ValueModel yModel;
	private IntegerModel editViewModel;
	private Histogram editViewHisto;
	private OscCalculator calc;

	// indexes

	// init Data
	private static int max128 = 128;
	private static int histoSize = 64;
	private static int editLineWidth = 3;
	private static int editViewMaxValue = 128;

	public LeiterPanel() {
		super(Constant.getI18n("leiterPanelTitle"));
	}

	@Override
	protected void initGUI() throws ParseException {

		calc = new OscCalculator();

		editViewModel = new IntegerModel(histoSize, max128);
		final GradientPalette pal = GradientPalette.DEFAULT_GRADIENT;
		editViewHisto = new Histogram(editViewModel, pal, editLineWidth, editViewMaxValue);
		addHistoComponent(editViewHisto, DEFAULT_COMP_WIDTH, 14);

		addLabel("leiterParama", DEFAULT_COMP_WIDTH);
		aModel = new ValueModel(0, 100);
		addFinalComponent(getContribComponent(aModel));

		addLabel("leiterParamb", DEFAULT_COMP_WIDTH);
		bModel = new ValueModel(0, 100);
		addFinalComponent(getContribComponent(bModel));

		addLabel("leiterParamc", DEFAULT_COMP_WIDTH);
		cModel = new ValueModel(0, 100);
		addFinalComponent(getContribComponent(cModel));

		addLabel("leiterParamd", DEFAULT_COMP_WIDTH);
		dModel = new ValueModel(0, 100);
		addFinalComponent(getContribComponent(dModel));

		addLabel("leiterParame", DEFAULT_COMP_WIDTH);
		eModel = new ValueModel(0, 100);
		addFinalComponent(getContribComponent(eModel));

		addLabel("leiterParamX", DEFAULT_COMP_WIDTH);
		xModel = new ValueModel(0, 1000);
		addFinalComponent(getContribComponent(xModel));

		addLabel("leiterParamY", DEFAULT_COMP_WIDTH);
		yModel = new ValueModel(0, 1000);
		addFinalComponent(getContribComponent(yModel));

		final JButton button = new JButton(Constant.getI18n("leiterButtonSoft"));
		button.addActionListener(new ContribButtonListener(K5KType.SOFT, calc));
		addInnerComponent(button);

		final JButton button2 = new JButton(Constant.getI18n("leiterButtonLoud"));
		button2.addActionListener(new ContribButtonListener(K5KType.LOUD, calc));
		addFinalComponent(button2);
	}

	@Override
	public void refreshData() {
		final double a = (Integer) aModel.getSelectedItem() / (double) 100;
		final double b = (Integer) bModel.getSelectedItem() / (double) 100;
		final double c = (Integer) cModel.getSelectedItem() / (double) 100;
		final double d = (Integer) dModel.getSelectedItem() / (double) 100;
		final double e = (Integer) eModel.getSelectedItem() / (double) 100;
		final double x = (Integer) xModel.getSelectedItem() / (double) 10000;
		final double y = (Integer) yModel.getSelectedItem() / (double) 10000;
		calc.setA(a);
		calc.setB(b);
		calc.setC(c);
		calc.setD(d);
		calc.setE(e);
		calc.setX(x);
		calc.setY(y);

		final int[] harmonics = calc.getHarmonics();
		for (int i = 0; i < harmonics.length; i++) {
			editViewModel.setData(i, harmonics[i]);
		}

		editViewHisto.updateUI();

		refreshView();
	}

	@Override
	public void refreshView() {
		updateUI();
	}
}
