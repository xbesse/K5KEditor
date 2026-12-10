package k5keditor.view.toneCommon;

import javax.swing.JCheckBox;

public class SourceCheckBox extends JCheckBox {

	private static final long serialVersionUID = 1L;

	private int source = 0;

	public SourceCheckBox(final String name) {
		super(name);
	}

	public int getSource() {
		return source;
	}

	public void setSource(int source) {
		this.source = source;
	}
}
