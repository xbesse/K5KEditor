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
package k5keditor.model;

import java.io.File;
import java.io.IOException;

import k5keditor.event.K5KObjectListener;
import k5keditor.io.K5kLoader;
import k5keditor.io.K5kSaver;
import k5keditor.io.Ka1Saver;
import k5keditor.io.Ka1SyxLoader;
import k5keditor.io.WavLoader;
import k5keditor.sysex.K5KObjectMIDIListener;
import k5keditor.utils.Constant;
import xc.utils.XcLogger;

/**
 * 2010/04/22
 * 
 * @author xavier Besse
 * @version 1.0 This class constructs a Tone model, a Combi model and a
 *          temporary copy model for the tone model. It provides several methods
 *          to manage the different models. It is a Singleton, the unique
 *          instance is accessible from the {@link #getInstance()} method
 */
public final class ModelManager {
	private static AbstractK5KObject toneModel;
	private static AbstractK5KObject combiModel;
	private static AbstractK5KObject tempCopy;
	private final static K5KObjectListener MIDI_LISTENER = new K5KObjectMIDIListener();

	private ModelManager() {
	}

	/**
	 * Constructs a new Tone model. Initializes its data and adds a Midi
	 * Listener to each object.
	 */
	public void newToneModel() {
		constructToneModel();
		addListenerTosubtree(toneModel, MIDI_LISTENER);
		initializeToneData();
	}

	/**
	 * Constructs a new Combi model. Initializes its data and adds a Midi
	 * Listener to each object.
	 */
	public void newCombiModel() {
		constructCombiModel();
		addListenerTosubtree(combiModel, MIDI_LISTENER);
		initializeCombiData();
	}

	/**
	 * Constructs a Tone model
	 */
	private void constructToneModel() {
		toneModel = new K5KObjectComposite(K5KType.TONE);
		toneModel.addChild(new K5KObjectLeaf(K5KType.COMMON));
		toneModel.addChild(new K5KObjectLeaf(K5KType.EQ));
		toneModel.addChild(new K5KObjectLeaf(K5KType.EFFECT_ALGORITHM));

		for (final K5KType type : K5KType.EFFECTS) {
			toneModel.addChild(new K5KObjectLeaf(type));
		}

		for (final K5KType sourceType : K5KType.SOURCES) {
			final K5KObjectComposite envelope = new K5KObjectComposite(K5KType.ENVELOPE);
			for (final K5KType type : K5KType.LEVELS) {
				envelope.addChild(new K5KObjectLeaf(type));
			}
			for (final K5KType type : K5KType.RATES) {
				envelope.addChild(new K5KObjectLeaf(type));
			}
			envelope.addChild(new K5KObjectLeaf(K5KType.LOOP));

			final K5KObjectComposite harmonic = new K5KObjectComposite(K5KType.HARMONIC);
			harmonic.addChild(new K5KObjectLeaf(K5KType.SOFT));
			harmonic.addChild(new K5KObjectLeaf(K5KType.LOUD));
			harmonic.addChild(new K5KObjectLeaf(K5KType.HARMONIC_COMMON));
			harmonic.addChild(envelope);

			final K5KObjectComposite formantFilter = new K5KObjectComposite(K5KType.FORMANT_FILTER);
			formantFilter.addChild(new K5KObjectLeaf(K5KType.FORMANT_BAND));
			formantFilter.addChild(new K5KObjectLeaf(K5KType.FORMANT_PARAMETER));

			final K5KObjectComposite source = new K5KObjectComposite(sourceType);
			source.addChild(new K5KObjectLeaf(K5KType.DCA));
			source.addChild(new K5KObjectLeaf(K5KType.DCO));
			source.addChild(new K5KObjectLeaf(K5KType.DCF));
			source.addChild(new K5KObjectLeaf(K5KType.LFO));
			source.addChild(new K5KObjectLeaf(K5KType.SOURCE_CONTROL));
			source.addChild(harmonic);
			source.addChild(formantFilter);

			toneModel.addChild(source);
		}
	}

	/**
	 * Initializes Tone data from init.KA1.
	 */
	private void initializeToneData() {
		try {
			load(toneModel, new File(Constant.getDefaultTone()));
		} catch (final IOException ex) {
			XcLogger.fatal(ModelManager.class, ex, "Can not initialize TONE :");
		}
	}

	/**
	 * Constructs a new Combi model.
	 *
	 * @throws UnsupportedOperationException
	 *             because Combi mode is not implemented
	 */
	private void constructCombiModel() {
		throw new UnsupportedOperationException("Combi mode is not implemented");
	}

	/**
	 * Initializes Combi data.
	 *
	 * @throws UnsupportedOperationException
	 *             because Combi mode is not implemented
	 */
	private void initializeCombiData() {
		throw new UnsupportedOperationException("Combi mode is not implemented");
	}

	/**
	 * Adds the given listener to the given object and all its children.
	 * 
	 * @param model
	 *            - the object
	 * @param listener
	 *            - the listener
	 */
	private void addListenerTosubtree(final AbstractK5KObject model, final K5KObjectListener listener) {
		model.addK5KObjectListener(listener);

		for (final AbstractK5KObject child : model.getChildren()) {
			addListenerTosubtree(child, listener);
		}
	}

	private static class SingletonHolder {
		public static final ModelManager INSTANCE = new ModelManager();
	}

	/**
	 * Returns the unique instance of the Model manager
	 * 
	 * @return the unique instance
	 */
	public static ModelManager getInstance() {
		return SingletonHolder.INSTANCE;
	}

	/**
	 * Returns the root object of the tone model. If there is no tone model,
	 * creates a new one and returns it.
	 * 
	 * @return the root object of the tone model
	 */
	public AbstractK5KObject getToneModel() {
		if (toneModel == null) {
			newToneModel();
		}
		return toneModel;
	}

	/**
	 * Returns the first object of the given type in the given source subTree.
	 * Returns a NULLK5KObject if there is no corresponding object.
	 * 
	 * @param source
	 *            - the source
	 * @param type
	 *            - the object type to search for
	 * @return the searched object
	 */
	public AbstractK5KObject findFirst(final K5KType source, final K5KType type) {
		if (toneModel == null) {
			newToneModel();
		}
		final AbstractK5KObject subTree = toneModel.get(source);

		return findFirst(subTree, type);
	}

	/**
	 * Returns the first object of the given type from the given object subtree.
	 * Returns a NULLK5KObject if there is no corresponding object.
	 * 
	 * @param current
	 *            - the root element of the subtree to search from
	 * @param type
	 *            - the object type to search
	 * @return the searched object.
	 */
	private AbstractK5KObject findFirst(final AbstractK5KObject current, final K5KType type) {
		AbstractK5KObject toReturn = current.get(type);

		if (toReturn.equals(NullK5KObject.getInstance())) {
			for (final AbstractK5KObject child : current.getChildren()) {
				toReturn = findFirst(child, type);

				if (!toReturn.equals(NullK5KObject.getInstance())) {
					break;
				}
			}
		}
		return toReturn;
	}

	/**
	 * Returns the root object of the tone model. If there is no combi model,
	 * creates a new one and returns it.
	 * 
	 * @return the root object of the combi model
	 */
	public AbstractK5KObject getCombiModel() {
		if (combiModel == null) {
			newCombiModel();
		}
		return combiModel;
	}

	/**
	 * Creates a local copy of the given object Returns a NullPointerException
	 * if the given object is null.
	 * 
	 * @param model
	 *            - the object to copy
	 */
	public void copy(final AbstractK5KObject model) {
		final Copier copier = new Copier();
		model.accept(copier);
		tempCopy = copier.getResult();
	}

	/**
	 * Paste the current copy in the buffer to the given object. Returns a
	 * NullPointerException if the given object is null and a copy is present. Returns a
	 * K5KObjectException if the source and the destination does not have the
	 * same type. Does nothing if no object has been copied.
	 * 
	 * @param model
	 *            - the destination object
	 */
	public void pasteTo(final AbstractK5KObject model) throws K5KObjectException {
		if (tempCopy == null) {
			XcLogger.debug(ModelManager.class, "Paste ignored because no object has been copied");
			return;
		}

		final K5KType tempCopyType = tempCopy.getType().getType();
		final K5KType objectType = model.getType().getType();

		if (!tempCopyType.equals(objectType)) {
			final String errorMessage = "Can not copy object of type : " + tempCopyType + " to " + objectType;
			throw new K5KObjectException(errorMessage);
		}

		model.cleanup();

		model.accept(new Paster(tempCopy));
	}

	/**
	 * Loads the given file. It can be ka1 wav file or a single harmonic file
	 * 
	 * @param file
	 *            - the file to load
	 * @throws IOException
	 */
	public void load(final AbstractK5KObject destination, final File file) throws IOException {
		// TODO finish this method
		if (new Ka1SyxLoader().ioAction(destination, file)) {
			return;
		}
		if (new WavLoader().ioAction(destination, file)) {
			return;
		}
		if (new K5kLoader().ioAction(destination, file)) {
			return;
		}
	}

	/**
	 * Saves the given file. It must be a ka1 file
	 * 
	 * @param file
	 *            - the file to load
	 * @throws IOException
	 */
	public void save(final AbstractK5KObject destination, final File file) throws IOException {
		file.createNewFile();
		if (new Ka1Saver().ioAction(destination, file)) {
			return;
		}
		if (new K5kSaver().ioAction(destination, file)) {
			return;
		}
	}

	/**
	 * Returns the source of the given object
	 * 
	 * @param model
	 *            - the object from which we want to know the source
	 * @return the source number of the given object. Returns -1 if the given
	 *         object is null.
	 */
	public int getSource(final AbstractK5KObject model) {
		final K5KType type = model.getType();
		int source;

		if (type.getType() == K5KType.SOURCE) {
			source = type.getIndex();
		} else if (type == K5KType.NULL) {
			source = -1;
		} else {
			source = getSource(model.getParent());
		}
		return source;
	}
}
