package com.example.pokemones.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.pokemones.core.DispatcherProvider
import com.example.pokemones.data.PokemonPagingSource
import com.example.pokemones.data.dao.PokemonDao
import com.example.pokemones.data.model.Pokemon
import com.example.pokemones.data.network.PokeApiService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

class PokemonRepository @Inject constructor (
    private val pokemonDao: PokemonDao,
    private val apiService: PokeApiService,
    private val dispatcher: DispatcherProvider
) {
    val allPokemons: Flow<List<Pokemon>> = pokemonDao.getAllPokemons()

    suspend fun refreshPokemonList() = withContext(dispatcher.io){
        try {
            val response = apiService.getPokemonList(limit = 151)
            if (response.isSuccessful) {
                val pokemons = response.body()?.results ?: emptyList()
                if (pokemons.isNotEmpty()){
                    pokemonDao.deleteAll()
                    pokemonDao.insertAll(pokemons)
                }
            }

        }catch (e: Exception){
            e.printStackTrace()
        }
    }

    suspend fun getPokemonDetail(id: Int) =  withContext(dispatcher.io) {
        apiService.getPokemonDetail(id)
    }

    suspend fun getPokemonSpecies(id: Int) =  withContext(dispatcher.io)  {
        apiService.getPokemonSpecies(id)
    }

    suspend fun getTypeDetail(name: String) =  withContext(dispatcher.io)  {
        apiService.getTypeDetail(name)
    }

    suspend fun getAbilityDetail(name: String) =  withContext(dispatcher.io)   {
        apiService.getAbilityDetail(name)
    }

    suspend fun getGrowthRateDetail(name: String) =  withContext(dispatcher.io)  {
        apiService.getGrowthRateDetail(name)
    }

    //paginación
    fun getPokemonPagingData(): Flow<PagingData<Pokemon>> {
        return Pager(
            config = PagingConfig(pageSize = 20, enablePlaceholders = false),
            pagingSourceFactory = { PokemonPagingSource(apiService) }
        ).flow
    }

}