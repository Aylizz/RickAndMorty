package com.shabelnikd.rickandmorty.data.mapper

import com.shabelnikd.rickandmorty.data.model.CharacterDto
import com.shabelnikd.rickandmorty.domain.model.Character
import com.shabelnikd.rickandmorty.domain.model.Origin
import com.shabelnikd.rickandmorty.domain.model.CharacterLocation

fun CharacterDto.toCharacter(): Character {
    return Character(
        id = id ?: 0,
        name = name ?: "",
        status = status ?: "Unknown",
        species = species ?: "Unknown",
        type = type ?: "",
        gender = gender ?: "Unknown",
        origin = Origin(name = origin?.name ?: "", url = origin?.url ?: ""),
        characterLocation = CharacterLocation(
            name = characterLocation?.name ?: "",
            url = characterLocation?.url ?: ""
        ),
        image = image ?: "",
        episode = episode ?: emptyList(),
        url = url ?: "",
        created = created ?: ""
    )
}