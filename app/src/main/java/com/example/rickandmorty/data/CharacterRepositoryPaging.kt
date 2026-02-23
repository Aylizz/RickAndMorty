package com.shabelnikd.rickandmorty.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.shabelnikd.rickandmorty.data.datasource.CharacterApiService
import com.shabelnikd.rickandmorty.data.paging.CharacterPagingSource
import com.shabelnikd.rickandmorty.domain.model.Character
import com.shabelnikd.rickandmorty.domain.model.CharacterParams
import com.shabelnikd.rickandmorty.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow

class CharacterRepositoryImpl(
    private val apiService: CharacterApiService
) : CharacterRepository {

    override fun getCharacters(params: CharacterParams): Flow<PagingData<Character>> {
        return Pager(
            config = PagingConfig(pageSize = 20, prefetchDistance = 2),
            pagingSourceFactory = {
                CharacterPagingSource(apiService, params)
            }
        ).flow
    }


}