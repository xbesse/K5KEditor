/* This program is free software; you can redistribute it and/or
 * modify it under the terms of the GNU General Public License
 * as published by the Free Software Foundation; either version 2
 * of the License, or any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program; if not, write to the Free Software
 * Foundation, Inc., 59 Temple Place - Suite 330, Boston, MA  02111-1307, USA.
 */
package k5keditor.view.listener;

import java.awt.Color;
import java.awt.event.MouseEvent;

import javax.swing.JTextField;
import javax.swing.event.MouseInputAdapter;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.model.decorator.Loops;
import k5keditor.view.K5KObjectRetreiver;
import xc.widget.Histogram;
import xc.widget.model.ColorModel;
import xc.widget.model.ColorPalette;
import xc.widget.model.GradientPalette;

/**
 * 
 */
public class ViewMouseMouvementListener extends MouseInputAdapter {
	private ColorPalette lastPalette = null;
	private int lastIndex;
	private final JTextField indexView;
	private final JTextField valueView;
	private final JTextField loopView;
	private K5KType type;

	public ViewMouseMouvementListener(final K5KType type, final JTextField indexView, final JTextField valueView, final JTextField loopView) {
		this.indexView = indexView;
		this.valueView = valueView;
		this.loopView = loopView;
		this.type = type;
	}

	/**
	 * 
	 */
	public @Override
	void mouseMoved(MouseEvent e) {
		final Histogram histogram = (Histogram) e.getSource();
		final ColorModel colorModel = histogram.getXCColorModel();

		if (lastPalette != null) {
			colorModel.setData(lastIndex, lastPalette);
		}

		int lineIdx = e.getX() / histogram.getLineWidth();

		if (lineIdx >= colorModel.size()) {
			lineIdx = colorModel.size() - 1;
		}

		lastPalette = colorModel.getData(lineIdx);
		lastIndex = lineIdx;

		final ColorPalette updatePalette = new GradientPalette(null, null, Color.WHITE, Color.BLACK, 255);

		colorModel.setData(lineIdx, updatePalette);
		final AbstractK5KObject k5kObject = K5KObjectRetreiver.getModel(type);

		indexView.setText(Integer.toString(lineIdx));

		valueView.setText(Integer.toString(k5kObject.getData(lineIdx)));

		if (loopView != null) {
			final Loops loop = new Loops(K5KObjectRetreiver.getModel(K5KType.LOOP));
			loopView.setText(loop.getLoopData(lineIdx).toString());
		}
	}

	public @Override
	void mouseExited(MouseEvent e) {
		final Histogram histogram = (Histogram) e.getSource();
		final ColorModel colorModel = histogram.getXCColorModel();

		if (lastPalette != null) {
			colorModel.setData(lastIndex, lastPalette);
		}
	}

	public void setType(final K5KType type) {
		this.type = type;
	}
}