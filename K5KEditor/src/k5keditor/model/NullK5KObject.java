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
 * @version 1.0 This class is part of the K5KObject model. It is a singleton
 *          that does absolutely nothing. Its goal is to provide a end to the
 *          model tree.
 */
final public class NullK5KObject extends AbstractK5KObject {
	private final static NullK5KObject INSTANCE = new NullK5KObject();

	private NullK5KObject() {
		super();
	}

	/**
	 * Returns the unique instance of the NullK5KObject
	 * 
	 * @return the unique instance
	 */
	public static AbstractK5KObject getInstance() {
		return INSTANCE;
	}

	/**
	 * Returns an empty array.
	 */
	@Override
	public Collection<AbstractK5KObject> getChildren() {
		return new ArrayList<AbstractK5KObject>();
	}

	/**
	 * Returns itself
	 */
	@Override
	public AbstractK5KObject get(final K5KType type) {
		return this;
	}

	/**
	 * does nothing
	 */
	@Override
	protected void addChild(final AbstractK5KObject k5kObject) {
		// Does absolutely nothing
	}
}