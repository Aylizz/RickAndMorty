package com.shabelnikd.rickandmorty.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.shabelnikd.rickandmorty.data.datasource.CharacterApiService
import com.shabelnikd.rickandmorty.data.mapper.toCharacter
import com.shabelnikd.rickandmorty.domain.model.Character
import com.shabelnikd.rickandmorty.domain.model.CharacterParams
import com.shabelnikd.rickandmorty.network.model.DataResult

class CharacterPagingSource(
    private val apiService: CharacterApiService,
    private val params: CharacterParams
) : PagingSource<Int, Character>() {

    override fun getRefreshKey(state: PagingState<Int, Character>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Character> {
        val page = params.key ?: 1
        val result = apiService.getCharacters(
            this.params.copy(page = page)
        )

        return when (result) {
            is DataResult.Success -> {
                val data = result.data
                LoadResult.Page(
                    data = data.results.map { it.toCharacter() },
                    prevKey = if (page == 1) null else page - 1,
                    nextKey = if (data.results.isEmpty()) null else page + 1
                )
            }
            is DataResult.Error -> {
                LoadResult.Error(Exception("Failed to load characters"))
            }
        }
    }
}