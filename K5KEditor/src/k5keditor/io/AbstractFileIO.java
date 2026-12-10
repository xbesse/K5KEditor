package k5keditor.io;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

import k5keditor.model.AbstractK5KObject;

abstract public class AbstractFileIO {
	/**
	 * Performs an io action on the given file and the given object. Verifies
	 * the file type and the object type.
	 * 
	 * @param model
	 * @param file
	 * @return true if all the condition to performs the action are satisfied.
	 * @throws FileNotFoundException
	 * @throws IOException
	 */
	public abstract boolean ioAction(AbstractK5KObject model, File file) throws FileNotFoundException, IOException;

	protected final boolean isFileSuffixedBy(final File file, final String suffixe) {
		final String fileName = file.getName();
		final String endOfFile = fileName.substring(fileName.length() - 3, fileName.length());

		return endOfFile.equalsIgnoreCase(suffixe);
	}
}