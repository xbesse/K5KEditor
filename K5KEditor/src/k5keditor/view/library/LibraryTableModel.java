package k5keditor.view.library;

import java.io.File;

import javax.swing.table.AbstractTableModel;

import k5keditor.utils.Constant;

public class LibraryTableModel extends AbstractTableModel {
	private static final long serialVersionUID = 1;
	private final String[] columnNames = { Constant.getI18n("elementNameLibraryTableModel"), Constant.getI18n("typeNameLibraryTableModel"),
			Constant.getI18n("categoryLibraryTableModel") };
	private Object[][] data = null;

	public LibraryTableModel() {
		setData();
	}

	private void setData() {
		final File directory = new File(Constant.LIBRARY);
		final File[] fileList = directory.listFiles();

		data = new Object[fileList.length][columnNames.length];

		for (int i = 0; i < fileList.length; i++) {
			data[i][0] = fileList[i].getName();
			data[i][1] = "Type"; // TODO finir cette boucle
			data[i][2] = "Value 1"; // TODO finir
		}

		fireTableDataChanged();
	}

	@Override
	public int getColumnCount() {
		return columnNames.length;
	}

	@Override
	public String getColumnName(int col) {
		return columnNames[col];
	}

	@Override
	public int getRowCount() {
		return data.length;
	}

	@Override
	public Object getValueAt(int row, int col) {
		return data[row][col];
	}

	@Override
	public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
		if (columnIndex == 2) {
			data[rowIndex][columnIndex] = aValue;
			fireTableCellUpdated(rowIndex, columnIndex);
		}
	}

	@Override
	public boolean isCellEditable(int row, int column) {
		if (column == 2) {
			return true;
		}
		return false;
	}

	@Override
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public Class getColumnClass(int c) {
		return getValueAt(0, c).getClass();
	}
}