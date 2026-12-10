package k5keditor.view.harmonic;

import java.text.ParseException;

import k5keditor.model.K5KType;
import k5keditor.utils.Constant;
import k5keditor.view.K5KObjectRetreiver;
import k5keditor.view.K5kPanel;
import k5keditor.view.model.StringDataModel;
import xc.widget.Spectrogram;
import xc.widget.model.Envelope;
import xc.widget.model.GradientPalette;
import xc.widget.model.SpectrogramModel;

public class SpectrogramViewPanel extends K5kPanel {

	private static final long serialVersionUID = 1L;

	// Objects
	private Spectrogram spectro;
	private SpectrogramModel model;

	private StringDataModel groupTypeModel;

	// indexes

	// init Data
	private static int rateLevelNumber = 4;
	private static int max128 = 128;
	private static int max64 = 64;
	private static int histoSize = 64;
	private static Envelope[] envelopes;
	private static String[] groups = { "Soft", "Loud", "Off" };

	public SpectrogramViewPanel() {
		super(Constant.getI18n("spectroPanelTitle"));
	}

	@Override
	protected void initGUI() throws ParseException {
		envelopes = new Envelope[histoSize * 2];
		this.setSize(640, histoSize * 2);

		groupTypeModel = new StringDataModel(groups);
		updateSpectro();

		model = new SpectrogramModel(envelopes);
		final GradientPalette pal = GradientPalette.DEFAULT_GRADIENT;
		spectro = new Spectrogram(model, pal);
		addInnerComponent(spectro);

		addLabel("spectroSoftLoud", DEFAULT_COMP_WIDTH);

		addFinalComponent(getContribComponent(groupTypeModel));
		groupTypeModel.setSelectedItem(groups[0]);
	}

	private void updateSpectro() {

		K5KType softLoud = null;
		if (((String) groupTypeModel.getSelectedItem()).equalsIgnoreCase(groups[0])) {
			softLoud = K5KType.SOFT;
		}
		if (((String) groupTypeModel.getSelectedItem()).equalsIgnoreCase(groups[1])) {
			softLoud = K5KType.LOUD;
		}

		double multiplicator = 0.;

		for (int harm = 0; harm < histoSize; harm++) {
			final int[] levels = new int[rateLevelNumber + 1];
			final int[] times = new int[rateLevelNumber];

			for (int rlIndex = 0; rlIndex < rateLevelNumber; rlIndex++) {
				times[rlIndex] = 127 - K5KObjectRetreiver.getModel(K5KType.RATES[rlIndex]).getData(harm);
				if (softLoud == null) {
					multiplicator = 1.;
				} else {
					multiplicator = K5KObjectRetreiver.getModel(softLoud).getData(harm) / 127.;
				}
				levels[rlIndex + 1] = (int) (K5KObjectRetreiver.getModel(K5KType.LEVELS[rlIndex]).getData(harm) * multiplicator);

			}
			envelopes[histoSize * 2 - harm * 2 - 1] = new Envelope(max64, max128, levels, times);
			envelopes[histoSize * 2 - harm * 2 - 2] = new Envelope(max64, max128, levels, times);
		}
	}

	@Override
	public void refreshData() {

		refreshView();
	}

	@Override
	public void refreshView() {

		updateSpectro();
		model = new SpectrogramModel(envelopes);
		spectro.setDataModel(model);

		updateUI();
	}
}
