package k5keditor.io;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.model.decorator.EnumLoop;
import k5keditor.model.decorator.Loops;

public class Ka1Saver extends AbstractFileIO {

	@Override
	public boolean ioAction(final AbstractK5KObject model, final File file) throws FileNotFoundException, IOException {

		boolean fileSupported = false;

		if (isFileSuffixedBy(file, "ka1") && model.getType() == K5KType.TONE) {

			fileSupported = true;

			final FileOutputStream dataStream = new FileOutputStream(file);
			AbstractK5KObject current = null;

			// skip checksum
			dataStream.write(0);

			// FX algorithm
			current = model.get(K5KType.EFFECT_ALGORITHM);
			writeData(current, dataStream);

			// FX parameters
			for (final K5KType effectType : K5KType.EFFECTS) {
				current = model.get(effectType);
				writeData(current, dataStream);
			}

			// EQ parameters
			current = model.get(K5KType.EQ);
			writeData(current, dataStream);

			// skip drumMark
			dataStream.write(0);

			// Read Common parameters
			current = model.get(K5KType.COMMON);
			writeData(current, dataStream);

			// Read sources parameters

			// Initialize source
			final int sourceNb = current.getData(11);

			for (int i = 0; i < sourceNb; i++) {
				final AbstractK5KObject source = model.get(K5KType.SOURCES[i]);

				// Read source control parameters
				current = source.get(K5KType.SOURCE_CONTROL);
				writeData(current, dataStream);

				// Read source DCO parameters
				current = source.get(K5KType.DCO);
				writeData(current, dataStream);

				// DCF
				current = source.get(K5KType.DCF);
				writeData(current, dataStream);

				// DCA
				current = source.get(K5KType.DCA);
				writeData(current, dataStream);

				// LFO
				current = source.get(K5KType.LFO);
				writeData(current, dataStream);
			}

			for (int i = 0; i < sourceNb; i++) {
				// skip add Wave Kit checksum
				dataStream.write(0);

				final AbstractK5KObject source = model.get(K5KType.SOURCES[i]);

				// Harmonic Common
				current = source.get(K5KType.HARMONIC).get(K5KType.HARMONIC_COMMON);
				writeData(current, dataStream);

				// Formant Parameter
				final AbstractK5KObject formantFilter = source.get(K5KType.FORMANT_FILTER);
				current = formantFilter.get(K5KType.FORMANT_PARAMETER);
				writeData(current, dataStream);

				// Soft
				current = source.get(K5KType.HARMONIC).get(K5KType.SOFT);
				writeData(current, dataStream);

				// Loud
				current = source.get(K5KType.HARMONIC).get(K5KType.LOUD);
				writeData(current, dataStream);

				// Formant Band
				current = formantFilter.get(K5KType.FORMANT_BAND);
				writeData(current, dataStream);

				for (int j = 0; j < 64; j++) {
					for (int k = 0; k < K5KType.RATES.length; k++) {
						final AbstractK5KObject env = source.get(K5KType.HARMONIC).get(K5KType.ENVELOPE);
						current = env.get(K5KType.RATES[k]);
						dataStream.write(current.getData(j));

						current = env.get(K5KType.LEVELS[k]);

						final AbstractK5KObject loops = env.get(K5KType.LOOP);
						final Loops currentLoop = new Loops(loops);
						final int data = EnumLoop.getLevelToStore(current.getType(), current.getData(j), currentLoop.getLoopData(j));
						dataStream.write(data);
					}
				}

				// Loudness sense
				dataStream.write(0);
			}
		}
		return fileSupported;
	}

	private void writeData(final AbstractK5KObject model, final FileOutputStream dataStream) throws IOException {
		for (final Integer i : model.getData()) {
			dataStream.write(i.intValue());
		}
	}
}
