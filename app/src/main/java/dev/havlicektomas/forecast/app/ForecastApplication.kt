package dev.havlicektomas.forecast.app

import android.app.Application
import dev.havlicektomas.forecast.BuildConfig
import dev.havlicektomas.forecast.app.di.appModule
import dev.havlicektomas.forecast.weather.di.forecastModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin
import timber.log.Timber

class ForecastApplication: Application() {

    override fun onCreate() {
        super.onCreate()

        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        }

        startKoin {
            androidContext(this@ForecastApplication)
            modules(appModule, forecastModule)
        }
    }
}