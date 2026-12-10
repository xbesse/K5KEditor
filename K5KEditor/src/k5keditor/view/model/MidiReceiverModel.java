package k5keditor.view.model;

import javax.sound.midi.MidiDevice;
import javax.swing.ComboBoxModel;
import javax.swing.event.ListDataListener;

public class MidiReceiverModel implements ComboBoxModel {

	private final MidiDevice.Info[] infos;
	private MidiDevice.Info delectedItem;

	public MidiReceiverModel(MidiDevice.Info[] infos) {
		this.infos = infos;
		delectedItem = infos[0];
	}

	@Override
	public void addListDataListener(ListDataListener arg0) {
		// TODO Auto-generated method stub

	}

	@Override
	public MidiDevice.Info getElementAt(int arg0) {
		return infos[arg0];
	}

	@Override
	public int getSize() {
		return infos.length;
	}

	@Override
	public void removeListDataListener(ListDataListener arg0) {
		// TODO Auto-generated method stub

	}

	@Override
	public Object getSelectedItem() {
		return delectedItem;
	}

	@Override
	public void setSelectedItem(Object arg0) {
		if (arg0 instanceof MidiDevice.Info) {
			delectedItem = (MidiDevice.Info) arg0;
		}
	}
}
