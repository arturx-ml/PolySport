package ai.polyapps.polysport

import android.app.Application
import ai.polyapps.polysport.data.db.DatabaseDriverFactory
import ai.polyapps.polysport.di.AppModule

class PolySportApplication : Application() {
    
    lateinit var appModule: AppModule
        private set
    
    override fun onCreate() {
        super.onCreate()
        appModule = AppModule(DatabaseDriverFactory(this))
    }
    
    companion object {
        private lateinit var instance: PolySportApplication
        
        fun getAppModule(): AppModule = instance.appModule
    }
    
    init {
        instance = this
    }
}
