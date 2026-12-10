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
package k5keditor.command;

public enum CommandName {
	EDIT_VALUE(), EFFECT_ALGORITHM(), COMMON(), TONE(), ENVELOPE(), LOOP(), HARMONIC(), HARMONIC_COMMON(), LOUD(), SOFT(), FORMANT_BAND(), FORMANT_FILTER(), FORMANT_PARAMETER(), SOURCE_CONTROL(), DCA(), DCO(), DCF(), LFO(), NULL();

	public @Override
	String toString() {
		return name();
	}
}