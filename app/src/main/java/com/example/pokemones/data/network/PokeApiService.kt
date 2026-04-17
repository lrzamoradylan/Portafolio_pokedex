package com.example.pokemones.data.network

import androidx.compose.ui.graphics.Path
import com.example.pokemones.data.model.AbilityDetail
import com.example.pokemones.data.model.GrowthRateDetail
import com.example.pokemones.data.model.PokemonDetail
import com.example.pokemones.data.model.PokemonResponse
import com.example.pokemones.data.model.PokemonSpecies
import com.example.pokemones.data.model.TypeDetail
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface PokeApiService{
    @GET("pokemon")
    suspend fun getPokemonList(
        @Query("limit") limit: Int = 100,
        @Query("offset") offset: Int = 0
    ): Response<PokemonResponse>

    @GET("pokemon/{id}")
    suspend fun getPokemonDetail(
        @retrofit2.http.Path("id") id: Int
    ): Response<PokemonDetail>

    @GET("pokemon-species/{id}")
    suspend fun getPokemonSpecies(
        @retrofit2.http.Path("id") id: Int
    ): Response<PokemonSpecies>

    @GET("type/{id_or_name}")
    suspend fun getTypeDetail(
        @retrofit2.http.Path("id_or_name") name: String
    ): Response<TypeDetail>

    @GET("ability/{id_or_name}")
    suspend fun getAbilityDetail(
        @retrofit2.http.Path("id_or_name") name: String
    ): Response<AbilityDetail>

    @GET("growth-rate/{id_or_name}")
    suspend fun getGrowthRateDetail(
        @retrofit2.http.Path("id_or_name") name: String
    ): Response<GrowthRateDetail>


}