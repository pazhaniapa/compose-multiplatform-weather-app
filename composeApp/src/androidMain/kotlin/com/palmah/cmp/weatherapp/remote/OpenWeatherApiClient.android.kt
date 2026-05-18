package com.palmah.composeweatherapp.data.remote

import co.touchlab.kermit.Logger
import com.palmah.composeweatherapp.common.PLACES_API_KEY
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.ANDROID
import io.ktor.client.plugins.logging.DEFAULT
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.header
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json


actual fun httpClient(): HttpClient = HttpClient(OkHttp) {
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
    defaultRequest {
        header("Content-Type", "application/json")
        header("X-Goog-Api-Key", PLACES_API_KEY)
    }
    install(Logging){
        logger = io.ktor.client.plugins.logging.Logger.ANDROID
        level = LogLevel.ALL
    }
}