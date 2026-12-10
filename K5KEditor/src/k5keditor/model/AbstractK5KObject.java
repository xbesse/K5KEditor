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

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import k5keditor.event.K5KObjectEvent;
import k5keditor.event.K5KObjectListener;

/**
 * 2010/04/22
 * 
 * @author xavier Besse
 * @version 1.0 This is the base class for all synth objects. It is part of a
 *          Composite design pattern. The main goal of this pattern is to create
 *          the synth data structure. This special object class permits to
 *          retrieve the defined data "type".
 */
abstract public class AbstractK5KObject {
	private final List<K5KObjectListener> listeners = new ArrayList<K5KObjectListener>();
	private final List<Integer> data = new ArrayList<Integer>();
	private K5KType type;
	private AbstractK5KObject parent = NullK5KObject.getInstance();

	/**
	 * The default constructor is necessary. It permits to use method
	 * newInstance()
	 */
	AbstractK5KObject() {
		type = K5KType.NULL;
	}

	/**
	 * Constructs a new K5KObject of the specified type.
	 * 
	 * @param type
	 *            - the special type of this object.
	 */
	AbstractK5KObject(final K5KType type) {
		this.type = type;
	}

	/**
	 * @param index
	 *            - the index of the data.
	 * @return the value of the data at the given index
	 */
	public Integer getData(final int index) {
		return data.get(index);
	}

	/**
	 * @return an integer array representing a copy of the object data.
	 */
	public Integer[] getData() {
		final Integer[] toReturn = new Integer[data.size()];
		return data.toArray(toReturn);
	}

	/**
	 * Sets a new value to the given index and informs all listeners that a data
	 * has changed.
	 * 
	 * @param index
	 *            - the index of the data.
	 * @param value
	 *            - the new data value.
	 */
	public void setData(final int index, final Integer value) {

		int nextValue = value;
		if (nextValue < 0) {
			nextValue = 0;
		}

		if (index < data.size()) {
			data.set(index, nextValue);
		} else {
			data.add(nextValue);
		}

		fireDataChanged(index);
	}

	/**
	 * Replaces the data by the given integer array. The listeners are NOT
	 * informed by this modification.
	 * 
	 * @param nuData
	 *            - the new data.
	 */
	final protected void setData(final Integer[] nuData) {
		data.clear();

		for (final Integer currentValue : nuData) {
			data.add(currentValue);
		}
	}

	/**
	 * Returns the number of element in this K5KObject
	 * 
	 * @return the size
	 */
	public int size() {
		return data.size();
	}

	/**
	 * @return the type of this object.
	 */
	public K5KType getType() {
		return type;
	}

	/**
	 * @param type
	 *            - the new type of this object.
	 */
	protected void setType(final K5KType type) {
		this.type = type;
	}

	/**
	 * 
	 * @return the parent of this object in the composite objects tree.
	 */
	protected final AbstractK5KObject getParent() {
		return parent;
	}

	/**
	 * 
	 * @param parent
	 *            - the parent of this object.
	 */
	protected final void setParent(final AbstractK5KObject parent) {
		this.parent = parent;
	}

	/**
	 * Adds a new listener to this object. A listener is informed each time a
	 * data has changed.
	 * 
	 * @param listener
	 *            - a new listener
	 */
	public final void addK5KObjectListener(final K5KObjectListener listener) {
		listeners.add(listener);
	}

	/**
	 * Removes the given listener from the listeners list of this object. The
	 * given listener will no longer be informed if a data has changed.
	 * 
	 * @param listener
	 *            - the listener to remove.
	 */
	public final void removeK5KObjectListener(final K5KObjectListener listener) {
		listeners.remove(listener);
	}

	/**
	 * Informs each listeners that the data at the given index has changed.
	 * 
	 * @param index
	 *            - the index of the changed data
	 */
	private final void fireDataChanged(final int index) {
		for (final K5KObjectListener l : listeners) {
			l.dataChanged(new K5KObjectEvent(this, index));
		}
	}

	/**
	 * Permits to the given visitor to visit this object. See the Visitor Design
	 * Pattern to understand what does this mean.
	 * 
	 * @param visitor
	 *            - the visitor
	 */
	public void accept(final AbstractVisitor visitor) {
		visitor.visit(this);
	}

	public final void cleanup() {
		data.clear();

		for (final AbstractK5KObject child : getChildren()) {
			child.cleanup();
		}
	}

	/**
	 * Returns the object that correspond to the given type. Returns a
	 * NULLK5KObject if there is no direct child of the searched type
	 * 
	 * @param type
	 *            - the type of the searched object.
	 * @return the searched object.
	 */
	abstract public AbstractK5KObject get(K5KType type);

	/**
	 * Returns a collection of K5KObject representing the child of this object
	 * 
	 * @return a collection of K5KObject representing the child of this object
	 */
	abstract public Collection<AbstractK5KObject> getChildren();

	/**
	 * Adds a new child to this object.
	 * 
	 * @param k5kObject
	 *            - the child to add.
	 */
	protected abstract void addChild(AbstractK5KObject k5kObject);

	/**
	 * @return the object type.
	 */
	@Override
	public String toString() {
		return type.toString();
	}
}
