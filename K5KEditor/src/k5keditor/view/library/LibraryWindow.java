package k5keditor.view.library;

import java.awt.BorderLayout;

import javax.swing.DefaultCellEditor;
import javax.swing.JComboBox;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.TableColumn;
import javax.swing.table.TableModel;

import k5keditor.utils.Constant;
import k5keditor.utils.SoundCategoryFactory;
import k5keditor.view.K5kInternalFrame;

/**
 * This code was generated using CloudGarden's Jigloo SWT/Swing GUI Builder,
 * which is free for non-commercial use. If Jigloo is being used commercially
 * (ie, by a corporation, company or business for any purpose whatever) then you
 * should purchase a license for each developer using Jigloo. Please visit
 * www.cloudgarden.com for details. Use of Jigloo implies acceptance of these
 * licensing terms. ************************************* A COMMERCIAL LICENSE
 * HAS NOT BEEN PURCHASED for this machine, so Jigloo or this code cannot be
 * used legally for any corporate or commercial purpose.
 * *************************************
 */
public class LibraryWindow extends K5kInternalFrame {

	static final long serialVersionUID = 1;
	private JTable libraryTable;
	private JScrollPane scrollPane;

	public LibraryWindow() {
		super(Constant.getI18n("libraryWindowTitle"), 600, 200);
	}

	@Override
	protected void initGUI() {

		try {
			this.setPreferredSize(new java.awt.Dimension(484, 335));
			this.setBounds(0, 0, 484, 335);
			this.setResizable(true);
			this.setIconifiable(true);
			{
				scrollPane = new JScrollPane();
				this.getContentPane().add(scrollPane, BorderLayout.CENTER);
				{
					final TableModel libraryTableModel = new LibraryTableModel();
					libraryTable = new JTable();
					scrollPane.setViewportView(libraryTable);
					libraryTable.setModel(libraryTableModel);

					final TableColumn categoryColumn = libraryTable.getColumnModel().getColumn(2);
					final SoundCategoryFactory scf = new SoundCategoryFactory();
					final JComboBox comboBox = new JComboBox(scf.getSoundCategories());
					categoryColumn.setCellEditor(new DefaultCellEditor(comboBox));
				}
			}
		} catch (final Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void refreshData() {
		// TODO Auto-generated method stub
		updateUI();

	}

	/**
	 * Auto-generated method for setting the popup menu for a component
	 */
	// private void setComponentPopupMenu(
	// final java.awt.Component parent,
	// final javax.swing.JPopupMenu menu) {
	// parent.addMouseListener(new java.awt.event.MouseAdapter() {
	// public void mousePressed(java.awt.event.MouseEvent e) {
	// if (e.isPopupTrigger())
	// menu.show(parent, e.getX(), e.getY());
	// }
	// public void mouseReleased(java.awt.event.MouseEvent e) {
	// if (e.isPopupTrigger())
	// menu.show(parent, e.getX(), e.getY());
	// }
	// });
	// }

}
