package ai.polyapps.polysport.data.api

import io.ktor.client.*
import io.ktor.client.engine.okhttp.*

actual fun createHttpClient(): HttpClient {
    return createHttpClientWithConfig(OkHttp.create())
}
