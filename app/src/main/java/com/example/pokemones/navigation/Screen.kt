package com.example.pokemones.navigation

sealed class Screen(val route: String) {
    object List : Screen("pokemon_list")
    object Detail : Screen("pokemon_detail/{pokemonId}"){
        fun createRoute(pokemonId : Int) = "pokemon_detail/$pokemonId"
    }
}