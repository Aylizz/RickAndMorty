package com.shabelnikd.rickandmorty.network.util

import com.shabelnikd.rickandmorty.network.model.AppError
import com.shabelnikd.rickandmorty.network.model.DataResult
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.*
import io.ktor.client.statement.HttpResponse
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.http.content.MultiPartFormDataContent
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext

suspend inline fun <reified T> safeCall(
    dispatcher: CoroutineDispatcher,
    crossinline execute: suspend () -> HttpResponse
): DataResult<T, AppError> {
    return withContext(context = dispatcher) {
        try {
            DataResult.Success(
                data = execute().body<T>()
            )
        } catch (e: Exception) {
            if (e is CancellationException) throw e
            currentCoroutineContext().ensureActive()
            DataResult.Error(
                error = mapExceptionToAppError(e)
            )
        }
    }
}

suspend inline fun <reified T> HttpClient.safeGet(
    url: String,
    dispatcher: CoroutineDispatcher,
    crossinline builder: HttpRequestBuilder.() -> Unit = {}
): DataResult<T, AppError> {
    return safeCall(dispatcher) {
        this.get(urlString = url) {
            contentType(ContentType.Application.Json)
            builder()
        }
    }
}

suspend inline fun <reified Body, reified Response> HttpClient.safePost(
    url: String,
    body: Body,
    dispatcher: CoroutineDispatcher,
    crossinline builder: HttpRequestBuilder.() -> Unit = {}
): DataResult<Response, AppError> {
    return safeCall(dispatcher) {
        this.post(urlString = url) {
            contentType(ContentType.Application.Json)
            setBody(body)
            builder()
        }
    }
}