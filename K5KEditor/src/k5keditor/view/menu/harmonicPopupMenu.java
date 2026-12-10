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

package k5keditor.view.menu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JInternalFrame;
import javax.swing.JMenuItem;
import javax.swing.JSeparator;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.decorator.Loops;
import k5keditor.model.decorator.Series;
import k5keditor.utils.Constant;
import k5keditor.view.K5kInternalFrame;
import k5keditor.view.MainWindow;
import k5keditor.view.toolbar.SourceSelectorToolbar;

public class harmonicPopupMenu extends PopupMenu {
	private static final long serialVersionUID = 1L;

	private final JMenuItem loadWaveMenuItem = new JMenuItem(Constant.getI18n("popupLoadWave"));
	private final JMenuItem invertMenuItem = new JMenuItem(Constant.getI18n("popupInvert"));
	private final JMenuItem reverseMenuItem = new JMenuItem(Constant.getI18n("popupReverse"));
	private final JMenuItem normAddMenuItem = new JMenuItem(Constant.getI18n("popupNormAdd"));
	private final JMenuItem normMulMenuItem = new JMenuItem(Constant.getI18n("popupNormMul"));
	private final JMenuItem loop1MenuItem = new JMenuItem(Constant.getI18n("popupLoop1"));
	private final JMenuItem loop2MenuItem = new JMenuItem(Constant.getI18n("popupLoop2"));
	private final JMenuItem loopNoneMenuItem = new JMenuItem(Constant.getI18n("popupLoopNone"));
	private ActionListener loadWaveAction;
	private ActionListener invertAction;
	private ActionListener reverseAction;
	private final ActionListener normAddAction;
	private final ActionListener normMulAction;

	public harmonicPopupMenu(final AbstractK5KObject source) {
		super(source);
		
		loadWaveAction = new OpenFileListener(source);
		invertAction = new InvertListener();
		reverseAction = new ReverseListener();
		normAddAction = new NormAddListener();
		normMulAction = new NormMulListener();
		loadWaveMenuItem.addActionListener(loadWaveAction);
		invertMenuItem.addActionListener(invertAction);
		reverseMenuItem.addActionListener(reverseAction);
		normAddMenuItem.addActionListener(normAddAction);
		normMulMenuItem.addActionListener(normMulAction);
		
		Series series = new Series(source);
		if( series.getMaxValue() != 0 ) {
			add( loadWaveMenuItem );
		}
		
		add(new JSeparator());
		add(invertMenuItem);
		add(reverseMenuItem);
		add(normAddMenuItem);
		add(normMulMenuItem);
		// add(new JSeparator());
		// add(loopNoneMenuItem);
		// add(loop1MenuItem);
		// add(loop2MenuItem);
	}

	@Override
	public void setModel(final AbstractK5KObject source) {
		super.setModel(source);
		
		loadWaveMenuItem.removeActionListener(loadWaveAction);
		invertMenuItem.removeActionListener(invertAction);
		reverseMenuItem.removeActionListener(reverseAction);
		invertAction = new InvertListener();
		reverseAction = new ReverseListener();
		loadWaveAction = new OpenFileListener(source);
		loadWaveMenuItem.addActionListener(loadWaveAction);
		invertMenuItem.addActionListener(invertAction);
		reverseMenuItem.addActionListener(reverseAction);
	}

	private final void refresh() {
		SourceSelectorToolbar.getInstance().refreshData();

		for (final JInternalFrame frame : MainWindow.desktopPane.getAllFrames()) {
			((K5kInternalFrame) frame).refreshData();
		}
	}

	
	protected final class InvertListener implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			final Series series = new Series(popupObject);
			series.invert();

			refresh();
		}
	}

	protected final class ReverseListener implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			final Series series = new Series(popupObject);
			series.reverse();

			refresh();
		}
	}

	protected final class NormAddListener implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			final Series series = new Series(popupObject);
			series.normalizeAdd();

			refresh();
		}
	}

	protected final class NormMulListener implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			final Series series = new Series(popupObject);
			series.normalizeMul();

			refresh();
		}
	}

	protected final class LoopListener implements ActionListener {

		private int size = 0;

		public LoopListener(final int size) {
			this.size = size;
		}

		@Override
		public void actionPerformed(ActionEvent e) {
			final Loops loops = new Loops(popupObject);
			// series.normalizeMul();

			refresh();
		}
	}
}
