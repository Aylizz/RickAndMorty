package com.shabelnikd.rickandmorty.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Character(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val type: String,
    val gender: String,
    val origin: Origin,
    val characterLocation: CharacterLocation,
    val image: String,
    val episode: List<String>,
    val url: String,
    val created: String
)

@Serializable
data class Origin(val name: String, val url: String)

@Serializable
data class CharacterLocation(val name: String, val url: String)

@Serializable
data class CharacterParams(
    val page: Int? = null,
    val name: String? = null,
    val status: String? = null,
    val species: String? = null,
    val type: String? = null,
    val gender: String? = null
)