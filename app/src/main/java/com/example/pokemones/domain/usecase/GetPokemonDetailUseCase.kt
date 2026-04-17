package com.example.pokemones.domain.usecase

import com.example.pokemones.data.model.PokemonDetail
import com.example.pokemones.data.model.PokemonSpecies
import com.example.pokemones.data.repository.PokemonRepository
import javax.inject.Inject

data class PokemonDetailDomainModel(
    val detail: PokemonDetail,
    val species: PokemonSpecies?,
    val translatedTypes: List<String>,
    val translatedAbilities: List<String>,
    val translatedGrowth: String
)

class GetPokemonDetailUseCase @Inject constructor(
    private val repository: PokemonRepository
){
    suspend operator fun invoke(id: Int): Result<PokemonDetailDomainModel> {
        return try {
            val pokemonResponse = repository.getPokemonDetail(id)
            val speciesResponse = repository.getPokemonSpecies(id)

            if (pokemonResponse.isSuccessful && pokemonResponse.body() != null) {
                val detail = pokemonResponse.body()!!
                val species = speciesResponse.body()

                val types = detail.types.map { typeSlot ->
                    repository.getTypeDetail(typeSlot.type.name).body()?.names
                        ?.find { it.language.name == "es" }?.name ?: typeSlot.type.name
                }

                val abilities = detail.abilities.map { abilitySlot ->
                    repository.getAbilityDetail(abilitySlot.ability.name).body()?.names
                        ?.find { it.language.name == "es" }?.name ?: abilitySlot.ability.name
                }

                val growth = species?.growthRate?.let {
                    repository.getGrowthRateDetail(it.name).body()?.names
                        ?.find { it.language.name == "es" }?.name ?: it.name
                } ?: ""

                Result.success(
                    PokemonDetailDomainModel(detail, species, types, abilities, growth)
                )
            } else {
                Result.failure(Exception("Error al obtener datos del Pokémon"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}