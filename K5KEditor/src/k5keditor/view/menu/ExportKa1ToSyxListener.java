package k5keditor.view.menu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.plaf.basic.BasicFileChooserUI;

import k5keditor.utils.Constant;
import k5keditor.view.MainWindow;
import xc.utils.XcLogger;

public class ExportKa1ToSyxListener implements ActionListener {

	@Override
	public void actionPerformed(ActionEvent evt) {
		final JFileChooser chooser = new JFileChooser(Constant.getLastDirectory());
		final FileNameExtensionFilter filter = new FileNameExtensionFilter(Constant.getI18n("FileFilter"), "KA1", "ka1");
		chooser.setFileFilter(filter);
		new BasicFileChooserUI(chooser);

		final int returnVal = chooser.showOpenDialog(null);
		if (returnVal == JFileChooser.APPROVE_OPTION) {
			Constant.setLastDirectory(chooser.getSelectedFile());
			if (filter.accept(chooser.getSelectedFile())) {
				try {
					final FileInputStream inStream = new FileInputStream(chooser.getSelectedFile());
					final File export = new File(chooser.getSelectedFile().getPath() + ".syx");
					final FileOutputStream outStream = new FileOutputStream(export);

					// SYSEX PREFIX
					final byte[] SyxPrefix = { (byte) 0xF0, 0x40, 0x00, 0x20, 0x00, 0x0A, 0x00, 0x00, 0x00 };
					outStream.write(SyxPrefix);

					// DATA
					boolean notEOF = true;
					final int EOF = -1;
					while (notEOF) {
						final int data = inStream.read();
						if (data != EOF) {
							outStream.write(data);
						} else {
							notEOF = false;
						}
					}

					// SYSEX SUFFIX
					final byte[] SyxSuffix = { (byte) 0xF7 };
					outStream.write(SyxSuffix);
					outStream.close();
					inStream.close();
				} catch (final IOException e) {
					XcLogger.error(MainWindow.class, e, Constant.getI18n("FileOpenException"));
				}
			}
		}
	}
}
