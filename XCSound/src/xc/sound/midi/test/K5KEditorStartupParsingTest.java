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
package xc.sound.midi.test;

import java.lang.reflect.Method;

import org.junit.Test;

import k5keditor.K5KEditor;

import static org.junit.Assert.assertEquals;

public class K5KEditorStartupParsingTest {
	@Test
	public void testParseIntOrDefaultValidValue() throws Exception {
		assertEquals(256, parseIntOrDefault("256", 512));
	}

	@Test
	public void testParseIntOrDefaultMalformedAndNull() throws Exception {
		assertEquals(512, parseIntOrDefault(null, 512));
		assertEquals(512, parseIntOrDefault("", 512));
		assertEquals(512, parseIntOrDefault("invalid", 512));
	}

	private int parseIntOrDefault(final String value, final int defaultValue) throws Exception {
		final Method method = K5KEditor.class.getDeclaredMethod("parseIntOrDefault", String.class, int.class);
		method.setAccessible(true);
		return (Integer) method.invoke(null, value, defaultValue);
	}
}
