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

/**
 * 2010/04/22
 * 
 * @author xavier Besse
 * @version 1.0 This the leaf part of the K5KObject composite design pattern.
 *          The main goal of this pattern is to create the synth data structure.
 *          This special object class permits to retrieve the defined data
 *          "type".
 */
final class K5KObjectLeaf extends AbstractK5KObject {

	/**
	 * @see AbstractK5KObject#K5KObject()
	 */
	K5KObjectLeaf() {
		super();
	}

	/**
	 * @see AbstractK5KObject#K5KObject(K5KType)
	 */
	K5KObjectLeaf(final K5KType type) {
		super(type);
	}

	@Override
	public AbstractK5KObject get(final K5KType type) {
		return NullK5KObject.getInstance();
	}

	@Override
	protected void addChild(final AbstractK5KObject k5kObject) {
		// Does absolutely nothing
	}

	@Override
	public Collection<AbstractK5KObject> getChildren() {
		return new ArrayList<AbstractK5KObject>();
	}
}
