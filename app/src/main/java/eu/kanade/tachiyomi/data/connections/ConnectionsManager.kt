// Modificado para o Umi (Edward41666), 2026. Baseado no Animetail (Apache-2.0).
package eu.kanade.tachiyomi.data.connections

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn
import eu.kanade.domain.connections.service.ConnectionsPreferences
import eu.kanade.tachiyomi.network.NetworkHelper
import kotlinx.serialization.json.Json

@Inject
@SingleIn(AppScope::class)
class ConnectionsManager(
    connectionsPreferences: ConnectionsPreferences,
    networkHelper: NetworkHelper,
    json: Json,
) {

    companion object {
        const val DISCORD = 201L
    }


    private val services = emptyList<ConnectionsService>()

    fun getService(id: Long) = services.find { it.id == id }
}
// <-- AM (CONNECTIONS)
