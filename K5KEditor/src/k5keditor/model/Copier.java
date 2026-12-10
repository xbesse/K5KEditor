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

import xc.utils.XcLogger;

/**
 * 2010/04/22
 * 
 * @author xavier Besse
 * @version 1.0 This class is part of the visitor model. It creates a copy of a
 *          K5KObject
 */
final class Copier extends AbstractVisitor {
	private AbstractK5KObject copy = NullK5KObject.getInstance();

	private void localCopy(final AbstractK5KObject from) {
		AbstractK5KObject localCopy = NullK5KObject.getInstance();

		try {
			localCopy = from.getClass().newInstance();
		} catch (final Exception e) {
			XcLogger.error(Copier.class, e, "Copy error : ");
		}

		localCopy.setType(from.getType());
		localCopy.setData(from.getData());

		for (final AbstractK5KObject child : from.getChildren()) {
			final Copier localCopier = new Copier();
			child.accept(localCopier);

			localCopy.addChild(localCopier.getResult());
		}

		copy = localCopy;
	}

	@Override
	public void visitCommon(final AbstractK5KObject k5KObject) {
		localCopy(k5KObject);
	}

	@Override
	public void visitEq(final AbstractK5KObject k5KObject) {
		localCopy(k5KObject);
	}

	@Override
	public void visitEffectAlgorithm(final AbstractK5KObject k5KObject) {
		localCopy(k5KObject);
	}

	@Override
	public void visitEffect(final AbstractK5KObject k5KObject) {
		localCopy(k5KObject);
	}

	@Override
	public void visitLevel(final AbstractK5KObject k5KObject) {
		localCopy(k5KObject);
	}

	@Override
	public void visitRate(final AbstractK5KObject k5KObject) {
		localCopy(k5KObject);
	}

	@Override
	public void visitLoop(final AbstractK5KObject k5KObject) {
		localCopy(k5KObject);
	}

	@Override
	public void visitSoft(final AbstractK5KObject k5KObject) {
		localCopy(k5KObject);
	}

	@Override
	public void visitLoud(final AbstractK5KObject k5KObject) {
		localCopy(k5KObject);
	}

	@Override
	public void visitHarmonicCommon(final AbstractK5KObject k5KObject) {
		localCopy(k5KObject);
	}

	@Override
	public void visitFormantBand(final AbstractK5KObject k5KObject) {
		localCopy(k5KObject);
	}

	@Override
	public void visitFormantParameter(final AbstractK5KObject k5KObject) {
		localCopy(k5KObject);
	}

	@Override
	public void visitDca(final AbstractK5KObject k5KObject) {
		localCopy(k5KObject);
	}

	@Override
	public void visitDco(final AbstractK5KObject k5KObject) {
		localCopy(k5KObject);
	}

	@Override
	public void visitDcf(final AbstractK5KObject k5KObject) {
		localCopy(k5KObject);
	}

	@Override
	public void visitLfo(final AbstractK5KObject k5KObject) {
		localCopy(k5KObject);
	}

	@Override
	public void visitSourceControl(final AbstractK5KObject k5KObject) {
		localCopy(k5KObject);
	}

	@Override
	public void visitSource(final AbstractK5KObject k5KObject) {
		localCopy(k5KObject);
	}

	@Override
	public void visitTone(final AbstractK5KObject k5KObject) {
		localCopy(k5KObject);
	}

	@Override
	public void visitHarmonic(final AbstractK5KObject k5KObject) {
		localCopy(k5KObject);
	}

	@Override
	public void visitEnvelope(final AbstractK5KObject k5KObject) {
		localCopy(k5KObject);
	}

	@Override
	public void visitFormantFilter(final AbstractK5KObject k5KObject) {
		localCopy(k5KObject);
	}

	/**
	 * Returns a copy of the visited object.
	 * 
	 * @return the copy.
	 */
	public AbstractK5KObject getResult() {
		return copy;
	}
}
