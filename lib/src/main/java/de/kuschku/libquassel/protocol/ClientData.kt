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

package de.kuschku.libquassel.protocol

import de.justjanne.libquassel.protocol.model.QuasselFeature
import de.justjanne.libquassel.protocol.model.QuasselProtocol
import de.justjanne.libquassel.protocol.model.QuasselProtocolFeature
import org.threeten.bp.Instant

data class ClientData(
  val identifier: String,
  val buildDate: Instant,
  val clientFeatures: Set<QuasselFeature>,
  val protocolFeatures: QuasselProtocolFeature.Bitset,
  val supportedProtocols: List<QuasselProtocol>
) {
  companion object {
    val DEFAULT = ClientData(
      identifier = "libquassel-java",
      buildDate = Instant.EPOCH,
      clientFeatures = QuasselFeature.Legacy.entries.toSet() + QuasselFeature.Extended.entries.toSet(),
      protocolFeatures = QuasselProtocolFeature.Bitset(
        QuasselProtocolFeature.TLS,
        QuasselProtocolFeature.Compression
      ),
      supportedProtocols = listOf(QuasselProtocol.Datastream)
    )
  }
}
