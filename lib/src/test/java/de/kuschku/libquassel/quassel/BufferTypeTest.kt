/*
 * Quasseldroid - Quassel client for Android
 *
 * Copyright (c) 2020 Janne Mareike Koschinski
 * Copyright (c) 2020 The Quassel Project
 *
 * This program is free software: you can redistribute it and/or modify it
 * under the terms of the GNU General Public License version 3 as published
 * by the Free Software Foundation.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License along
 * with this program. If not, see <http://www.gnu.org/licenses/>.
 */

package de.kuschku.libquassel.quassel

import de.justjanne.libquassel.protocol.model.BufferInfo
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class BufferTypeTest {
  @Test
  fun testHasFlag() {
    assertTrue(BufferInfo.Type.Bitset(BufferInfo.Type.Status).contains(BufferInfo.Type.Status))
    assertFalse(BufferInfo.Type.Bitset(BufferInfo.Type.Status).contains(BufferInfo.Type.Query))
    assertFalse(BufferInfo.Type.Bitset(BufferInfo.Type.Status).contains(BufferInfo.Type.Channel))
    assertFalse(BufferInfo.Type.Bitset(BufferInfo.Type.Status).contains(BufferInfo.Type.Group))

    assertFalse(BufferInfo.Type.Bitset(BufferInfo.Type.Query).contains(BufferInfo.Type.Status))
    assertTrue(BufferInfo.Type.Bitset(BufferInfo.Type.Query).contains(BufferInfo.Type.Query))
    assertFalse(BufferInfo.Type.Bitset(BufferInfo.Type.Query).contains(BufferInfo.Type.Channel))
    assertFalse(BufferInfo.Type.Bitset(BufferInfo.Type.Query).contains(BufferInfo.Type.Group))

    assertFalse(BufferInfo.Type.Bitset(BufferInfo.Type.Channel).contains(BufferInfo.Type.Status))
    assertFalse(BufferInfo.Type.Bitset(BufferInfo.Type.Channel).contains(BufferInfo.Type.Query))
    assertTrue(BufferInfo.Type.Bitset(BufferInfo.Type.Channel).contains(BufferInfo.Type.Channel))
    assertFalse(BufferInfo.Type.Bitset(BufferInfo.Type.Channel).contains(BufferInfo.Type.Group))

    assertFalse(BufferInfo.Type.Bitset(BufferInfo.Type.Group).contains(BufferInfo.Type.Status))
    assertFalse(BufferInfo.Type.Bitset(BufferInfo.Type.Group).contains(BufferInfo.Type.Query))
    assertFalse(BufferInfo.Type.Bitset(BufferInfo.Type.Group).contains(BufferInfo.Type.Channel))
    assertTrue(BufferInfo.Type.Bitset(BufferInfo.Type.Group).contains(BufferInfo.Type.Group))
  }

  @Test
  fun testEnabledValues() {
    assertEquals(
      BufferInfo.Type.Status,
      BufferInfo.Type.Bitset(BufferInfo.Type.Status).firstOrNull()
    )
    assertEquals(
      setOf(BufferInfo.Type.Status),
      BufferInfo.Type.Bitset(BufferInfo.Type.Status).toSet()
    )

    assertEquals(
      BufferInfo.Type.Query,
      BufferInfo.Type.Bitset(BufferInfo.Type.Query).firstOrNull()
    )
    assertEquals(
      setOf(BufferInfo.Type.Query),
      BufferInfo.Type.Bitset(BufferInfo.Type.Query).toSet()
    )

    assertEquals(
      BufferInfo.Type.Channel,
      BufferInfo.Type.Bitset(BufferInfo.Type.Channel).firstOrNull()
    )
    assertEquals(
      setOf(BufferInfo.Type.Channel),
      BufferInfo.Type.Bitset(BufferInfo.Type.Channel).toSet()
    )

    assertEquals(
      BufferInfo.Type.Group,
      BufferInfo.Type.Bitset(BufferInfo.Type.Group).firstOrNull()
    )
    assertEquals(
      setOf(BufferInfo.Type.Group),
      BufferInfo.Type.Bitset(BufferInfo.Type.Group).toSet()
    )
  }
}
