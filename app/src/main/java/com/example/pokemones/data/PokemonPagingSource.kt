package com.example.pokemones.data

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.pokemones.data.model.Pokemon
import com.example.pokemones.data.network.PokeApiService

class PokemonPagingSource(
    private val apiService: PokeApiService
) : PagingSource<Int, Pokemon>(){
    override fun getRefreshKey(state: PagingState<Int, Pokemon>): Int? {
        return state.anchorPosition
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Pokemon> {
        return try {
            val offset = params.key ?: 0
            val limit = params.loadSize

            val response = apiService.getPokemonList(limit = limit, offset = offset)
            val pokemons = response.body()?.results ?: emptyList()

            LoadResult.Page(
                data = pokemons,
                prevKey = if (offset == 0) null else offset-limit,
                nextKey = if (pokemons.isEmpty()) null else offset+limit
            )

        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

}