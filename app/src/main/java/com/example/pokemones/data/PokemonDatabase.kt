package com.example.pokemones.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.pokemones.data.dao.PokemonDao
import com.example.pokemones.data.model.Pokemon

@Database(entities = [Pokemon::class], version = 1, exportSchema = false)
abstract class PokemonDatabase : RoomDatabase(){
    abstract fun pokemonDao(): PokemonDao


}
