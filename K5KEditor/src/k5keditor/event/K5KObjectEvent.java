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
package k5keditor.event;

import java.util.EventObject;

import k5keditor.model.AbstractK5KObject;

/**
 * 11 janv. 2005
 * 
 * @author xavier Besse e-mail : xbesse@wanadoo.fr homepage :
 *         http://perso.wanadoo.fr/xazahouse TODO create JavaDoc
 */
public final class K5KObjectEvent extends EventObject {
	private static final long serialVersionUID = 1;
	final private int index;

	public K5KObjectEvent(final AbstractK5KObject source, final int index) {
		super(source);
		this.index = index;
	}

	public int getIndex() {
		return index;
	}
}