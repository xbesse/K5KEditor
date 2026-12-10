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
import k5keditor.model.AbstractK5KObject;
import k5keditor.model.AbstractVisitor;
import k5keditor.model.ModelManager;

public class MessagePreparator extends AbstractVisitor {
	private final K5KObjectEvent event;
	private K5KSysexMessage message = null;
	private final int DATAHI_DEFAULT = 0;

	public MessagePreparator(final K5KObjectEvent event) {
		super();
		this.event = event;
	}

	@Override
	public void visitCommon(final AbstractK5KObject object) {
		final int index = event.getIndex();
		final Integer value = object.getData(index);

		message = new K5KSysexMessage();
		message.setSub1((byte) 0x01);
		message.setSub2((byte) 0x00);
		message.setSub3((byte) 0x00);
		message.setSub4((byte) 0x00);
		message.setSub5((byte) index);
		message.setDataHi((byte) 0x00);
		message.setDataLo(value.byteValue());
	}

	@Override
	protected void visitEq(final AbstractK5KObject model) {
		final int index = event.getIndex();
		final Integer value = model.getData(index);

		message = new K5KSysexMessage();
		message.setSub1((byte) 0x03);
		message.setSub2((byte) 0x01);
		message.setSub3((byte) 0x00);
		message.setSub4((byte) 0x00);
		message.setSub5((byte) index);
		message.setDataHi((byte) 0x00);
		message.setDataLo(value.byteValue());
	}

	@Override
	protected void visitEffectAlgorithm(final AbstractK5KObject model) {
		final int index = event.getIndex();
		final Integer value = model.getData(index);

		message = new K5KSysexMessage();
		message.setSub1((byte) 0x03);
		message.setSub2((byte) 0x00);
		message.setSub3((byte) 0x00);
		message.setSub4((byte) 0x00);
		message.setSub5((byte) 0x00);
		message.setDataHi((byte) 0x00);
		message.setDataLo(value.byteValue());
	}

	@Override
	protected void visitEffect(final AbstractK5KObject model) {
		final int index = event.getIndex();
		final Integer value = model.getData(index);

		final int type = model.getType().getIndex() + 1;

		message = new K5KSysexMessage();
		message.setSub1((byte) 0x03);
		message.setSub2((byte) 0x00);
		message.setSub3((byte) type);
		message.setSub4((byte) 0x00);
		message.setSub5((byte) index);
		message.setDataHi((byte) 0x00);
		message.setDataLo(value.byteValue());
	}

	@Override
	protected void visitLevel(final AbstractK5KObject model) {
		final int parameter = model.getType().getIndex() * 2 + 1;
		prepareHarmonicEnvelope(model, parameter);
	}

	@Override
	protected void visitRate(AbstractK5KObject model) {
		final int parameter = model.getType().getIndex() * 2;
		prepareHarmonicEnvelope(model, parameter);
	}

	@Override
	protected void visitLoop(AbstractK5KObject model) {
		final int parameter = 8;
		prepareHarmonicEnvelope(model, parameter);
	}

	@Override
	protected void visitSoft(AbstractK5KObject model) {
		visitSoftLoud(model, 0x41);
	}

	@Override
	protected void visitLoud(AbstractK5KObject model) {
		visitSoftLoud(model, 0x42);
	}

	private void visitSoftLoud(AbstractK5KObject model, int sub2) {
		final int index = event.getIndex();
		final Integer value = model.getData(index);

		final int source = ModelManager.getInstance().getSource(model);

		message = new K5KSysexMessage();
		message.setSub1((byte) 0x02);
		message.setSub2((byte) sub2);
		message.setSub3((byte) source);
		message.setSub4((byte) index);
		message.setSub5((byte) 0x00);
		message.setDataHi((byte) 0x00);
		message.setDataLo(value.byteValue());
	}

	@Override
	protected void visitHarmonicCommon(final AbstractK5KObject model) {
		final int offset = 0;
		prepareSingleToneADDWaveParameter(model, offset, DATAHI_DEFAULT);
	}

	@Override
	protected void visitFormantBand(final AbstractK5KObject model) {
		final int index = event.getIndex();
		final Integer value = model.getData(index);

		final int source = ModelManager.getInstance().getSource(model);

		message = new K5KSysexMessage();
		message.setSub1((byte) 0x02);
		message.setSub2((byte) 0x43);
		message.setSub3((byte) source);
		message.setSub4((byte) index);
		message.setSub5((byte) 0x00);
		message.setDataHi((byte) 0x00);
		message.setDataLo(value.byteValue());
	}

	@Override
	protected void visitFormantParameter(final AbstractK5KObject model) {
		final int offset = 19;
		prepareSingleToneADDWaveParameter(model, offset, DATAHI_DEFAULT);
	}

	@Override
	protected void visitDca(final AbstractK5KObject model) {
		final int offset = 60;
		prepareSingleToneSourceParameter(model, offset, DATAHI_DEFAULT);
	}

	@Override
	protected void visitDco(final AbstractK5KObject model) {
		final int offset = 28;

		final int index = event.getIndex();
		final int msbIndex = 0;
		int msb = DATAHI_DEFAULT;

		if (index == msbIndex) {
			msb = 7;
		}
		prepareSingleToneSourceParameter(model, offset, msb);
	}

	@Override
	protected void visitDcf(final AbstractK5KObject model) {
		final int offset = 40;
		prepareSingleToneSourceParameter(model, offset, DATAHI_DEFAULT);
	}

	@Override
	protected void visitLfo(final AbstractK5KObject model) {
		final int offset = 75;
		prepareSingleToneSourceParameter(model, offset, DATAHI_DEFAULT);
	}

	@Override
	protected void visitSourceControl(final AbstractK5KObject model) {
		final int offset = 0;
		prepareSingleToneSourceParameter(model, offset, DATAHI_DEFAULT);
	}

	private void prepareSingleToneParameter(final AbstractK5KObject model, final int offset, final int sub1, final int sub2, final int dataHi) {
		final int index = event.getIndex();
		final Integer value = model.getData(index);

		final int source = ModelManager.getInstance().getSource(model);

		message = new K5KSysexMessage();
		message.setSub1((byte) sub1);
		message.setSub2((byte) sub2);
		message.setSub3((byte) source);
		message.setSub4((byte) 0x00);
		message.setSub5((byte) (index + offset));
		message.setDataHi((byte) dataHi);
		message.setDataLo(value.byteValue());
	}

	private void prepareSingleToneADDWaveParameter(final AbstractK5KObject model, final int offset, final int dataHi) {
		prepareSingleToneParameter(model, offset, 0x02, 0x40, dataHi);
	}

	private void prepareSingleToneSourceParameter(final AbstractK5KObject model, final int offset, final int dataHi) {
		prepareSingleToneParameter(model, offset, 0x01, 0x01, dataHi);
	}

	public void prepareHarmonicEnvelope(final AbstractK5KObject model, final int parameter) {
		final int index = event.getIndex();
		final Integer value = model.getData(index);

		final int source = ModelManager.getInstance().getSource(model);

		message = new K5KSysexMessage();
		message.setSub1((byte) 0x02);
		message.setSub2((byte) 0x44);
		message.setSub3((byte) source);
		message.setSub4((byte) index);
		message.setSub5((byte) parameter);
		message.setDataHi((byte) 0x00);
		message.setDataLo(value.byteValue());
	}

	protected K5KSysexMessage getMessage() {
		return message;
	}

	@Override
	protected void visitTone(final AbstractK5KObject model) {
	}

	@Override
	protected void visitSource(final AbstractK5KObject model) {
	}

	@Override
	protected void visitFormantFilter(final AbstractK5KObject model) {
	}

	@Override
	protected void visitEnvelope(final AbstractK5KObject model) {
	}

	@Override
	protected void visitHarmonic(final AbstractK5KObject model) {
	}
}
