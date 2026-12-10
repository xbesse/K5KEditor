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
package k5keditor.controler;

import java.util.ArrayList;
import java.util.List;

import k5keditor.model.K5KType;
import k5keditor.utils.SoundCategory;

public final class LibraryManager {
	private final static List<Info> LIBRARY = new ArrayList<Info>();

	private LibraryManager() {
	}

	public static void load(Info info) {
		// TODO : Finir cette methode
	}

	public static void save(final K5KType type, final String name, final SoundCategory category) {
		final Info info = new Info();
		info.type = type;
		info.name = name;
		info.category = category;

		LIBRARY.add(info);
	}

	public static void delete() {

	}

	public static class Info {
		private String name;
		private K5KType type;
		private SoundCategory category;

		private Info() {
		}

		public String getName() {
			return name;
		}

		public K5KType getType() {
			return type;
		}

		public SoundCategory getCategory() {
			return category;
		}

		public void setCategory(SoundCategory category) {
			this.category = category;
		}
	}
}
