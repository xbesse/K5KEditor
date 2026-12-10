package k5keditor.io;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.model.ModelManager;

public class K5kLoader extends AbstractFileIO {

	@Override
	public boolean ioAction(final AbstractK5KObject model, final File file) throws FileNotFoundException, IOException {

		boolean fileSupported = false;
		final FileInputStream dataStream = new FileInputStream(file);

		if (isFileSuffixedBy(file, "k5k") && verifyId(model, dataStream)) {
			fileSupported = true;
			model.cleanup();
			readData(model, dataStream);
		}

		return fileSupported;
	}

	private boolean verifyId(final AbstractK5KObject model, final FileInputStream dataStream) throws IOException {
		final int idType = dataStream.read();
		final K5KType source = K5KType.getType(idType).getType();
		final K5KType destination = model.getType().getType();

		boolean sameId = false;

		if (source.equals(destination)) {
			sameId = true;
		}

		return sameId;
	}

	private void readData(final AbstractK5KObject model, final FileInputStream dataStream) throws IOException {
		final int size = dataStream.read();

		for (int i = 0; i < size; i++) {
			model.setData(i, dataStream.read());
		}

		final int idType = dataStream.read();

		if (idType != -1) {
			final K5KType source = K5KType.getType(idType);

			final ModelManager manager = ModelManager.getInstance();
			final int oSource = manager.getSource(model);

			final AbstractK5KObject child = manager.findFirst(K5KType.SOURCES[oSource], source);

			readData(child, dataStream);
		}
	}
}
