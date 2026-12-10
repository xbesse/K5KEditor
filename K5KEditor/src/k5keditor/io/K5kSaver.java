package k5keditor.io;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import k5keditor.model.AbstractK5KObject;

public class K5kSaver extends AbstractFileIO {

	@Override
	public boolean ioAction(final AbstractK5KObject model, final File file) throws FileNotFoundException, IOException {
		boolean fileSupported = false;

		if (isFileSuffixedBy(file, "k5k")) {
			final FileOutputStream dataStream = new FileOutputStream(file);
			writeData(model, dataStream);
			fileSupported = true;
		}

		return fileSupported;
	}

	private void writeData(final AbstractK5KObject model, final FileOutputStream dataStream) throws IOException {
		final int idType = model.getType().getID();

		dataStream.write(idType);
		dataStream.write(model.size());

		for (final Integer i : model.getData()) {
			dataStream.write(i.intValue());
		}

		for (final AbstractK5KObject child : model.getChildren()) {
			writeData(child, dataStream);
		}
	}
}
