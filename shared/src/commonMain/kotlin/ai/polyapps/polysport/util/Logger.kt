package ai.polyapps.polysport.util

expect object Logger {
    fun d(message: String)
    fun e(message: String, throwable: Throwable? = null)
    fun i(message: String)
}

const val TAG = "polystest"
