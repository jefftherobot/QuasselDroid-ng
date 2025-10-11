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

package de.kuschku.quasseldroid.persistence.util

import androidx.room.TypeConverter
import de.justjanne.libquassel.protocol.model.BufferInfo
import de.justjanne.libquassel.protocol.model.Message
import org.threeten.bp.Instant

class MessageTypeConverter {
  @TypeConverter
  fun convertInstant(value: Long): Instant = Instant.ofEpochMilli(value)

  @TypeConverter
  fun convertInstant(value: Instant) = value.toEpochMilli()

  @TypeConverter
  fun convertBufferTypes(value: BufferInfo.Type.Bitset) = value.value

  @TypeConverter
  fun convertBufferTypes(value: Short) = BufferInfo.Type.Bitset(value)

  @TypeConverter
  fun convertMessageTypes(value: Message.Type.Bitset) = value.value

  @TypeConverter
  fun convertMessageTypes(value: Int) = Message.Type.Bitset(value)

  @TypeConverter
  fun convertMessageFlags(value: Message.Flag.Bitset) = value.value

  @TypeConverter
  fun convertMessageFlags(value: Int) = Message.Flag.Bitset(value)
}
