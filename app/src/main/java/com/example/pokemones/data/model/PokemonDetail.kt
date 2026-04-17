package com.example.pokemones.data.model

import com.google.gson.annotations.SerializedName

data class PokemonDetail(
    val id: Int,
    val name: String,
    val height: Int,
    val weight: Int,
    val abilities: List<AbilitySlot>,
    val stats: List<StatSlot>,
    val types: List<TypeSlot>
)

data class AbilitySlot(val ability: AbilityInfo)
data class AbilityInfo(val name: String)

data class StatSlot(
    @SerializedName("base_stat") val baseStat: Int,
    val stat: StatInfo
)
data class StatInfo(val name: String)

data class TypeSlot(val type: TypeInfo)
data class TypeInfo(val name: String)

data class PokemonSpecies(
    @SerializedName("growth_rate") val growthRate: NameReference,
    @SerializedName("genera") val genera: List<Genus>,
    @SerializedName("flavor_text_entries") val flavorText: List<FlavorText>
)

data class NameReference(val name: String)
data class Genus(val genus: String, val language: NameReference)
data class FlavorText(
    @SerializedName("flavor_text") val text: String,
    val language: NameReference
)

data class LocalizedName(
    val name: String,
    val language: NameReference
)

data class TypeDetail(val names: List<LocalizedName>)
data class AbilityDetail(val names: List<LocalizedName>)
data class GrowthRateDetail(val names: List<LocalizedName>)