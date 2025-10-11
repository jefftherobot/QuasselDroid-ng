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

import de.justjanne.libquassel.protocol.model.Message
import de.justjanne.libquassel.protocol.model.QuasselFeature
import de.justjanne.libquassel.protocol.serialization.SerializationContext
import de.kuschku.libquassel.util.nio.ChainedByteBuffer
import org.threeten.bp.Instant
import java.nio.ByteBuffer

object MessageSerializer : Serializer<Message> {
  override fun serialize(buffer: ChainedByteBuffer, data: Message, features: SerializationContext) {
    MsgIdSerializer.serialize(buffer, data.messageId, features)
    if (QuasselFeature.Extended.LongTime in features.features)
      LongSerializer.serialize(buffer, data.time.toEpochMilli(), features)
    else
      IntSerializer.serialize(buffer, data.time.epochSecond.toInt(), features)
    IntSerializer.serialize(buffer, data.type.value, features)
    ByteSerializer.serialize(buffer, data.flag.value.toByte(), features)
    BufferInfoSerializer.serialize(buffer, data.bufferInfo, features)
    StringSerializer.UTF8.serialize(buffer, data.sender, features)
    if (QuasselFeature.Legacy.SenderPrefixes in features.features)
      StringSerializer.UTF8.serialize(buffer, data.senderPrefixes, features)
    if (QuasselFeature.Extended.RichMessages in features.features)
      StringSerializer.UTF8.serialize(buffer, data.realName, features)
    if (QuasselFeature.Extended.RichMessages in features.features)
      StringSerializer.UTF8.serialize(buffer, data.avatarUrl, features)
    StringSerializer.UTF8.serialize(buffer, data.content, features)
  }

  override fun deserialize(buffer: ByteBuffer, features: SerializationContext): Message {
    return Message(
      messageId = MsgIdSerializer.deserialize(buffer, features),
      time = if (QuasselFeature.Extended.LongTime in features.features)
        Instant.ofEpochMilli(LongSerializer.deserialize(buffer, features))
      else
        Instant.ofEpochSecond(IntSerializer.deserialize(buffer, features).toLong()),
      type = Message.Type.Bitset(IntSerializer.deserialize(buffer, features)),
      flag = Message.Flag.Bitset(UByteSerializer.deserialize(buffer, features).toInt()),
      bufferInfo = BufferInfoSerializer.deserialize(buffer, features),
      sender = StringSerializer.UTF8.deserialize(buffer, features) ?: "",
      senderPrefixes = if (QuasselFeature.Legacy.SenderPrefixes in features.features)
        StringSerializer.UTF8.deserialize(buffer, features) ?: "" else "",
      realName = if (QuasselFeature.Extended.RichMessages in features.features)
        StringSerializer.UTF8.deserialize(buffer, features) ?: "" else "",
      avatarUrl = if (QuasselFeature.Extended.RichMessages in features.features)
        StringSerializer.UTF8.deserialize(buffer, features) ?: "" else "",
      content = StringSerializer.UTF8.deserialize(buffer, features) ?: ""
    )
  }
}
