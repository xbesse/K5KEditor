/*
 * SysexSystem.java - V1.0
 * xavier BESSE ( xbesse@wanadoo.fr )
 *
 * This program is free software; you can redistribute it and/or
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

import javax.sound.midi.SysexMessage;

import k5keditor.utils.Constant;

public final class K5KSysexMessage extends SysexMessage {
	K5KSysexMessage() {
		super(new byte[14]);
		length = 14;
		data[0] = (byte) SYSTEM_EXCLUSIVE;
		data[1] = 0x40;
		data[2] = (byte) Constant.MIDI_CHANNEL;
		data[3] = 0x10;
		data[4] = 0x00;
		data[5] = 0x0A;
		data[13] = (byte) SPECIAL_SYSTEM_EXCLUSIVE;
	}

	public byte getMidiChannel() {
		return data[2];
	}

	protected void setSub1(final byte value) {
		data[6] = value;
	}

	public byte getSub1() {
		return data[6];
	}

	protected void setSub2(final byte value) {
		data[7] = value;
	}

	public byte getSub2() {
		return data[7];
	}

	protected void setSub3(final byte value) {
		data[8] = value;
	}

	public byte getSub3() {
		return data[8];
	}

	protected void setSub4(final byte value) {
		data[9] = value;
	}

	public byte getSub4() {
		return data[9];
	}

	protected void setSub5(final byte value) {
		data[10] = value;
	}

	public byte getSub5() {
		return data[10];
	}

	protected void setDataHi(final byte value) {
		data[11] = value;
	}

	public byte getDataHi() {
		return data[11];
	}

	protected void setDataLo(final byte value) {
		data[12] = value;
	}

	public byte getDataLo() {
		return data[12];
	}

	@Override
	public int getStatus() {
		return data[0];
	}
}
