package dev.havlicektomas.forecast.app.di

import dev.havlicektomas.forecast.core.data.networking.HttpClientFactory
import io.ktor.client.engine.cio.CIO
import org.koin.dsl.module

val appModule = module {
    single {
        HttpClientFactory().build(CIO.create())
    }
}