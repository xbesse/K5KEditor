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
package k5keditor.sysex;

import k5keditor.event.K5KObjectEvent;
import k5keditor.event.K5KObjectListener;
import k5keditor.model.AbstractK5KObject;
import xc.sound.midi.sysexmanager.SysexManager;
import xc.utils.XcLogger;

/**
 * 11 janv. 2005
 * 
 * @author xavier Besse e-mail : xbesse@wanadoo.fr homepage :
 *         http://perso.wanadoo.fr/xazahouse TODO create JavaDoc
 */
public final class K5KObjectMIDIListener implements K5KObjectListener {
	@Override
	public void dataChanged(final K5KObjectEvent event) {
		final AbstractK5KObject k5kObject = (AbstractK5KObject) event.getSource();
		final MessagePreparator messagePreparator = new MessagePreparator(event);
		k5kObject.accept(messagePreparator);

		try {
			final SysexManager manager = SysexManager.getInstance();
			final K5KSysexMessage message = messagePreparator.getMessage();

			if (message == null) {
				final StringBuffer eventMessage = new StringBuffer();
				eventMessage.append("No MIDI message available for : ");
				eventMessage.append(k5kObject.getType().toString());
				XcLogger.warn(K5KObjectMIDIListener.class, eventMessage.toString());
			}

			manager.send(message);
		} catch (final Exception ex) {
			XcLogger.error(K5KObjectMIDIListener.class, ex, ex.getMessage());
		}
	}
}
