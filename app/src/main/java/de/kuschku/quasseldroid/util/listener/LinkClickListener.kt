package de.kuschku.quasseldroid.util.listener

import de.justjanne.libquassel.protocol.model.BufferId
import de.justjanne.libquassel.protocol.model.NetworkId
import de.kuschku.quasseldroid.persistence.util.AccountId

interface LinkClickListener {
  fun openBuffer(
    bufferId: BufferId,
    accountId: AccountId? = null,
    forceJoin: Boolean = false
  )

  fun openDirectMessage(
    networkId: NetworkId,
    nickName: String,
    forceJoin: Boolean = false
  )

  fun openChannel(
    networkId: NetworkId,
    channel: String,
    forceJoin: Boolean = false
  )

  fun openUrl(url: String)
}
