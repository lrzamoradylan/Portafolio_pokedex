package com.example.pokemones.ui.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.example.pokemones.data.PokemonDatabase
import com.example.pokemones.data.model.PokemonDetail
import com.example.pokemones.data.model.PokemonSpecies
import com.example.pokemones.data.network.PokeApiService
import com.example.pokemones.data.repository.PokemonRepository
import com.example.pokemones.domain.usecase.GetPokemonDetailUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class PokemonDetailUiState{
    object Loading : PokemonDetailUiState()
    data class Success(
        val detail: PokemonDetail,
        val species: PokemonSpecies?,
        val types: List<String>,
        val abilities: List<String>,
        val growth: String
    ): PokemonDetailUiState()
    data class Error(val message: String): PokemonDetailUiState()
}

@HiltViewModel
class PokemonViewModel @Inject constructor(
    private val repository: PokemonRepository,
    private val getPokemonDetailUseCase: GetPokemonDetailUseCase
) : ViewModel() {

    val pokemonPagingList = repository.getPokemonPagingData().cachedIn(viewModelScope)
    val pokemonList = repository.allPokemons

    var detailUIState by mutableStateOf<PokemonDetailUiState>(PokemonDetailUiState.Loading)

    fun getPokemonDetail(id: Int) {
        viewModelScope.launch {
            detailUIState = PokemonDetailUiState.Loading

            getPokemonDetailUseCase(id).onSuccess {domainModel ->
                detailUIState = PokemonDetailUiState.Success(
                    detail = domainModel.detail,
                    species = domainModel.species,
                    types = domainModel.translatedTypes,
                    abilities = domainModel.translatedAbilities,
                    growth = domainModel.translatedGrowth
                )
            }.onFailure { error->
                detailUIState = PokemonDetailUiState.Error(error.message ?: "Error desconocido")
            }

        }
    }

        init {
            refreshData()
        }

    private fun refreshData() {
        viewModelScope.launch {
            repository.refreshPokemonList()
        }
    }
}