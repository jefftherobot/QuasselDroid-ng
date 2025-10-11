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

import de.justjanne.libquassel.protocol.model.BufferId
import de.justjanne.libquassel.protocol.model.BufferInfo
import de.justjanne.libquassel.protocol.model.Message
import de.justjanne.libquassel.protocol.model.MsgId
import de.justjanne.libquassel.protocol.model.NetworkId
import de.justjanne.libquassel.protocol.model.QuasselFeature
import de.justjanne.libquassel.protocol.serialization.SerializationContext
import de.kuschku.libquassel.util.deserialize
import de.kuschku.libquassel.util.roundTrip
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.threeten.bp.Instant

class MessageSerializerTest {
  @Test
  fun testBaseCaseNoFeatures() {
    val value = Message(
      MsgId(-1),
      Instant.EPOCH,
      Message.Type.Bitset(),
      Message.Flag.Bitset(),
      BufferInfo(
        BufferId(-1),
        NetworkId(-1),
        BufferInfo.Type.Bitset(),
        -1,
        ""
      ),
      "",
      "",
      "",
      "",
      ""
    )
    val other = roundTrip(MessageSerializer, value, features = SerializationContext())
    assertEquals(value, other)
    // @formatter:off
    assertEquals(value, deserialize(MessageSerializer, byteArrayOf(-1, -1, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, -1, -1, -1, -1, -1, -1, 0, 0, -1, -1, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0), features = SerializationContext()))
    // @formatter:on
  }

  @Test
  fun testNormalNoFeatures() {
    val value = Message(
      MsgId(Int.MAX_VALUE.toLong()),
      Instant.ofEpochMilli(1524601750000),
      Message.Type.Bitset(*Message.Type.entries.toTypedArray()),
      Message.Flag.Bitset(*Message.Flag.entries.toTypedArray()),
      BufferInfo(
        BufferId(Int.MAX_VALUE),
        NetworkId(Int.MAX_VALUE),
        BufferInfo.Type.Bitset(*BufferInfo.Type.entries.toTypedArray()),
        Int.MAX_VALUE,
        "äẞ\u0000\uFFFF"
      ),
      "äẞ\u0000\uFFFF",
      "",
      "",
      "",
      "äẞ\u0000\uFFFF"
    )
    val other = roundTrip(MessageSerializer, value, features = SerializationContext())
    assertEquals(value, other)
    // @formatter:off
    assertEquals(value, deserialize(MessageSerializer, byteArrayOf(127, -1, -1, -1, 90, -33, -109, -106, 0, 7, -1, -1, -113, 127, -1, -1, -1, 127, -1, -1, -1, 0, 15, 127, -1, -1, -1, 0, 0, 0, 9, -61, -92, -31, -70, -98, 0, -17, -65, -65, 0, 0, 0, 9, -61, -92, -31, -70, -98, 0, -17, -65, -65, 0, 0, 0, 9, -61, -92, -31, -70, -98, 0, -17, -65, -65), features = SerializationContext()))
    // @formatter:on
  }

  @Test
  fun testBaseCaseAllFeatures() {
    val value = Message(
      MsgId(-1),
      Instant.EPOCH,
      Message.Type.Bitset(),
      Message.Flag.Bitset(),
      BufferInfo(
        BufferId(-1),
        NetworkId(-1),
        BufferInfo.Type.Bitset(),
        -1,
        ""
      ),
      "",
      "",
      "",
      "",
      ""
    )
    val other = roundTrip(
      MessageSerializer, value, features = SerializationContext(
        QuasselFeature.Legacy.entries.toSet() + QuasselFeature.Extended.entries.toSet(),
        QuasselFeature.Legacy.entries.toSet() + QuasselFeature.Extended.entries.toSet(),
      )
    )
    assertEquals(value, other)
    // @formatter:off
    assertEquals(value, deserialize(MessageSerializer, byteArrayOf(-1, -1, -1, -1, -1, -1, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, -1, -1, -1, -1, -1, -1, 0, 0, -1, -1, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0), features = SerializationContext(
      QuasselFeature.Legacy.entries.toSet() + QuasselFeature.Extended.entries.toSet(),
      QuasselFeature.Legacy.entries.toSet() + QuasselFeature.Extended.entries.toSet(),
    )))
    // @formatter:on
  }

  @Test
  fun testNormalAllFeatures() {
    val value = Message(
      MsgId(Long.MAX_VALUE),
      Instant.ofEpochMilli(1524601750000),
      Message.Type.Bitset(*Message.Type.entries.toTypedArray()),
      Message.Flag.Bitset(*Message.Flag.entries.toTypedArray()),
      BufferInfo(
        BufferId(Int.MAX_VALUE),
        NetworkId(Int.MAX_VALUE),
        BufferInfo.Type.Bitset(*BufferInfo.Type.entries.toTypedArray()),
        Int.MAX_VALUE,
        "äẞ\u0000\uFFFF"
      ),
      "äẞ\u0000\uFFFF",
      "äẞ\u0000\uFFFF",
      "äẞ\u0000\uFFFF",
      "äẞ\u0000\uFFFF",
      "äẞ\u0000\uFFFF"
    )
    val other = roundTrip(
      MessageSerializer, value, features = SerializationContext(
        QuasselFeature.Legacy.entries.toSet() + QuasselFeature.Extended.entries.toSet(),
        QuasselFeature.Legacy.entries.toSet() + QuasselFeature.Extended.entries.toSet(),
      )
    )
    assertEquals(value, other)
    // @formatter:off
    assertEquals(value, deserialize(MessageSerializer, byteArrayOf(127, -1, -1, -1, -1, -1, -1, -1, 0, 0, 1, 98, -7, 88, -127, -16, 0, 7, -1, -1, -113, 127, -1, -1, -1, 127, -1, -1, -1, 0, 15, 127, -1, -1, -1, 0, 0, 0, 9, -61, -92, -31, -70, -98, 0, -17, -65, -65, 0, 0, 0, 9, -61, -92, -31, -70, -98, 0, -17, -65, -65, 0, 0, 0, 9, -61, -92, -31, -70, -98, 0, -17, -65, -65, 0, 0, 0, 9, -61, -92, -31, -70, -98, 0, -17, -65, -65, 0, 0, 0, 9, -61, -92, -31, -70, -98, 0, -17, -65, -65, 0, 0, 0, 9, -61, -92, -31, -70, -98, 0, -17, -65, -65), features = SerializationContext(
      QuasselFeature.Legacy.entries.toSet() + QuasselFeature.Extended.entries.toSet(),
      QuasselFeature.Legacy.entries.toSet() + QuasselFeature.Extended.entries.toSet(),
    )))
    // @formatter:on
  }

  @Test
  fun testExtremeAllFeatures() {
    val value = Message(
      MsgId(Long.MAX_VALUE),
      Instant.ofEpochMilli(Int.MAX_VALUE * 10000L),
      Message.Type.Bitset(*Message.Type.entries.toTypedArray()),
      Message.Flag.Bitset(*Message.Flag.entries.toTypedArray()),
      BufferInfo(
        BufferId(Int.MAX_VALUE),
        NetworkId(Int.MAX_VALUE),
        BufferInfo.Type.Bitset(*BufferInfo.Type.entries.toTypedArray()),
        Int.MAX_VALUE,
        "äẞ\u0000\uFFFF"
      ),
      "äẞ\u0000\uFFFF",
      "äẞ\u0000\uFFFF",
      "äẞ\u0000\uFFFF",
      "äẞ\u0000\uFFFF",
      "äẞ\u0000\uFFFF"
    )
    val other = roundTrip(
      MessageSerializer, value, features = SerializationContext(
        QuasselFeature.Legacy.entries.toSet() + QuasselFeature.Extended.entries.toSet(),
        QuasselFeature.Legacy.entries.toSet() + QuasselFeature.Extended.entries.toSet(),
      )
    )
    assertEquals(value, other)
    // @formatter:off
    assertEquals(value, deserialize(MessageSerializer, byteArrayOf(127, -1, -1, -1, -1, -1, -1, -1, 0, 0, 19, -121, -1, -1, -40, -16, 0, 7, -1, -1, -113, 127, -1, -1, -1, 127, -1, -1, -1, 0, 15, 127, -1, -1, -1, 0, 0, 0, 9, -61, -92, -31, -70, -98, 0, -17, -65, -65, 0, 0, 0, 9, -61, -92, -31, -70, -98, 0, -17, -65, -65, 0, 0, 0, 9, -61, -92, -31, -70, -98, 0, -17, -65, -65, 0, 0, 0, 9, -61, -92, -31, -70, -98, 0, -17, -65, -65, 0, 0, 0, 9, -61, -92, -31, -70, -98, 0, -17, -65, -65, 0, 0, 0, 9, -61, -92, -31, -70, -98, 0, -17, -65, -65), features = SerializationContext(
      QuasselFeature.Legacy.entries.toSet() + QuasselFeature.Extended.entries.toSet(),
      QuasselFeature.Legacy.entries.toSet() + QuasselFeature.Extended.entries.toSet(),
    )))
    // @formatter:on
  }
}
