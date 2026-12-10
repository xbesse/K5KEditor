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
import java.util.List;

public final class SoundCategoryFactory {
	final private List<SoundCategory> soundCategory = new ArrayList<SoundCategory>();

	public SoundCategoryFactory() {
		final SoundCategory bass = new SoundCategory("Bass");
		final SoundCategory piano = new SoundCategory("Piano");
		final SoundCategory string = new SoundCategory("String");
		final SoundCategory pad = new SoundCategory("Pad");
		final SoundCategory brass = new SoundCategory("Brass");
		final SoundCategory woodWind = new SoundCategory("WoodWind");

		soundCategory.add(bass);
		soundCategory.add(piano);
		soundCategory.add(string);
		soundCategory.add(pad);
		soundCategory.add(brass);
		soundCategory.add(woodWind);
	}

	public SoundCategory[] getSoundCategories() {
		final SoundCategory[] toReturn = new SoundCategory[soundCategory.size()];
		return soundCategory.toArray(toReturn);
	}
}
