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

package de.kuschku.quasseldroid.util.missingfeatures

import de.justjanne.libquassel.protocol.model.QuasselFeature
import de.kuschku.quasseldroid.R

object RequiredFeatures {
  val features = listOf(
    MissingFeature(
      QuasselFeature.Legacy.BufferActivitySync,
                   QuasselVersion.VERSION_0_13,
                   R.string.label_feature_bufferactivitysync),
    MissingFeature(
      QuasselFeature.Legacy.CoreSideHighlights,
                   QuasselVersion.VERSION_0_13,
                   R.string.label_feature_coresidehighlights),
    MissingFeature(
      QuasselFeature.Extended.BacklogFilterType,
                   QuasselVersion.VERSION_0_13,
                   R.string.label_feature_backlogfiltertype),

    MissingFeature(
      QuasselFeature.Extended.RichMessages,
                   QuasselVersion.VERSION_0_13,
                   R.string.label_feature_richmessages),
    MissingFeature(
      QuasselFeature.Legacy.SenderPrefixes,
                   QuasselVersion.VERSION_0_13,
                   R.string.label_feature_senderprefixes),
    MissingFeature(
      QuasselFeature.Legacy.RemoteDisconnect,
                   QuasselVersion.VERSION_0_13,
                   R.string.label_feature_remotedisconnect),
    MissingFeature(
      QuasselFeature.Legacy.SynchronizedMarkerLine,
                   QuasselVersion.VERSION_0_13,
                   R.string.label_feature_synchronizedmarkerline),

    MissingFeature(
      QuasselFeature.Legacy.AwayFormatTimestamp,
                   QuasselVersion.VERSION_0_13,
                   R.string.label_feature_awayformattimestamp),
    MissingFeature(
      QuasselFeature.Legacy.PasswordChange,
                   QuasselVersion.VERSION_0_13,
                   R.string.label_feature_passwordchange),
    MissingFeature(
      QuasselFeature.Legacy.CapNegotiation,
                   QuasselVersion.VERSION_0_13,
                   R.string.label_feature_capnegotiation),
    MissingFeature(
      QuasselFeature.Legacy.CustomRateLimits,
                   QuasselVersion.VERSION_0_13,
                   R.string.label_feature_customratelimits),
    MissingFeature(
      QuasselFeature.Legacy.HideInactiveNetworks,
                   QuasselVersion.VERSION_0_13,
                   R.string.label_feature_hideinactivenetworks),
    MissingFeature(
      QuasselFeature.Legacy.SaslAuthentication,
                   QuasselVersion.VERSION_0_13,
                   R.string.label_feature_saslauthentication),
    MissingFeature(
      QuasselFeature.Legacy.SaslExternal,
                   QuasselVersion.VERSION_0_13,
                   R.string.label_feature_saslexternal),
    MissingFeature(
      QuasselFeature.Legacy.VerifyServerSSL,
                   QuasselVersion.VERSION_0_13,
                   R.string.label_feature_verifyserverssl)
  )
}
