package com.shabelnikd.rickandmorty.domain.usecase

import com.shabelnikd.rickandmorty.domain.repository.CharacterRepository
import com.shabelnikd.rickandmorty.domain.model.CharacterParams

class GetCharactersPageSourceUseCase(
    private val repository: CharacterRepository
) {
    operator fun invoke(params: CharacterParams) = repository.getCharacters(params.page)
}