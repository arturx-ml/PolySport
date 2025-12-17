package ai.polyapps.polysport.ui

import ai.polyapps.polysport.data.db.DatabaseDriverFactory
import ai.polyapps.polysport.di.AppModule
import ai.polyapps.polysport.presentation.MarketsViewModel

private val appModule by lazy { AppModule(DatabaseDriverFactory()) }

actual fun getMarketsViewModel(): MarketsViewModel {
    return appModule.createMarketsViewModel()
}
