package ai.polyapps.polysport.data.db

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import ai.polyapps.polysport.db.PolySportDatabase

actual class DatabaseDriverFactory {
    actual fun createDriver(): SqlDriver {
        return NativeSqliteDriver(PolySportDatabase.Schema, "polysport.db")
    }
}
