package com.shabelnikd.rickandmorty.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CharacterDto(
    val id: Int? = null,
    val name: String? = null,
    val status: String? = null,
    val species: String? = null,
    val type: String? = null,
    val gender: String? = null,
    val origin: OriginDto? = null,
    @SerialName("location") val characterLocation: CharacterLocationDto? = null,
    val image: String? = null,
    val episode: List<String>? = null,
    val url: String? = null,
    val created: String? = null
)

@Serializable
data class OriginDto(val name: String, val url: String)

@Serializable
data class CharacterLocationDto(val name: String, val url: String)

@Serializable
data class InfoDto(
    val count: Int,
    val pages: Int,
    val next: String?,
    val prev: String?
)

@Serializable
data class CharactersResponseDto(
    val info: InfoDto,
    val results: List<CharacterDto>
)