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

import java.util.Collection;

/**
 * 2010/04/22
 * 
 * @author xavier Besse
 * @version 1.0 This is the decorator part of the K5KObject composite pattern.
 *          The base structure of the K5KObject composite pattern allows the
 *          direct manipulation of the data without any control. The goal of the
 *          decorator is to provide a way to edit complexes data such as string,
 *          bounded values, ...
 */
public class K5KObjectDecorator extends AbstractK5KObject {
	protected AbstractK5KObject packed;

	/**
	 * Create a new K5KObject that encapsulate the given object.
	 * 
	 * @param packed
	 *            - the K5KObject to encapsulate
	 */
	public K5KObjectDecorator(final AbstractK5KObject packed) {
		super(packed.getType());
		this.packed = packed;
	}

	@Override
	public final AbstractK5KObject get(final K5KType type) {
		return packed.get(type);
	}

	@Override
	public final Collection<AbstractK5KObject> getChildren() {
		return packed.getChildren();
	}

	@Override
	public Integer getData(final int index) {
		return packed.getData(index);
	}

	@Override
	public Integer[] getData() {
		return packed.getData();
	}

	@Override
	public void setData(final int index, final Integer value) {
		packed.setData(index, value);
	}

	@Override
	public final K5KType getType() {
		return packed.getType();
	}

	@Override
	public final void accept(final AbstractVisitor visitor) {
		packed.accept(visitor);
	}

	@Override
	protected final void addChild(final AbstractK5KObject k5kObject) {
		packed.addChild(k5kObject);
	}
}
