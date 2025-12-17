package ai.polyapps.polysport.data.db

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import ai.polyapps.polysport.db.PolySportDatabase

actual class DatabaseDriverFactory(private val context: Context) {
    actual fun createDriver(): SqlDriver {
        return AndroidSqliteDriver(PolySportDatabase.Schema, context, "polysport.db")
    }
}
