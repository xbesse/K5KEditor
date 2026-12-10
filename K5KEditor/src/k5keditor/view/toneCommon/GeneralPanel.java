package k5keditor.view.toneCommon;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;

import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JPanel;
import javax.swing.event.CaretEvent;
import javax.swing.event.CaretListener;
import javax.swing.text.MaskFormatter;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.model.ModelManager;
import k5keditor.model.decorator.Common;
import k5keditor.model.decorator.DCO;
import k5keditor.utils.Constant;
import k5keditor.view.K5KObjectRetreiver;
import k5keditor.view.K5kPanel;
import k5keditor.view.model.StringDataModel;
import k5keditor.view.model.ValueModel;
import k5keditor.view.toolbar.SourceSelectorToolbar;

public class GeneralPanel extends K5kPanel {

	private static final long serialVersionUID = 1L;

	private JFormattedTextField nameEdit;
	private ValueModel volumeModel;
	private ValueModel nbSourceModel;
	private StringDataModel polyModel;
	private SourceCheckBox[] sources;
	private StringDataModel portaModel;
	private ValueModel portaSpeedModel;

	// data index
	private static int portaOnOff = 20;
	private static int portaSpeed = 21;
	private static final String[] PORTA = { "OFF", "ON" };
	private static final String[] POLY = { "POLY", "SOLO 1", "SOLO 2" };

	public GeneralPanel() {
		super(Constant.getI18n("toneGeneralPanel"));
	}

	@Override
	protected void initGUI() throws ParseException {

		// Name
		addLabel("toneName", DEFAULT_COMP_WIDTH);

		final MaskFormatter nameFormat = new MaskFormatter("********");
		nameEdit = new JFormattedTextField(nameFormat);
		nameEdit.addCaretListener(new CaretListener() {
			@Override
			public void caretUpdate(CaretEvent evt) {
				final Common common = new Common(ModelManager.getInstance().getToneModel().get(K5KType.COMMON));
				common.setName(nameEdit.getText());
			}
		});
		addFinalComponent(nameEdit);

		// Volume
		addLabel("toneVolume", DEFAULT_COMP_WIDTH);
		volumeModel = new ValueModel(DEPTH_0_LOW, DEPTH_127_HIGH);
		addFinalComponent(getComponent(volumeModel, Common.VOLUME_INDEX, K5KType.COMMON, DEPTH_0_DELTA));

		// NB Source
		addLabel("toneNbSource", DEFAULT_COMP_WIDTH);
		nbSourceModel = new ValueModel(2, 6);
		final JComboBox nbSourceEdit = new JComboBox(nbSourceModel);
		nbSourceEdit.addActionListener(new NBSourcetener());
		addFinalComponent(nbSourceEdit);

		// Polyphony
		addLabel("tonePolyphony", DEFAULT_COMP_WIDTH);
		polyModel = new StringDataModel(POLY);
		addFinalComponent(getComponent(polyModel, Common.POLY_INDEX, K5KType.COMMON));

		// Source Mute
		addLabel("toneSourceMute", DEFAULT_COMP_WIDTH);
		sources = new SourceCheckBox[Common.MAX_SOURCE];
		final Common common = new Common(ModelManager.getInstance().getToneModel().get(K5KType.COMMON));
		final JPanel sourceMutePanel = new JPanel();
		addFinalComponent(sourceMutePanel);
		sourceMutePanel.setLayout(new FlowLayout());

		for (int i = 0; i < sources.length; i++) {
			sources[i] = new SourceCheckBox(Integer.toString(i + 1));
			sources[i].setSource(i);
			sources[i].setSelected(common.isOn(i));
			sources[i].addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent arg0) {
					final Common common = new Common(ModelManager.getInstance().getToneModel().get(K5KType.COMMON));

					final SourceCheckBox checkbox = (SourceCheckBox) arg0.getSource();
					common.setOnOff(checkbox.getSource(), checkbox.isSelected());

					// FORCE ADD
					final DCO object = new DCO(ModelManager.getInstance().findFirst(K5KType.SOURCES[checkbox.getSource()], K5KType.DCO));
					object.forceADD();
				}
			});
			sourceMutePanel.add(sources[i]);
		}

		// PORTA
		// Level
		addLabel("tonePorta", DEFAULT_COMP_WIDTH);
		portaModel = new StringDataModel(PORTA);
		addInnerComponent(getComponent(portaModel, portaOnOff, K5KType.COMMON));
		portaSpeedModel = new ValueModel(DEPTH_0_LOW, DEPTH_127_HIGH);
		addFinalComponent(getComponent(portaSpeedModel, portaSpeed, K5KType.COMMON, DEPTH_0_DELTA));

		// Link Nb source and Mute
		nbSourceEdit.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				final int nbSource = (Integer) nbSourceModel.getSelectedItem();
				for (int i = 0; i < nbSource; i++) {
					sources[i].setEnabled(true);
				}
				for (int i = nbSource; i < Common.MAX_SOURCE; i++) {
					sources[i].setEnabled(false);
				}
			}
		});
	}

	@Override
	public void refreshData() {
		final Common common = new Common(K5KObjectRetreiver.getModel(K5KType.COMMON));
		nameEdit.setText(common.getName());
		volumeModel.setSelectedItem(common.getData(Common.VOLUME_INDEX));
		nbSourceModel.setSelectedItem(common.getData(Common.SOURCE_INDEX));
		polyModel.setSelectedItem(polyModel.getElementAt(common.getData(Common.POLY_INDEX)));
		for (int i = 0; i < sources.length; i++) {
			sources[i].setSelected(common.isOn(i));
			if (i < common.getData(Common.SOURCE_INDEX)) {
				sources[i].setEnabled(true);
			} else {
				sources[i].setEnabled(false);
			}
		}

		portaModel.setSelectedItem(common.getData(portaOnOff));
		portaSpeedModel.setSelectedItem(common.getData(portaSpeed));

		updateUI();
	}

	private class NBSourcetener implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent arg0) {
			final AbstractK5KObject common = ModelManager.getInstance().getToneModel().get(K5KType.COMMON);
			common.setData(Common.SOURCE_INDEX, (Integer) nbSourceModel.getSelectedItem());

			SourceSelectorToolbar.getInstance().refreshData();

			// Force ADD
			for (int i = 0; i < common.getData(Common.SOURCE_INDEX); i++) {
				final DCO object = new DCO(ModelManager.getInstance().findFirst(K5KType.SOURCES[i], K5KType.DCO));
				object.forceADD();
			}
		}
	}

	@Override
	public void refreshView() {
		// TODO Auto-generated method stub

	}
}
