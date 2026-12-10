package k5keditor.view.toolbar;

import javax.swing.JRadioButton;

public class K5kRadioSource extends JRadioButton {

	private static final long serialVersionUID = 1L;

	private final int source;

	public K5kRadioSource(int source) {
		super(Integer.toString(source + 1));
		this.source = source;
	}

	public int getSource() {
		return source;
	}
}
