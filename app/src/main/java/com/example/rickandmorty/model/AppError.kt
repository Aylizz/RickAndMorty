package com.shabelnikd.rickandmorty.network.model

import kotlinx.serialization.Serializable

@Serializable
sealed interface AppError {

    sealed interface Network : AppError {

        @Serializable
        data object NoInternet : Network

        @Serializable
        data object Timeout : Network

        @Serializable
        data object ServerUnavailable : Network

        @Serializable
        data object Serialization : Network

        @Serializable
        data class Unknown(
            val message: String
        ) : Network
    }

    sealed interface Api : AppError {

        @Serializable
        data class Unauthorized(
            val errorCode: String? = null
        ) : Api // 401

        @Serializable
        data class Forbidden(
            val errorCode: String? = null
        ) : Api // 403

        @Serializable
        data class NotFound(
            val errorCode: String? = null
        ) : Api // 404

        @Serializable
        data class Conflict(
            val errorCode: String? = null
        ) : Api // 409

        @Serializable
        data class BadRequest(
            val message: String?,
            val errorCode: String? = null
        ) : Api // 400 / 422

        @Serializable
        data class ServerError(
            val code: Int,
            val message: String?,
            val errorCode: String? = null
        ) : Api // 5xx
    }
}