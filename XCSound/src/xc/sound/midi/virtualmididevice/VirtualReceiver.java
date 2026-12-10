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

package xc.sound.midi.virtualmididevice;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

import javax.sound.midi.MidiMessage;
import javax.sound.midi.Receiver;

/**
 * A Virtual MIDI receiver for testing purpose
 * 
 * @author Xavier Besse.
 * @version 1.0.0
 */
public final class VirtualReceiver implements Receiver {
	private final BlockingQueue<QueueElement> messageBuffer = new LinkedBlockingQueue<QueueElement>();
	private boolean available = true;

	private final class QueueElement {
		private MidiMessage message = null;

		private MidiMessage getMessage() {
			return message;
		}

		private void setMessage(final MidiMessage message) {
			this.message = message;
		}
	}

	public void close() {
		available = false;
	}

	public boolean isOpen() {
		return available;
	}

	protected void open() {
		available = true;
	}

	public void send(final MidiMessage message, final long timeStamp) {
		final QueueElement element = new QueueElement();
		element.setMessage(message);
		messageBuffer.offer(element);
	}

	public void clearMessageBuffer() {
		messageBuffer.clear();
	}

	public int getMessages() {
		return messageBuffer.size();
	}

	public MidiMessage take() throws InterruptedException {
		return messageBuffer.take().getMessage();
	}
}