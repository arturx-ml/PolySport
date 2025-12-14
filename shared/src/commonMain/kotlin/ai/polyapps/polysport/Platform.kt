package ai.polyapps.polysport

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform