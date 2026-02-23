package com.shabelnikd.rickandmorty.network.di

import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import kotlinx.serialization.json.Json
import org.koin.core.qualifier.named
import org.koin.dsl.module

val networkModule = module {
    single(qualifier = named(name = "baseUrl")) { "https://rickandmortyapi.com/api/" }

    single { OkHttp.create() }

    single {
        Json {
            isLenient = true
            ignoreUnknownKeys = true
            prettyPrint = true
            encodeDefaults = false
            explicitNulls = false
        }
        
        val dataModule = module {
            single { CharacterApiService(get(), get(named("baseUrl"))) }
            single<CharacterRepository> { CharacterRepositoryImpl(get()) }
        }
    }
}