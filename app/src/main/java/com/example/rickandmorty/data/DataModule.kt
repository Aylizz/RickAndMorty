
package com.shabelnikd.rickandmorty.data.di

import com.shabelnikd.rickandmorty.data.repository.RealCharacterRepository
import com.shabelnikd.rickandmorty.domain.repository.CharacterRepository
import org.koin.dsl.module

val dataModule = module {
    single<CharacterRepository> { RealCharacterRepository(client = get()) }
}


package com.shabelnikd.rickandmorty.domain.usecase

import com.shabelnikd.rickandmorty.domain.repository.CharacterRepository
import com.shabelnikd.rickandmorty.domain.model.CharacterParams

class GetCharactersPageSourceUseCase(
    private val repository: CharacterRepository
) {
    operator fun invoke(params: CharacterParams) = repository.getCharacters(params.page)


    val dataModule = module {
        single<CharacterRepository> { RealCharacterRepository(client = get()) }
    }
}