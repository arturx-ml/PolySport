package ai.polyapps.polysport.data.api

import io.ktor.client.*
import io.ktor.client.engine.darwin.*

actual fun createHttpClient(): HttpClient {
    return createHttpClientWithConfig(Darwin.create())
}
