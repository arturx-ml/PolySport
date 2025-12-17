package ai.polyapps.polysport.util

actual object Logger {
    actual fun d(message: String) {
        println("[$TAG] D: $message")
    }
    
    actual fun e(message: String, throwable: Throwable?) {
        println("[$TAG] E: $message")
        throwable?.printStackTrace()
    }
    
    actual fun i(message: String) {
        println("[$TAG] I: $message")
    }
}
