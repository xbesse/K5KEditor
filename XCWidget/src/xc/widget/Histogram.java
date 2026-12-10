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

package xc.widget;

import javax.swing.JComponent;

import xc.widget.event.ModelEvent;
import xc.widget.event.ModelListener;
import xc.widget.model.ColorModel;
import xc.widget.model.ColorPalette;
import xc.widget.model.GradientPalette;
import xc.widget.model.IntegerModel;
import xc.widget.model.Model;

import java.awt.image.BufferedImage;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;

/**
 * <code>Histogram</code> is used to represent datas as a histogram.
 */
public final class Histogram extends JComponent implements ModelListener {
	/** @see CacheManager */
	static final class Cache extends CacheManager {
		/**
		 * Data format : width, height, value
		 */
		@Override
		void drawImage(Graphics2D graphics, ColorPalette palette, int... data) {
			int strokeWidth = 1;
			graphics.setStroke(new BasicStroke(strokeWidth));

			int value = data[2];
			int height = data[1];
			int width = data[0];

			// Draw line corpus
			for (int pixel = 0; pixel < value; pixel++) {
				double paletteIndex = (double) pixel / (double) value;
				Color workingColor = palette.get(paletteIndex);
				graphics.setColor(workingColor);
				int x = 0;
				int y = height - pixel;
				graphics.drawLine(x, y, width, y);
			}

			// draw value point
			graphics.setColor(palette.getValue());
			int x = 0;
			int y = height - value;
			graphics.drawLine(x, y, width, y);
		}
	}

	public static final Model<Integer> DEFAULT_DATA_MODEL = new IntegerModel(1, 1);
	public final static ColorPalette DEFAULT_COLOR_PALETTE = GradientPalette.DEFAULT_GRADIENT;
	public static final int DEFAULT_LINE_WIDTH = 1;
	public static final int DEFAULT_HEIGHT = 1;

	private static final int X_ZERO = 0;
	private static final int Y_ZERO = 0;
	private static final long serialVersionUID = 1L;

	private int height;
	private int width;
	private int lineWidth = DEFAULT_LINE_WIDTH;

	private Dimension dim;
	private BufferedImage buffer = null;
	private Graphics graphics = null;
	private Model<Integer> dataModel = null;
	private ColorModel colorModel = null;
	private Cache cache = new Cache();

	/**
	 * Constructs a default <code>Histogram</code> that is initialized with the
	 * DEFAULT_DATA_MODEL, a default <code>ColorPalette</code> and a default
	 * line width.
	 */
	public Histogram() {
		initialize(DEFAULT_DATA_MODEL, DEFAULT_COLOR_PALETTE, DEFAULT_LINE_WIDTH, DEFAULT_HEIGHT);
	}

	/**
	 * Contructs a <code>Histogram</code> that is initialized with the given
	 * data.
	 * 
	 * @param dataModel
	 *            - the data model for this histogram.
	 * @param palette
	 *            - the color palette for this histogram
	 * @param lineWidth
	 *            - the width of the lines
	 * @param height
	 *            - the height of this histogram
	 */
	public Histogram(Model<Integer> dataModel, ColorPalette palette, int lineWidth, int height) {
		initialize(dataModel, palette, lineWidth, height);
	}

	/**
	 * Initializes this <code>Histogram</code> with the given data
	 * 
	 * @param dataModel
	 *            - new data Model
	 * @param palette
	 *            - new color palette
	 * @param lineWidth
	 *            - new width of lines
	 * @param height
	 *            - new height of the widget
	 */
	private void initialize(Model<Integer> dataModel, ColorPalette palette, int lineWidth, int height) {
		ColorModel newColorModel = new ColorModel(dataModel.size(), palette);

		initialize(dataModel, newColorModel, lineWidth, height);
	}

	/**
	 * Initializes this <code>Histogram</code> with the given data
	 * 
	 * @param dataModel
	 *            - new data Model
	 * @param colorModel
	 *            - new color palette
	 * @param lineWidth
	 *            - new width of lines
	 * @param height
	 *            - new height of the widget
	 */
	private void initialize(Model<Integer> dataModel, ColorModel colorModel, int lineWidth, int height) {
		// sets sizes
		this.lineWidth = lineWidth;
		this.width = dataModel.size() * lineWidth;
		this.height = height;
		this.dim = new Dimension(width, height);
		setSize(width, height);

		// sets models and adds listeners
		this.dataModel = dataModel;
		this.dataModel.addModelListener(this);
		this.colorModel = colorModel;
		this.colorModel.addModelListener(this);

		// initialize graphical Component
		buffer = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
		graphics = buffer.createGraphics();

		// paint component
		int lineNumber = dataModel.size();
		for (int lineIdx = 0; lineIdx < lineNumber; lineIdx++) {
			int value = computeVisualValue(lineIdx);
			ColorPalette palette = colorModel.getData(lineIdx);
			Image image = cache.get(palette, lineWidth, height, value);
			graphics.drawImage(image, lineIdx * lineWidth, Y_ZERO, this);
		}
	}

	/**
	 * Computes the histogram value according to the given index in the data
	 * model
	 * 
	 * @param index
	 *            - the index of the value
	 * @return a value that is relative the height of the histogram
	 */
	private int computeVisualValue(int index) {
		int modelValue = dataModel.getData(index);
		int maxModelValue = dataModel.getMaxDataValue();

		// if ratio between maxModelValue/height == 1 return the value ...
		if (maxModelValue == height)
			return modelValue;

		// ...else scales the modelValue to the height
		double ratio = (double) maxModelValue / (double) height;
		int visualValue = (int) (modelValue / ratio);
		return visualValue;
	}

	/**
	 * Obtains the data model this <code>Histogram</code> is displaying.
	 * 
	 * @return - the current data model.
	 */
	public Model<Integer> getDataModel() {
		return dataModel;
	}

	/**
	 * Changes the data model this histogram is representing. Do nothing if
	 * model is null or its size is wrong
	 * 
	 * @param model
	 *            - the new data model
	 */
	public void setDataModel(Model<Integer> model) {
		// tests the validity of the new model
		if (model == null)
			return;
		if (model.size() != getWidth() / lineWidth)
			return;

		// removes previous registered listeners
		dataModel.removeModelListener(this);
		colorModel.removeModelListener(this);

		// sets the new dataModel
		initialize(model, colorModel, lineWidth, height);
		repaint(X_ZERO, Y_ZERO, getWidth(), height);
	}

	/**
	 * Obtains the current histogram color model used to draw lines.
	 * 
	 * @return - the current histogram color model
	 */
	public ColorModel getXCColorModel() {
		return colorModel;
	}

	/**
	 * Obtains the width of the lines
	 * 
	 * @return - the current width of lines
	 */
	public int getLineWidth() {
		return lineWidth;
	}

	protected @Override
	void paintComponent(Graphics g) {
		if (graphics == null)
			return;
		int x = 0;
		int y = 0;
		g.drawImage(buffer, x, y, this);
	}

	public @Override
	Dimension getMinimumSize() {
		return dim;
	}

	public @Override
	Dimension getPreferredSize() {
		return dim;
	}

	public @Override
	Dimension getMaximumSize() {
		return dim;
	}

	public @Override
	int getHeight() {
		return height;
	}

	public @Override
	int getWidth() {
		return width;
	}

	/**
	 * @see ModelListener#dataChanged(ModelEvent)
	 */
	public void dataChanged(ModelEvent e) {
		// update graphical buffer
		int lineIdx = e.getIndex();
		int value = computeVisualValue(lineIdx);
		ColorPalette palette = colorModel.getData(lineIdx);
		Image image = cache.get(palette, lineWidth, height, value);
		graphics.drawImage(image, lineIdx * lineWidth, Y_ZERO, this);

		// refresh the updated portion of the widget
		repaint(lineIdx * lineWidth, Y_ZERO, lineWidth, height);
	}
}