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

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

public class ModelManagerTest {
	private ModelManager manager;

	@Before
	public void setUp() throws Exception {
		manager = ModelManager.getInstance();
		resetTemporaryCopy();
	}

	@Test
	public void testPasteBeforeCopyDoesNotThrow() throws Exception {
		final K5KObjectLeaf destination = new K5KObjectLeaf(K5KType.COMMON);
		destination.setData(0, 17);

		manager.pasteTo(destination);

		assertArrayEquals(new Integer[] { 17 }, destination.getData());
	}

	@Test
	public void testCopyAndPaste() throws Exception {
		final K5KObjectLeaf source = new K5KObjectLeaf(K5KType.COMMON);
		source.setData(0, 23);
		source.setData(1, 42);
		final K5KObjectLeaf destination = new K5KObjectLeaf(K5KType.COMMON);
		destination.setData(0, 1);

		manager.copy(source);
		manager.pasteTo(destination);

		assertArrayEquals(new Integer[] { 23, 42 }, destination.getData());
	}

	@Test
	public void testCombiMethodsThrowUnsupportedOperation() throws Exception {
		assertUnsupportedCombiMethod("constructCombiModel");
		assertUnsupportedCombiMethod("initializeCombiData");
	}

	private void resetTemporaryCopy() throws Exception {
		final Field temporaryCopy = ModelManager.class.getDeclaredField("tempCopy");
		temporaryCopy.setAccessible(true);
		temporaryCopy.set(null, null);
	}

	private void assertUnsupportedCombiMethod(final String methodName) throws Exception {
		final Method method = ModelManager.class.getDeclaredMethod(methodName);
		method.setAccessible(true);

		try {
			method.invoke(manager);
			fail("Expected UnsupportedOperationException from " + methodName);
		} catch (final InvocationTargetException ex) {
			assertEquals(UnsupportedOperationException.class, ex.getCause().getClass());
			assertEquals("Combi mode is not implemented", ex.getCause().getMessage());
		}
	}
}
