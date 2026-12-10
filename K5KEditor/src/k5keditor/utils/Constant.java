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
package k5keditor.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.ResourceBundle;

import xc.utils.XcLogger;

public final class Constant {
	public final static ResourceBundle RESOURCE = ResourceBundle.getBundle("k5keditor.i18n.i18n");
	public final static String USERDIR = System.getProperty("user.dir");
	public final static String LIBRARY = USERDIR + "/" + getI18n("libraryDirectory");
	public final static String DATADIR = USERDIR + "/data";
	public final static String ANALOG_WAVEFORM_DIR = DATADIR + "/analogwaveform";
	public final static int MAX_HARMONIC_VALUE = 127 * 100;
	public final static String LOG_FILE = USERDIR + "/k5keditor.log";
	private static String LAST_DIRECTORY = null;
	private static final String PROP_FILE = USERDIR + "/k5keditor.properties";
	private static final Properties PROPERTIES = new Properties();
	private static boolean PROPERTIES_LOADED = false;

	public static int MIDI_CHANNEL;

	private Constant() {
	}

	public static String getI18n(final String key) {
		return RESOURCE.getString(key);
	}

	public static String getProp(final String key) {
		synchronized (PROPERTIES) {
			loadProperties();
			return PROPERTIES.getProperty(key);
		}
	}

	private static void loadProperties() {
		if (!PROPERTIES_LOADED) {
			try (final FileInputStream inputStream = new FileInputStream(PROP_FILE)) {
				PROPERTIES.load(inputStream);
			} catch (final FileNotFoundException e) {
				XcLogger.fatal(Constant.class, e, getI18n("FileOpenException"));
			} catch (final IOException e) {
				XcLogger.fatal(Constant.class, e, getI18n("FileOpenException"));
			}
			PROPERTIES_LOADED = true;
		}
	}

	public static void setProp(final String key, final String value) {
		synchronized (PROPERTIES) {
			loadProperties();
			PROPERTIES.setProperty(key, value);
			try (final FileOutputStream outputStream = new FileOutputStream(PROP_FILE)) {
				PROPERTIES.store(outputStream, null);
			} catch (final FileNotFoundException e) {
				XcLogger.fatal(Constant.class, e, getI18n("FileOpenException"));
			} catch (final IOException e) {
				XcLogger.fatal(Constant.class, e, getI18n("FileOpenException"));
			}
		}
	}

	public static String[] getAnalogWaveformList() {
		final File directory = new File(ANALOG_WAVEFORM_DIR);
		return directory.list();
	}

	public static String getLastDirectory() {
		String lastDirectory = null;

		if (LAST_DIRECTORY != null) {
			lastDirectory = LAST_DIRECTORY;
		} else {
			lastDirectory = USERDIR;
		}

		return lastDirectory;
	}

	public static void setLastDirectory(final File lastDirectory) {
		
		File current = lastDirectory;
		
		while(current.isFile()) {
			current = current.getParentFile();
		}
			LAST_DIRECTORY = current.getPath();
	}

	public static void setMidiChanel(final int channel) {
		MIDI_CHANNEL = channel;
		setProp("midiChannel", Integer.toString(MIDI_CHANNEL));
	}

	public static int getMidiChanel() {
		MIDI_CHANNEL = Integer.parseInt(getProp("midiChannel"));
		return MIDI_CHANNEL;
	}

	public static String getDefaultTone() {
		return USERDIR + "/" + getProp("defaultTone");
	}

	public static String getDefaultSource() {
		return USERDIR + "/" + getProp("defaultSource");
	}
}
