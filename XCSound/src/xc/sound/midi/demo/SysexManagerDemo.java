/**
 * This code was generated using CloudGarden's Jigloo
 * SWT/Swing GUI Builder, which is free for non-commercial
 * use. If Jigloo is being used commercially (ie, by a corporation,
 * company or business for any purpose whatever) then you
 * should purchase a license for each developer using Jigloo.
 * Please visit www.cloudgarden.com for details.
 * Use of Jigloo implies acceptance of these licensing terms.
 * *************************************
 * A COMMERCIAL LICENSE HAS NOT BEEN PURCHASED
 * for this machine, so Jigloo or this code cannot be used legally
 * for any corporate or commercial purpose.
 * *************************************
 */
package xc.sound.midi.demo;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

//import javax.sound.midi.MidiDevice;
//import javax.sound.midi.SysexMessage;
import javax.swing.ComboBoxModel;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;

import xc.sound.midi.sysexmanager.SysexBufferEvent;
import xc.sound.midi.sysexmanager.SysexBufferListener;
import xc.sound.midi.sysexmanager.SysexManager;
import xc.utils.XcLogger;

public class SysexManagerDemo extends javax.swing.JFrame {
	private static final long serialVersionUID = 1;

	private JComboBox messageComboBox;

	private JTextField bufferTextField;

	private JComboBox receiverComboBox;
	private final SysexManager sysexManager = SysexManager.getInstance();
	private JComboBox midiBulkTempoComboBox;

	private JComboBox midiBulkSizeComboBox;

	/**
	 * Auto-generated main method to display this JFrame
	 */
	public static void main(final String[] args) {
		final SysexManagerDemo inst = new SysexManagerDemo();
		inst.setVisible(true);
	}

	public SysexManagerDemo() {
		super();
		initGUI();
	}

	private void initGUI() {
		try {
			this.setSize(318, 212);
			setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
			this.getContentPane().setLayout(null);
			this.setTitle("SysexManager Demo");
			sysexManager.addSysexBufferListener(new BufferStatusListener());
			sysexManager.setMidiPacketSize(512);
			sysexManager.setMidiPacketDelay(0);
			{
				final JButton sendSysexButton = new JButton();
				this.getContentPane().add(sendSysexButton);
				sendSysexButton.setText("Send");
				sendSysexButton.setBounds(45, 115, 75, 25);
				sendSysexButton.addActionListener(new ActionListener() {
					public void actionPerformed(final ActionEvent evt) {
						int messageNumber = 0;
						switch (messageComboBox.getSelectedIndex()) {
						case 0:
							messageNumber = 500;
							break;
						case 1:
							messageNumber = 1000;
							break;
						case 2:
							messageNumber = 2000;
							break;
						default:
							messageNumber = 500;
						}

						try {
							for (int i = 0; i < messageNumber; i++) {
								final SysexMessage aMessage = new SysexMessage();
								final byte[] data = { (byte) 0xF0, (byte) 0x40, (byte) 0x10, (byte) 0x00, (byte) 0x0A,
										(byte) 0xF7 };
								aMessage.setMessage(data, 6);
								sysexManager.send(aMessage);
							}
						} catch (Exception e) {
							XcLogger.error(SysexManagerDemo.class, e, e.getMessage());
						}
					}
				});
			}
			{
				final ComboBoxModel receiverComboBoxModel = new DefaultComboBoxModel(sysexManager
						.getExternalMidiDeviceInfo());
				receiverComboBox = new JComboBox();
				this.getContentPane().add(receiverComboBox);
				receiverComboBox.setModel(receiverComboBoxModel);
				receiverComboBox.setBounds(130, 10, 170, 25);
				receiverComboBox.addActionListener(new ActionListener() {
					public void actionPerformed(final ActionEvent evt) {
						sysexManager.setReceiver((MidiDevice.Info) receiverComboBox.getSelectedItem());
					}
				});
				final MidiDevice.Info[] receivers = sysexManager.getExternalMidiDeviceInfo();
				receiverComboBox.setSelectedItem(receivers[0]);
			}
			{
				final JLabel receiverLabel = new JLabel();
				this.getContentPane().add(receiverLabel);
				receiverLabel.setText("Choose a receiver");
				receiverLabel.setBounds(10, 10, 110, 25);
				receiverLabel.setHorizontalTextPosition(SwingConstants.RIGHT);
				receiverLabel.setHorizontalAlignment(SwingConstants.RIGHT);
			}
			{
				final ComboBoxModel messageComboBoxModel = new DefaultComboBoxModel(new String[] { "500 messages",
						"1000 messages", "2000 messages" });
				messageComboBox = new JComboBox();
				this.getContentPane().add(messageComboBox);
				messageComboBox.setModel(messageComboBoxModel);
				messageComboBox.setBounds(130, 115, 170, 25);
			}
			{
				final JLabel bufferLabel = new JLabel();
				this.getContentPane().add(bufferLabel);
				bufferLabel.setText("Buffer status");
				bufferLabel.setBounds(30, 150, 90, 25);
				bufferLabel.setHorizontalAlignment(SwingConstants.RIGHT);
				bufferLabel.setHorizontalTextPosition(SwingConstants.RIGHT);
			}
			{
				bufferTextField = new JTextField();
				this.getContentPane().add(bufferTextField);
				bufferTextField.setText("0");
				bufferTextField.setBounds(130, 150, 170, 25);
				bufferTextField.setEditable(false);
			}
			{
				final ComboBoxModel midiBulkSizeComboBoxModel = new DefaultComboBoxModel(new String[] { "512 bytes",
						"1024 bytes", "2048 bytes" });
				midiBulkSizeComboBox = new JComboBox();
				this.getContentPane().add(midiBulkSizeComboBox);
				midiBulkSizeComboBox.setModel(midiBulkSizeComboBoxModel);
				midiBulkSizeComboBox.setBounds(130, 45, 170, 25);
				midiBulkSizeComboBox.addActionListener(new ActionListener() {
					public void actionPerformed(final ActionEvent evt) {
						switch (midiBulkSizeComboBox.getSelectedIndex()) {
						case 0:
							sysexManager.setMidiPacketSize(512);
							break;
						case 1:
							sysexManager.setMidiPacketSize(1024);
							break;
						case 2:
							sysexManager.setMidiPacketSize(2048);
							break;
						default:
							sysexManager.setMidiPacketSize(512);
						}
					}
				});
			}
			{
				final JLabel midiBulkSizeLabel = new JLabel();
				this.getContentPane().add(midiBulkSizeLabel);
				midiBulkSizeLabel.setText("MIDI bulk size");
				midiBulkSizeLabel.setBounds(10, 45, 110, 25);
				midiBulkSizeLabel.setHorizontalAlignment(SwingConstants.RIGHT);
			}
			{
				final JLabel midiBulkTempoLabel = new JLabel();
				this.getContentPane().add(midiBulkTempoLabel);
				midiBulkTempoLabel.setText("MIDI bulk tempo");
				midiBulkTempoLabel.setBounds(20, 80, 100, 25);
				midiBulkTempoLabel.setHorizontalAlignment(SwingConstants.RIGHT);
			}
			{
				final ComboBoxModel midiBulkTempoComboBoxModel = new DefaultComboBoxModel(new String[] { "0 ms",
						"10 ms", "50 ms", "100 ms" });
				midiBulkTempoComboBox = new JComboBox();
				this.getContentPane().add(midiBulkTempoComboBox);
				midiBulkTempoComboBox.setModel(midiBulkTempoComboBoxModel);
				midiBulkTempoComboBox.setBounds(130, 80, 170, 25);
				midiBulkTempoComboBox.addActionListener(new ActionListener() {
					public void actionPerformed(final ActionEvent evt) {
						switch (midiBulkTempoComboBox.getSelectedIndex()) {
						case 0:
							sysexManager.setMidiPacketDelay(0);
							break;
						case 1:
							sysexManager.setMidiPacketDelay(10);
							break;
						case 2:
							sysexManager.setMidiPacketDelay(50);
							break;
						case 3:
							sysexManager.setMidiPacketDelay(100);
							break;
						default:
							sysexManager.setMidiPacketDelay(0);
						}
					}
				});
			}
		} catch (Exception e) {
			XcLogger.error(SysexManagerDemo.class, e, e.getMessage());
		}
	}

	class BufferStatusListener implements SysexBufferListener {
		public void bufferStatusChanged(final SysexBufferEvent evt) {
			bufferTextField.setText(evt.getBufferStatus() + " bytes remaining");
		}
	}
}
