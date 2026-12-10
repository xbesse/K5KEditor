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
package k5keditor.model;

/**
 * 2010/04/22
 * 
 * @author xavier Besse
 * @version 1.0 This class is part of the visitor model. It pastes the data of
 *          the object given in the constructor to the visited object.
 */
final class Paster extends AbstractVisitor {
	final private AbstractK5KObject copy;

	/**
	 * Creates a new Paster with the given K5KObject.
	 * 
	 * @param model
	 */
	public Paster(final AbstractK5KObject model) {
		super();
		copy = model;
	}

	private void localPaster(final AbstractK5KObject model) {
		for (int index = 0; index < copy.getData().length; index++) {
			model.setData(index, copy.getData(index));
		}

		for (final AbstractK5KObject children : copy.getChildren()) {
			model.get(children.getType()).accept(new Paster(children));
		}
	}

	@Override
	public void visitCommon(final AbstractK5KObject model) {
		localPaster(model);
	}

	@Override
	public void visitEq(final AbstractK5KObject model) {
		localPaster(model);
	}

	@Override
	public void visitEffectAlgorithm(final AbstractK5KObject model) {
		localPaster(model);
	}

	@Override
	public void visitEffect(final AbstractK5KObject model) {
		localPaster(model);
	}

	@Override
	public void visitLevel(final AbstractK5KObject model) {
		localPaster(model);
	}

	@Override
	public void visitRate(final AbstractK5KObject model) {
		localPaster(model);
	}

	@Override
	public void visitLoop(final AbstractK5KObject model) {
		localPaster(model);
	}

	@Override
	public void visitSoft(final AbstractK5KObject model) {
		localPaster(model);
	}

	@Override
	public void visitLoud(final AbstractK5KObject model) {
		localPaster(model);
	}

	@Override
	public void visitHarmonicCommon(final AbstractK5KObject model) {
		localPaster(model);
	}

	@Override
	public void visitFormantBand(final AbstractK5KObject model) {
		localPaster(model);
	}

	@Override
	public void visitFormantParameter(final AbstractK5KObject model) {
		localPaster(model);
	}

	@Override
	public void visitDca(final AbstractK5KObject model) {
		localPaster(model);
	}

	@Override
	public void visitDco(final AbstractK5KObject model) {
		localPaster(model);
	}

	@Override
	public void visitDcf(final AbstractK5KObject model) {
		localPaster(model);
	}

	@Override
	public void visitLfo(final AbstractK5KObject model) {
		localPaster(model);
	}

	@Override
	public void visitSourceControl(final AbstractK5KObject model) {
		localPaster(model);
	}

	@Override
	public void visitSource(final AbstractK5KObject model) {
		localPaster(model);
	}

	@Override
	public void visitTone(final AbstractK5KObject model) {
		localPaster(model);
	}

	@Override
	public void visitHarmonic(final AbstractK5KObject model) {
		localPaster(model);
	}

	@Override
	public void visitEnvelope(final AbstractK5KObject model) {
		localPaster(model);
	}

	@Override
	public void visitFormantFilter(final AbstractK5KObject model) {
		localPaster(model);
	}
}
