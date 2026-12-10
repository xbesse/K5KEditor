package k5keditor.view;

import java.awt.Dimension;
import java.awt.Rectangle;
import java.text.ParseException;

import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.WindowConstants;

import xc.sound.midi.sysexmanager.SysexManager;
import xc.utils.XcLogger;

public abstract class K5kInternalFrame extends JInternalFrame {

	protected int WINDOW_WIDTH = 600;
	protected int WINDOW_HEIGHT = 200;
	public static final int TOOLBAR_HEIGHT = 25;
	private static final long serialVersionUID = 1;

	public static void main(String[] args) {
		final JFrame frame = new JFrame();
		final AddToolsWindow inst = new AddToolsWindow();
		final JDesktopPane jdp = new JDesktopPane();
		jdp.add(inst);
		jdp.setPreferredSize(inst.getPreferredSize());
		frame.setContentPane(jdp);
		frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		frame.pack();
		frame.setVisible(true);
	}

	public K5kInternalFrame(String name, final int width, final int height) {
		super();
		WINDOW_WIDTH = width;
		WINDOW_HEIGHT = height;
		this.setTitle(name);
		setPreferredSize(new Dimension(WINDOW_WIDTH, WINDOW_HEIGHT));
		setBounds(new Rectangle(0, 0, WINDOW_WIDTH, WINDOW_HEIGHT));
		setVisible(true);
		this.setClosable(true);
		this.setDefaultCloseOperation(HIDE_ON_CLOSE);
		this.setResizable(true);
		this.setIconifiable(true);

		try {
			initGUI();
			refreshData();
			updateUI();
		} catch (final ParseException e) {
			XcLogger.fatal(SysexManager.class, e, "Major Internal GUI Error");
		}
	}

	public abstract void refreshData();

	protected abstract void initGUI() throws ParseException;
}
