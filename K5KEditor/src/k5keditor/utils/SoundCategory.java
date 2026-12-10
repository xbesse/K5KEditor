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

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class SoundCategory {
	private final String name;
	private SoundCategory parent;
	private final List<SoundCategory> subCategory = new ArrayList<SoundCategory>();

	SoundCategory(final String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return Constant.getI18n(name);
	}

	public SoundCategory getParent() {
		return parent;
	}

	private void setParent(final SoundCategory parent) {
		this.parent = parent;
	}

	public Iterator<SoundCategory> iterator() {
		return subCategory.iterator();
	}

	public void add(final SoundCategory category) {
		category.setParent(this);
		subCategory.add(category);
	}
}