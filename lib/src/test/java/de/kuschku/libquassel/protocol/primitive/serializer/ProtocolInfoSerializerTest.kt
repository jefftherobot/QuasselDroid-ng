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

package de.kuschku.libquassel.protocol.primitive.serializer

import de.justjanne.libquassel.protocol.model.QuasselProtocol
import de.justjanne.libquassel.protocol.model.QuasselProtocolFeature
import de.kuschku.libquassel.quassel.ProtocolInfo
import de.kuschku.libquassel.util.deserialize
import de.kuschku.libquassel.util.roundTrip
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ProtocolInfoSerializerTest {
  @Test
  fun testNone() {
    val data = ProtocolInfo(
      flags = QuasselProtocolFeature.Bitset(),
      data = 0u,
      version = 0u
    )
    assertEquals(data, roundTrip(ProtocolInfoSerializer, data))
    // @formatter:off
    assertEquals(data, deserialize(ProtocolInfoSerializer, byteArrayOf(0, 0, 0, 0)))
    // @formatter:on
  }

  @Test
  fun testUsual() {
    val data = ProtocolInfo(
      flags = QuasselProtocolFeature.Bitset(
        QuasselProtocolFeature.TLS,
        QuasselProtocolFeature.Compression
      ),
      data = 0u,
      version = QuasselProtocol.Datastream.value
    )
    assertEquals(data, roundTrip(ProtocolInfoSerializer, data))
    // @formatter:off
    assertEquals(data, deserialize(ProtocolInfoSerializer, byteArrayOf(3, 0, 0, 2)))
    // @formatter:on
  }

  @Test
  fun testExtreme() {
    val data = ProtocolInfo(
      flags = QuasselProtocolFeature.Bitset(
        QuasselProtocolFeature.TLS,
        QuasselProtocolFeature.Compression
      ),
      data = 0xffffu,
      version = 0xffu
    )
    assertEquals(data, roundTrip(ProtocolInfoSerializer, data))
    // @formatter:off
    assertEquals(data, deserialize(ProtocolInfoSerializer, byteArrayOf(3, -1, -1, -1)))
    // @formatter:on
  }
}
