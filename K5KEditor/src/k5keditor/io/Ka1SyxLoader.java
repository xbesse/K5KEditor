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
package k5keditor.io;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.K5KType;
import k5keditor.model.decorator.EnumLoop;
import k5keditor.model.decorator.Loops;

public final class Ka1SyxLoader extends AbstractFileIO {

	@Override
	public boolean ioAction(final AbstractK5KObject model, final File file) throws FileNotFoundException, IOException {
		boolean fileSupported = false;
		if ((isFileSuffixedBy(file, "ka1") || isFileSuffixedBy(file, "syx")) && model.getType() == K5KType.TONE) {
			fileSupported = true;

			model.cleanup();

			final FileInputStream dataStream = new FileInputStream(file);
			AbstractK5KObject current = null;
			int datalength = 0;

			// skip sysex data
			if (isFileSuffixedBy(file, "syx")) {
				dataStream.skip(9);
			}

			// skip checksum
			dataStream.skip(1);

			// Read FX algorithm
			current = model.get(K5KType.EFFECT_ALGORITHM);
			datalength = 1;
			readData(current, datalength, dataStream);

			// Read FX parameters
			for (final K5KType effectType : K5KType.EFFECTS) {
				current = model.get(effectType);
				datalength = 6;
				readData(current, datalength, dataStream);
			}

			// Read EQ parameters
			current = model.get(K5KType.EQ);
			datalength = 7;
			readData(current, datalength, dataStream);

			// skip drumMark
			dataStream.skip(1);

			// Read Common parameters
			current = model.get(K5KType.COMMON);
			datalength = 42;
			readData(current, datalength, dataStream);

			// Read sources parameters

			// Initialize source
			final int sourceNb = current.getData(11);

			for (int i = 0; i < sourceNb; i++) {
				final AbstractK5KObject source = model.get(K5KType.SOURCES[i]);

				// Read source control parameters
				current = source.get(K5KType.SOURCE_CONTROL);
				datalength = 28;
				readData(current, datalength, dataStream);

				// Read source DCO parameters
				current = source.get(K5KType.DCO);
				datalength = 12;
				readData(current, datalength, dataStream);
				// Force ADD
				current.setData(0, 127);
				current.setData(1, 7);

				// DCF
				current = source.get(K5KType.DCF);
				datalength = 20;
				readData(current, datalength, dataStream);

				// DCA
				current = source.get(K5KType.DCA);
				datalength = 15;
				readData(current, datalength, dataStream);

				// LFO
				current = source.get(K5KType.LFO);
				datalength = 11;
				readData(current, datalength, dataStream);
			}

			for (int i = 0; i < sourceNb; i++) {
				// skip add Wave Kit checksum
				dataStream.skip(1);

				final AbstractK5KObject source = model.get(K5KType.SOURCES[i]);

				// Harmonic Common
				current = source.get(K5KType.HARMONIC).get(K5KType.HARMONIC_COMMON);
				datalength = 19;
				readData(current, datalength, dataStream);
				// Force NON Morf
				current.setData(0, 0);

				// Formant Parameter
				final AbstractK5KObject formantFilter = source.get(K5KType.FORMANT_FILTER);
				current = formantFilter.get(K5KType.FORMANT_PARAMETER);
				datalength = 17;
				readData(current, datalength, dataStream);

				// Soft
				current = source.get(K5KType.HARMONIC).get(K5KType.SOFT);
				datalength = 64;
				readData(current, datalength, dataStream);

				// Loud
				current = source.get(K5KType.HARMONIC).get(K5KType.LOUD);
				datalength = 64;
				readData(current, datalength, dataStream);

				// Formant Band
				current = formantFilter.get(K5KType.FORMANT_BAND);
				datalength = 128;
				readData(current, datalength, dataStream);

				for (int j = 0; j < 64; j++) {
					for (int k = 0; k < K5KType.RATES.length; k++) {
						final AbstractK5KObject env = source.get(K5KType.HARMONIC).get(K5KType.ENVELOPE);
						final AbstractK5KObject rate = env.get(K5KType.RATES[k]);
						rate.setData(j, dataStream.read());

						final AbstractK5KObject level = env.get(K5KType.LEVELS[k]);
						level.setData(j, dataStream.read());
					}
				}

				final AbstractK5KObject env = source.get(K5KType.HARMONIC).get(K5KType.ENVELOPE);
				final AbstractK5KObject levels1 = env.get(K5KType.LEVELS[1]);
				final AbstractK5KObject levels2 = env.get(K5KType.LEVELS[2]);
				final AbstractK5KObject loops = env.get(K5KType.LOOP);
				final Loops currentLoop = new Loops(loops);

				for (int j = 0; j < 64; j++) {
					currentLoop.setData(j, EnumLoop.getLoopFromKa1(levels1.getData(j), levels2.getData(j)));
				}

				for (int k = 0; k < levels1.size(); k++) {
					levels1.setData(k, EnumLoop.getlevelToDisplay(levels1.getData(k)));
					levels2.setData(k, EnumLoop.getlevelToDisplay(levels2.getData(k)));
				}

				// Loudness sense
				dataStream.skip(1);
			}
		}
		return fileSupported;
	}

	private void readData(final AbstractK5KObject model, final int dataLength, final FileInputStream dataStream) throws IOException {
		final int zeroSift = 0;
		readShiftedData(model, zeroSift, dataLength, dataStream);
	}

	private void readShiftedData(final AbstractK5KObject model, final int shift, final int dataLength, final FileInputStream dataStream)
			throws IOException {
		for (int i = shift; i < dataLength; i++) {
			model.setData(i, dataStream.read());
		}
	}
}
