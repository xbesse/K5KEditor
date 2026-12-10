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
import javax.swing.JOptionPane;
import javax.swing.JPopupMenu;
import javax.swing.JSeparator;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KObjectException;
import k5keditor.model.ModelManager;
import k5keditor.utils.Constant;
import k5keditor.view.K5kInternalFrame;
import k5keditor.view.MainWindow;
import k5keditor.view.toolbar.SourceSelectorToolbar;

public class PopupMenu extends JPopupMenu {
	private static final long serialVersionUID = 1L;

	private final JMenuItem copyMenuItem = new JMenuItem(Constant.getI18n("popupCopy"));
	private final JMenuItem pasteMenuItem = new JMenuItem(Constant.getI18n("popupPaste"));
	private final JMenuItem loadMenuItem = new JMenuItem(Constant.getI18n("popupload"));
	private final JMenuItem saveMenuItem = new JMenuItem(Constant.getI18n("popupSave"));
	protected AbstractK5KObject popupObject;
	private ActionListener openAction;
	private ActionListener saveAction;

	public PopupMenu(final AbstractK5KObject source) {
		popupObject = source;

		copyMenuItem.addActionListener(new CopyListener());
		pasteMenuItem.addActionListener(new PasteListener());

		openAction = new OpenFileListener(popupObject);
		saveAction = new SaveFileListener(popupObject);
		loadMenuItem.addActionListener(openAction);
		saveMenuItem.addActionListener(saveAction);

		add(copyMenuItem);
		add(pasteMenuItem);
		add(new JSeparator());
		add(loadMenuItem);
		add(saveMenuItem);
	}

	public void setModel(final AbstractK5KObject source) {
		popupObject = source;
		loadMenuItem.removeActionListener(openAction);
		saveMenuItem.removeActionListener(saveAction);
		openAction = new OpenFileListener(popupObject);
		saveAction = new SaveFileListener(popupObject);
		loadMenuItem.addActionListener(openAction);
		saveMenuItem.addActionListener(saveAction);
	}

	protected class CopyListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			ModelManager.getInstance().copy(popupObject);
		}
	}

	protected final class PasteListener implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			try {
				ModelManager.getInstance().pasteTo(popupObject);
			} catch (final K5KObjectException e1) {
				JOptionPane.showMessageDialog(null, e1.getMessage(), Constant.getI18n("popupPasteError"), JOptionPane.ERROR_MESSAGE);
			}

			SourceSelectorToolbar.getInstance().refreshData();

			for (final JInternalFrame frame : MainWindow.desktopPane.getAllFrames()) {
				((K5kInternalFrame) frame).refreshData();
			}
		}
	}
}
