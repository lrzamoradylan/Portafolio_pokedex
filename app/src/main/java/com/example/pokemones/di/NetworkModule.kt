package com.example.pokemones.di

import com.example.pokemones.core.DefaultDispatchers
import com.example.pokemones.core.DispatcherProvider
import com.example.pokemones.data.network.PokeApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule{

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit{
        return Retrofit.Builder()
            .baseUrl("https://pokeapi.co/api/v2/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): PokeApiService{
        return retrofit.create(PokeApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideDispatcherProvider(): DispatcherProvider{
        return DefaultDispatchers()
    }
}