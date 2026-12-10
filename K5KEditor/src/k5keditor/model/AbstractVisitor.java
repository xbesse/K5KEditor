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
 * @version 1.0 This is the root class for each different visitor. A visitor
 *          knows what to do for each different type of K5KObject.
 */
public abstract class AbstractVisitor {

	/**
	 * Visits the given K5KObject. It calls the appropriate method depending of
	 * the Type of the given object.
	 * 
	 * @param k5kObject
	 */

	public final void visit(final AbstractK5KObject k5kObject) {
		switch (k5kObject.getType().getType()) {
		case COMMON:
			visitCommon(k5kObject);
			break;
		case EQ:
			visitEq(k5kObject);
			break;
		case EFFECT_ALGORITHM:
			visitEffectAlgorithm(k5kObject);
			break;
		case EFFECT:
			visitEffect(k5kObject);
			break;
		case LEVEL:
			visitLevel(k5kObject);
			break;
		case RATE:
			visitRate(k5kObject);
			break;
		case LOOP:
			visitLoop(k5kObject);
			break;
		case LOUD_SOFT:
			visitLoudSoft(k5kObject);
			break;
		case HARMONIC_COMMON:
			visitHarmonicCommon(k5kObject);
			break;
		case FORMANT_BAND:
			visitFormantBand(k5kObject);
			break;
		case FORMANT_PARAMETER:
			visitFormantParameter(k5kObject);
			break;
		case DCA:
			visitDca(k5kObject);
			break;
		case DCO:
			visitDco(k5kObject);
			break;
		case DCF:
			visitDcf(k5kObject);
			break;
		case LFO:
			visitLfo(k5kObject);
			break;
		case SOURCE_CONTROL:
			visitSourceControl(k5kObject);
			break;
		case TONE:
			visitTone(k5kObject);
			break;
		case SOURCE:
			visitSource(k5kObject);
			break;
		case ENVELOPE:
			visitEnvelope(k5kObject);
			break;
		case HARMONIC:
			visitHarmonic(k5kObject);
			break;
		case FORMANT_FILTER:
			visitFormantFilter(k5kObject);
			break;
		default:
		}
	}

	private void visitLoudSoft(AbstractK5KObject k5kObject) {
		switch (k5kObject.getType()) {
		case SOFT:
			visitSoft(k5kObject);
			break;
		case LOUD:
			visitLoud(k5kObject);
			break;
		default:
		}
	}

	protected abstract void visitCommon(AbstractK5KObject k5kObject);

	protected abstract void visitEq(AbstractK5KObject k5kObject);

	protected abstract void visitEffectAlgorithm(AbstractK5KObject k5kObject);

	protected abstract void visitEffect(AbstractK5KObject k5kObject);

	protected abstract void visitLevel(AbstractK5KObject k5kObject);

	protected abstract void visitRate(AbstractK5KObject k5kObject);

	protected abstract void visitLoop(AbstractK5KObject k5kObject);

	protected abstract void visitSoft(AbstractK5KObject k5kObject);

	protected abstract void visitLoud(AbstractK5KObject k5kObject);

	protected abstract void visitHarmonicCommon(AbstractK5KObject k5kObject);

	protected abstract void visitFormantBand(AbstractK5KObject k5kObject);

	protected abstract void visitFormantParameter(AbstractK5KObject k5kObject);

	protected abstract void visitDca(AbstractK5KObject k5kObject);

	protected abstract void visitDco(AbstractK5KObject k5kObject);

	protected abstract void visitDcf(AbstractK5KObject k5kObject);

	protected abstract void visitLfo(AbstractK5KObject k5kObject);

	protected abstract void visitSourceControl(AbstractK5KObject k5kObject);

	protected abstract void visitTone(AbstractK5KObject k5kObject);

	protected abstract void visitSource(AbstractK5KObject k5kObject);

	protected abstract void visitEnvelope(AbstractK5KObject k5kObject);

	protected abstract void visitHarmonic(AbstractK5KObject k5kObject);

	protected abstract void visitFormantFilter(AbstractK5KObject k5kObject);
}
