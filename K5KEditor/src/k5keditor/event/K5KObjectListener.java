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

import java.util.EventListener;

/**
 * 11 janv. 2005
 * 
 * @author xavier Besse e-mail : xbesse@wanadoo.fr homepage :
 *         http://perso.wanadoo.fr/xazahouse TODO create JavaDoc
 */
public interface K5KObjectListener extends EventListener {
	void dataChanged(K5KObjectEvent event);
}
