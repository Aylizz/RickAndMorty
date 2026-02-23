package com.shabelnikd.rickandmorty.network.model

import kotlinx.serialization.Serializable

@Serializable
sealed interface DataResult<out D, out E : AppError> {

    @Serializable
    data class Success<out D>(
        val data: D
    ) : DataResult<D, Nothing>

    @Serializable
    data class Error<out E : AppError>(
        val error: E
    ) : DataResult<Nothing, E>

    val isSuccess: Boolean
        get() = this is Success

    val isError: Boolean
        get() = this is Error

    fun getOrNull(): D? =
        (this as? Success)?.data

    fun errorOrNull(): E? =
        (this as? Error)?.error
}