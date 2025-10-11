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

import de.justjanne.libquassel.protocol.model.IdentityId
import de.justjanne.libquassel.protocol.serialization.SerializationContext
import de.kuschku.libquassel.util.nio.ChainedByteBuffer
import java.nio.ByteBuffer

object IdentityIdSerializer : Serializer<IdentityId> {
  override fun serialize(buffer: ChainedByteBuffer, data: IdentityId, features: SerializationContext) {
    buffer.putInt(data.id)
  }

  override fun deserialize(buffer: ByteBuffer, features: SerializationContext): IdentityId {
    return IdentityId(buffer.int)
  }
}
