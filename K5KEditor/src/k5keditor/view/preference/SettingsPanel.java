package k5keditor.view.preference;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;

import javax.sound.midi.MidiDevice;
import javax.swing.ComboBoxModel;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;

import k5keditor.utils.Constant;
import k5keditor.view.K5kPanel;
import k5keditor.view.model.MidiReceiverModel;
import k5keditor.view.model.ValueModel;
import xc.sound.midi.sysexmanager.SysexManager;

public class SettingsPanel extends K5kPanel {

	private static final long serialVersionUID = 1L;

	// Objects
	private MidiReceiverModel receiverComboBoxModel;
	private ComboBoxModel midiPacketModel;
	private ValueModel midiPacketDelay;

	private ValueModel midiChannelModel;

	// Init Data
	private static Integer[] midiPacketList = { 512, 1024, 2048 };

	public SettingsPanel() {
		super(Constant.getI18n("settingsTitle"));
	}

	@Override
	protected void initGUI() throws ParseException {

		// receivers
		addLabel("settingsReceiver", DEFAULT_COMP_WIDTH);
		receiverComboBoxModel = new MidiReceiverModel(SysexManager.getInstance().getExternalMidiDeviceInfo());
		final JComboBox receivers = new JComboBox(receiverComboBoxModel);
		receivers.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent evt) {
				final MidiDevice.Info info = (MidiDevice.Info) receiverComboBoxModel.getSelectedItem();
				SysexManager.getInstance().setReceiver(info);
				Constant.setProp("midiReceiver", info.getName());
			}
		});
		addFinalComponent(receivers);

		// Midi packet Size
		addLabel("settingsMidiPacketSize", DEFAULT_COMP_WIDTH);
		midiPacketModel = new DefaultComboBoxModel(midiPacketList);
		final JComboBox packetSize = new JComboBox(midiPacketModel);
		packetSize.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent evt) {
				final Integer size = (Integer) midiPacketModel.getSelectedItem();
				SysexManager.getInstance().setMidiPacketSize(size);
				Constant.setProp("midiPacketSize", size.toString());
			}
		});
		addFinalComponent(packetSize);

		// Midi packet Delay
		addLabel("settingsMidiPacketDelay", DEFAULT_COMP_WIDTH);
		midiPacketDelay = new ValueModel(0, 100);
		final JComboBox packetDelay = new JComboBox(midiPacketDelay);
		packetDelay.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent evt) {
				final Integer delay = (Integer) midiPacketDelay.getSelectedItem();
				SysexManager.getInstance().setMidiPacketDelay(delay);
				Constant.setProp("midiPacketDelay", delay.toString());
			}
		});
		addFinalComponent(packetDelay);

		// Midi Channel
		addLabel("settingsMidiChannel", DEFAULT_COMP_WIDTH);
		midiChannelModel = new ValueModel(1, 16);
		final JComboBox midiChannel = new JComboBox(midiChannelModel);
		midiChannel.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent evt) {
				final Integer channel = (Integer) midiChannelModel.getSelectedItem();
				Constant.setMidiChanel(channel - 1);
			}
		});
		addFinalComponent(midiChannel);
	}

	@Override
	public void refreshData() {
		receiverComboBoxModel.setSelectedItem(SysexManager.getInstance().getReceiver());
		midiPacketModel.setSelectedItem(SysexManager.getInstance().getMidiPacketSize());
		midiPacketDelay.setSelectedItem(Integer.parseInt(Long.toString(SysexManager.getInstance().getPacketDelay())));
		midiChannelModel.setSelectedItem(Constant.getMidiChanel() + 1);

		updateUI();
	}

	@Override
	public void refreshView() {

	}
}
