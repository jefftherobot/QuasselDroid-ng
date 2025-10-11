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
@file:Suppress("NOTHING_TO_INLINE")

package de.kuschku.quasseldroid.persistence.models

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import de.justjanne.libquassel.protocol.model.BufferId
import de.justjanne.libquassel.protocol.model.BufferInfo
import de.justjanne.libquassel.protocol.model.Message
import de.justjanne.libquassel.protocol.model.MsgId
import de.justjanne.libquassel.protocol.model.NetworkId
import org.threeten.bp.Instant
import java.io.Serializable

@Entity(tableName = "message",
        indices = [
          Index("bufferId"),
          Index("ignored"),
          Index("currentBufferId"),
          Index("currentBufferType"),
          Index("networkId")
        ])
data class MessageData(
  @PrimaryKey
  @ColumnInfo(name = "messageId")
  var rawMessageId: Long,
  var time: Instant,
  var type: Message.Type.Bitset,
  var flag: Message.Flag.Bitset,
  @ColumnInfo(name = "bufferId")
  var rawBufferId: Int,
  @ColumnInfo(name = "currentBufferId")
  var rawCurrentBufferId: Int,
  var currentBufferType: BufferInfo.Type.Bitset,
  @ColumnInfo(name = "networkId")
  var rawNetworkId: Int,
  var sender: String?,
  var senderPrefixes: String?,
  var realName: String?,
  var avatarUrl: String?,
  var content: String?,
  var ignored: Boolean
) : Serializable {
  inline val messageId
    get() = MsgId(rawMessageId)
  inline val bufferId
    get() = BufferId(rawBufferId)
  inline val currentBufferId
    get() = BufferId(rawCurrentBufferId)
  inline val networkId
    get() = NetworkId(rawNetworkId)

  companion object {
    inline fun of(
      messageId: MsgId,
      time: Instant,
      type: Message.Type.Bitset,
      flag: Message.Flag.Bitset,
      bufferId: BufferId,
      currentBufferType: BufferInfo.Type.Bitset,
      networkId: NetworkId,
      currentBufferId: BufferId,
      sender: String?,
      senderPrefixes: String?,
      realName: String?,
      avatarUrl: String?,
      content: String?,
      ignored: Boolean
    ) = MessageData(
      messageId.id,
      time,
      type,
      flag,
      bufferId.id,
      currentBufferId.id,
      currentBufferType,
      networkId.id,
      sender,
      senderPrefixes,
      realName,
      avatarUrl,
      content,
      ignored
    )
  }
}
