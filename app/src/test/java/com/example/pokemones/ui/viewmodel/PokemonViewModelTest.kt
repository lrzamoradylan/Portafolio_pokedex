package com.example.pokemones.ui.viewmodel

import com.example.pokemones.data.model.PokemonDetail
import com.example.pokemones.data.repository.PokemonRepository
import com.example.pokemones.domain.usecase.GetPokemonDetailUseCase
import com.example.pokemones.domain.usecase.PokemonDetailDomainModel
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert
import org.junit.Before
import org.junit.Test

//import org.junit.jupiter.api.Assertions.*
@OptIn(ExperimentalCoroutinesApi::class)
class PokemonViewModelTest {
    private lateinit var viewModel: PokemonViewModel

    private val repository = mockk<PokemonRepository>(relaxed = true)
    private val getPokemonDetailUseCase = mockk<GetPokemonDetailUseCase>()

    private val testDispatcher = UnconfinedTestDispatcher()

    @Before
    fun setup(){
        Dispatchers.setMain(testDispatcher)
        viewModel = PokemonViewModel(repository, getPokemonDetailUseCase)
    }

    @After
    fun tearDown(){
        Dispatchers.resetMain()
    }

    @Test
    fun `cuando getPokemonDetail es exitoso, el estado de la UI debe ser Success`(){
        //GIVEN
        val mockDomainModel = PokemonDetailDomainModel(
            detail = mockk<PokemonDetail>(relaxed = true),
            species = null,
            translatedTypes = listOf("Fuego"),
            translatedAbilities = listOf("Mar llamas"),
            translatedGrowth = "Medio"
        )
        coEvery { getPokemonDetailUseCase(any()) } returns Result.success(mockDomainModel)

        //WHEN
        viewModel.getPokemonDetail(1)

        //THEN verifico q el estado sea succes
        Assert.assertTrue(viewModel.detailUIState is PokemonDetailUiState.Success)
    }

    @Test
    fun `cuando getPokemonDetail falla, el estado de la UI debe ser Error`() {
        // GIVEN (Dado que el Caso de Uso devuelve un fallo)
        coEvery { getPokemonDetailUseCase(any()) } returns Result.failure(Exception("Error de red"))

        // WHEN (Cuando pedimos el detalle)
        viewModel.getPokemonDetail(1)

        // THEN (Verificamos que el estado sea Error)
        Assert.assertTrue(viewModel.detailUIState is PokemonDetailUiState.Error)
    }


}