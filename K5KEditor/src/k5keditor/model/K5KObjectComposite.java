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
import java.util.HashMap;
import java.util.Map;

/**
 * 2010/04/22
 * 
 * @author xavier Besse
 * @version 1.0 This the composite part of the K5KObject composite design
 *          pattern. The main goal of this pattern is to create the synth data
 *          structure. This special object class permits to retrieve the defined
 *          data "type".
 */
final class K5KObjectComposite extends AbstractK5KObject {
	private final Map<K5KType, AbstractK5KObject> component = new HashMap<K5KType, AbstractK5KObject>();

	/**
	 * @see AbstractK5KObject#K5KObject()
	 */
	K5KObjectComposite() {
		super();
	}

	/**
	 * @see AbstractK5KObject#K5KObject(K5KType)
	 */
	K5KObjectComposite(final K5KType type) {
		super(type);
	}

	@Override
	protected void addChild(final AbstractK5KObject k5kObject) {
		k5kObject.setParent(this);
		component.put(k5kObject.getType(), k5kObject);
	}

	@Override
	public AbstractK5KObject get(final K5KType type) {
		AbstractK5KObject objectToReturn = component.get(type);

		if (objectToReturn == null) {
			objectToReturn = NullK5KObject.getInstance();
		}

		return objectToReturn;
	}

	@Override
	public Collection<AbstractK5KObject> getChildren() {
		final Collection<AbstractK5KObject> nuCollection = new ArrayList<AbstractK5KObject>();
		for (final AbstractK5KObject o : component.values()) {
			nuCollection.add(o);
		}
		return nuCollection;
	}
}