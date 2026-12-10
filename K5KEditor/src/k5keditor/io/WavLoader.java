package k5keditor.io;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.UnsupportedAudioFileException;

import k5keditor.model.AbstractK5KObject;
import k5keditor.model.decorator.Series;
import k5keditor.utils.K5KMath;
import k5keditor.utils.K5KUtil;
import xc.utils.XcLogger;

public class WavLoader extends AbstractFileIO {
	@Override
	public boolean ioAction(final AbstractK5KObject model, final File file) throws FileNotFoundException, IOException {
		final Series serie = new Series(model);
		final int maxValue = serie.getMaxValue();
		boolean fileSupported = false;

		if (isFileSuffixedBy(file, "wav") && maxValue != 0) {
			fileSupported = true;

			AudioInputStream audioInputStream = null;
			try {
				audioInputStream = AudioSystem.getAudioInputStream(file);
			} catch (final UnsupportedAudioFileException e) {
				XcLogger.error(this.getClass(), e);
			}

			final AudioFormat format = audioInputStream.getFormat();
			final byte[] audioBytes = new byte[(int) (audioInputStream.getFrameLength() * format.getFrameSize())];

			int[] audioData = null;

			audioInputStream.read(audioBytes);

			if (format.getSampleSizeInBits() == 16) {
				final int nlengthInSamples = audioBytes.length / 2;
				audioData = new int[nlengthInSamples];

				if (format.isBigEndian()) {
					for (int i = 0; i < nlengthInSamples; i++) {
						/* First byte is MSB (high order) */
						final int MSB = audioBytes[2 * i];
						/* Second byte is LSB (low order) */
						final int LSB = audioBytes[2 * i + 1];
						audioData[i] = MSB << 8 | 255 & LSB;
					}
				} else {
					for (int i = 0; i < nlengthInSamples; i++) {
						/* First byte is LSB (low order) */
						final int LSB = audioBytes[2 * i];
						/* Second byte is MSB (high order) */
						final int MSB = audioBytes[2 * i + 1];
						audioData[i] = MSB << 8 | 255 & LSB;
					}
				}
			} else if (format.getSampleSizeInBits() == 8) {

				audioData = new int[audioBytes.length];

				if (format.getEncoding().toString().startsWith("PCM_SIGN")) {
					for (int i = 0; i < audioBytes.length; i++) {
						audioData[i] = audioBytes[i] - 128;
					}
				} else {
					System.arraycopy(audioBytes, 0, audioData, 0, audioBytes.length);
				}
			}

			int harm = 128;
			final double[] basicData = K5KMath.hcExtractor(audioData, harm);
			final int[] data = K5KMath.getAbsoluteScale(maxValue, basicData);
			K5KUtil.applyHarmonics(data, model);
		}
		return fileSupported;
	}
}
