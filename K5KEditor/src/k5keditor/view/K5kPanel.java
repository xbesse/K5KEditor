package k5keditor.view;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.text.ParseException;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import k5keditor.model.K5KType;
import k5keditor.utils.Constant;
import k5keditor.view.listener.ContribStringListener;
import k5keditor.view.listener.ContribValueListener;
import k5keditor.view.listener.StringDataListener;
import k5keditor.view.listener.ValueListener;
import k5keditor.view.listener.ValueListenerWithView;
import k5keditor.view.model.StringDataModel;
import k5keditor.view.model.ValueModel;
import xc.sound.midi.sysexmanager.SysexManager;
import xc.utils.XcLogger;

public abstract class K5kPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	protected static final int DEPTH_31_LOW = -31;
	protected static final int DEPTH_31_HIGH = 31;
	protected static final int DEPTH_64_DELTA = 64;
	protected static final int DEPTH_1_DELTA = 1;
	protected static final int DEPTH_M1_DELTA = -1;
	protected static final int DEPTH_63_LOW = -63;
	protected static final int DEPTH_63_HIGH = 63;
	protected static final int DEPTH_24_LOW = -24;
	protected static final int DEPTH_24_HIGH = 24;
	protected static final int DEPTH_0_LOW = 0;
	protected static final int DEPTH_11_HIGH = 11;
	protected static final int DEPTH_7_HIGH = 7;
	protected static final int DEPTH_127_HIGH = 127;
	protected static final int DEPTH_0_DELTA = 0;
	protected static final int DEPTH_6_LOW = -6;
	protected static final int DEPTH_6_HIGH = 6;
	protected static final int DEFAULT_COMP_WIDTH = 1;
	protected static final int DEFAULT_COMP_HEIGHT = 1;

	protected final GridBagLayout layout = new GridBagLayout();
	protected final GridBagConstraints constraints = new GridBagConstraints();

	public K5kPanel(String name) {
		super();

		this.setLayout(layout);
		constraints.fill = GridBagConstraints.BOTH;
		this.setBorder(BorderFactory.createTitledBorder(name));

		try {
			initGUI();
			refreshData();
			updateUI();
		} catch (final ParseException e) {
			XcLogger.fatal(SysexManager.class, e, Constant.getI18n("GUIError"));
		}
	}

	protected final void addTitle(final String i18nName) {
		final JLabel label = new JLabel(Constant.getI18n(i18nName));
		label.setHorizontalTextPosition(SwingConstants.CENTER);
		constraints.gridwidth = GridBagConstraints.REMAINDER;
		constraints.gridheight = DEFAULT_COMP_HEIGHT;
		constraints.ipadx = 0;
		constraints.ipady = 8;
		layout.setConstraints(label, constraints);
		this.add(label);
	}

	protected final void addLabel(final String i18nName, final int width) {
		final JLabel label = new JLabel(Constant.getI18n(i18nName));
		constraints.gridwidth = width;
		constraints.gridheight = DEFAULT_COMP_HEIGHT;
		constraints.ipadx = 5;
		constraints.ipady = 0;
		layout.setConstraints(label, constraints);
		this.add(label);
	}

	protected final void addFinalLabel(final String i18nName) {
		final JLabel label = new JLabel(Constant.getI18n(i18nName));
		constraints.gridwidth = GridBagConstraints.REMAINDER;
		constraints.gridheight = DEFAULT_COMP_HEIGHT;
		constraints.ipadx = 5;
		constraints.ipady = 0;
		layout.setConstraints(label, constraints);
		this.add(label);
	}

	protected final void addInnerComponent(final JComponent component) {
		constraints.gridwidth = DEFAULT_COMP_WIDTH;
		constraints.gridheight = DEFAULT_COMP_HEIGHT;
		constraints.ipadx = 0;
		constraints.ipady = 0;
		layout.setConstraints(component, constraints);
		this.add(component);
	}

	protected final void addInnerHistogram(final JComponent component) {
		constraints.gridwidth = DEFAULT_COMP_WIDTH;
		constraints.gridheight = DEFAULT_COMP_HEIGHT;
		constraints.ipadx = 5;
		constraints.ipady = 5;
		layout.setConstraints(component, constraints);
		this.add(component);
	}

	protected final void addFinalComponent(final JComponent component) {
		constraints.gridwidth = GridBagConstraints.REMAINDER;
		constraints.ipadx = 0;
		constraints.gridheight = DEFAULT_COMP_HEIGHT;
		constraints.ipady = 0;
		layout.setConstraints(component, constraints);
		this.add(component);
	}

	protected final void addHistoComponent(final JComponent component, final int width, final int height) {
		constraints.gridwidth = width;
		constraints.ipadx = 5;
		constraints.gridheight = height;
		constraints.ipady = 0;
		layout.setConstraints(component, constraints);
		this.add(component);
	}

	protected JComboBox getComponent(final ValueModel datamodel, final int dataIndex, final K5KType type, final int depthDelta) {
		final JComboBox dataEdit = new JComboBox(datamodel);
		dataEdit.addActionListener(new ValueListener(type, dataIndex, datamodel, depthDelta));
		dataEdit.addMouseWheelListener(new ValueListener(type, dataIndex, datamodel, depthDelta));
		return dataEdit;
	}

	protected JComboBox getContribComponent(final StringDataModel datamodel) {
		final JComboBox dataEdit = new JComboBox(datamodel);
		dataEdit.addMouseWheelListener(new ContribStringListener());
		dataEdit.addActionListener(new ContribStringListener());
		return dataEdit;
	}

	protected JComboBox getContribComponent(final ValueModel datamodel) {
		final JComboBox dataEdit = new JComboBox(datamodel);
		dataEdit.addMouseWheelListener(new ContribValueListener());
		dataEdit.addActionListener(new ContribValueListener());
		return dataEdit;
	}

	protected JComboBox getComponentAndUpdateView(final ValueModel datamodel, final int dataIndex, final K5KType type, final int depthDelta) {
		final JComboBox dataEdit = new JComboBox(datamodel);
		dataEdit.addActionListener(new ValueListenerWithView(type, dataIndex, datamodel, depthDelta));
		dataEdit.addMouseWheelListener(new ValueListenerWithView(type, dataIndex, datamodel, depthDelta));
		return dataEdit;
	}

	protected JComboBox getComponent(final StringDataModel datamodel, final int dataIndex, final K5KType type) {
		final JComboBox dataEdit = new JComboBox(datamodel);
		dataEdit.addActionListener(new StringDataListener(type, dataIndex));
		dataEdit.addMouseWheelListener(new StringDataListener(type, dataIndex));

		return dataEdit;
	}

	protected void setComponentPopupMenu(final java.awt.Component parent, final javax.swing.JPopupMenu menu) {

		parent.addMouseListener(new java.awt.event.MouseAdapter() {
			@Override
			public void mousePressed(java.awt.event.MouseEvent e) {
				if (e.isPopupTrigger()) {
					menu.show(parent, e.getX(), e.getY());
				}
			}

			@Override
			public void mouseReleased(java.awt.event.MouseEvent e) {
				if (e.isPopupTrigger()) {
					menu.show(parent, e.getX(), e.getY());
				}
			}
		});
	}

	public abstract void refreshData();

	public abstract void refreshView();

	protected abstract void initGUI() throws ParseException;
}
