package com.example.pokemones.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "pokemon_table")
data class Pokemon(
    @PrimaryKey
    @SerializedName("name")
    val name: String,

    @SerializedName("url")
    val url: String
){
    fun getImageUrl(): String {
        val index = url.split("/".toRegex()).dropLast(1).last()
        return "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/$index.png"
    }
}

data class PokemonResponse(
    @SerializedName("results")
    val results: List<Pokemon>
)