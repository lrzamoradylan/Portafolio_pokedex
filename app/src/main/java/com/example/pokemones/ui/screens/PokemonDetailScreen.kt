package com.example.pokemones.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.pokemones.data.model.*
import com.example.pokemones.ui.theme.PokemonesTheme
import com.example.pokemones.ui.viewmodel.PokemonDetailUiState
import com.example.pokemones.ui.viewmodel.PokemonViewModel
import kotlin.text.lowercase
import kotlin.text.uppercase
import androidx.compose.animation.core.*
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.draw.clip
import androidx.compose.material.icons.automirrored.filled.ArrowBack

@Composable
fun PokemonDetailScreen(
    pokemonId: Int,
    viewModel: PokemonViewModel,
    onBack: () -> Unit
) {
    LaunchedEffect(pokemonId) {
        viewModel.getPokemonDetail(pokemonId)
    }
    val pokemons by viewModel.pokemonList.collectAsState(initial = emptyList())
    val pokemonName =
        pokemons.find { it.url.contains("/$pokemonId/") }?.name?.replaceFirstChar { it.uppercase() }
            ?: "Cargando..."

    when (val state = viewModel.detailUIState) {
        is PokemonDetailUiState.Loading -> {
            LoadingScreen(pokemonName, onBack)

        }

        is PokemonDetailUiState.Success -> {
            PokemonDetailContent(
                pokemonId = pokemonId,
                pokemonName = pokemonName,
                detail = state.detail,
                species = state.species,
                translatedTypes = state.types,
                translatedAbilities = state.abilities,
                translatedGrowth = state.growth,
                onBack = onBack
            )
        }

        is PokemonDetailUiState.Error -> {
            ErrorScreen(state.message, onBack)
        }

    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PokemonDetailContent(
    pokemonId: Int,
    pokemonName: String,
    detail: PokemonDetail?,
    species: PokemonSpecies?,
    translatedTypes: List<String>,
    translatedAbilities: List<String>,
    translatedGrowth: String,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {


            TopAppBar(
                title = { Text(pokemonName) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )

            }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AsyncImage(
                model = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/$pokemonId.png",
                contentDescription = null,
                modifier = Modifier.size(250.dp)
            )

            Text(
                text = pokemonName,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(16.dp)
            )

            if (detail != null) {
                // Info básica en columnas
                InfoRow(label = "Tipos", value = translatedTypes.joinToString { it.uppercase() })
                InfoRow(label = "Habilidades", value = translatedAbilities.joinToString { it })
                InfoRow(label = "Crecimiento", value = translatedGrowth.uppercase())

                // Info extra de Species
                if (species != null) {
                    val category = species.genera.find { it.language.name == "es" }?.genus ?: "Desconocida"
                    val growth = species.growthRate.name.replace("-", " ").uppercase()
                    
                    InfoRow(label = "Categoría", value = category)
                    InfoRow(label = "Crecimiento", value = growth)

                    
                    Spacer(modifier = Modifier.height(16.dp))

                    
                    // Descripción
                    val description = species.flavorText.find { it.language.name == "es" }?.text 
                        ?: species.flavorText.find { it.language.name == "es" }?.text
                        ?: ""
                    
                    if (description.isNotEmpty()) {
                        Text(
                            text = description.replace("\n", " "),
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    "Estadísticas Base",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                    textAlign = TextAlign.Start
                )

                PokemonBarChart(stats = detail.stats)

            } else {
                CircularProgressIndicator(modifier = Modifier.padding(32.dp))
            }
        }
    }
}

@Composable
fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.Start
    ) {
        Text(
            text = "$label:",
            modifier = Modifier.width(120.dp),
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleMedium
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Composable
fun PokemonBarChart(stats: List<StatSlot>) {
    val maxStat = 150f
    Column(modifier = Modifier.fillMaxWidth()) {
        stats.forEach { stat ->
            val statName = when(stat.stat.name.lowercase()) {
                "hp" -> "VIDA"
                "attack" -> "ATAQUE"
                "defense" -> "DEFENSA"
                "special-attack" -> "AT. ESP."
                "special-defense" -> "DEF. ESP."
                "speed" -> "VELOC."
                else -> stat.stat.name.uppercase()
            }
            val barColor = when(stat.stat.name.lowercase()) {
                "hp" -> Color(0xFFFF5959)
                "attack" -> Color(0xFFF5AC78)
                "defense" -> Color(0xFFFAE078)
                "special-attack" -> Color(0xFF9DB7F5)
                "special-defense" -> Color(0xFFA7DB8D)
                "speed" -> Color(0xFFFA92B2)
                else -> Color.Gray
            }
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = statName,
                    modifier = Modifier.width(100.dp),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold
                )
                Box(
                    modifier = Modifier.weight(1f).height(12.dp).background(Color(0xFFEEEEEE), RoundedCornerShape(8.dp))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(fraction = (stat.baseStat / maxStat).coerceAtMost(1f))
                            .fillMaxHeight()
                            .background(barColor, RoundedCornerShape(8.dp))
                    )
                }
                Text(
                    text = stat.baseStat.toString(),
                    modifier = Modifier.width(35.dp).padding(start = 8.dp),
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.End
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoadingScreen(pokemonName: String, onBack: () -> Unit) {
    val brush = shimmerBrush()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(pokemonName) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(250.dp)
                    .clip(RoundedCornerShape(125.dp))
                    .background(brush)
            )

            Spacer(modifier = Modifier.height(24.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.6f)
                    .height(40.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(brush)
            )

            Spacer(modifier = Modifier.height(32.dp))
            repeat(4) {
                Row(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                    Box(modifier = Modifier.width(100.dp).height(20.dp).clip(RoundedCornerShape(4.dp)).background(brush))
                    Spacer(modifier = Modifier.width(16.dp))
                    Box(modifier = Modifier.weight(1f).height(20.dp).clip(RoundedCornerShape(4.dp)).background(brush))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ErrorScreen(message: String, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Error") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(32.dp)
            ) {
                Text(
                    text = "❌",
                    style = MaterialTheme.typography.displayLarge
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = message,
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(24.dp))
                Button(onClick = onBack) {
                    Text("Intentar de nuevo")
                }
            }
        }
    }
}

@Composable
fun shimmerBrush(showShimmer: Boolean = true, targetValue: Float = 1000f): Brush {
    return if (showShimmer) {
        val shimmerColors = listOf(
            Color.LightGray.copy(alpha = 0.6f),
            Color.LightGray.copy(alpha = 0.2f),
            Color.LightGray.copy(alpha = 0.6f),
        )

        val transition = rememberInfiniteTransition(label = "shimmer")
        val translateAnimation = transition.animateFloat(
            initialValue = 0f,
            targetValue = targetValue,
            animationSpec = infiniteRepeatable(
                animation = tween(1000, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ), label = "shimmer"
        )

        Brush.linearGradient(
            colors = shimmerColors,
            start = Offset.Zero,
            end = Offset(x = translateAnimation.value, y = translateAnimation.value)
        )
    } else {
        Brush.linearGradient(
            colors = listOf(Color.Transparent, Color.Transparent),
            start = Offset.Zero,
            end = Offset.Zero
        )
    }
}

@Preview(showSystemUi = true)
@Composable
fun PokemonDetailPreview() {
    PokemonesTheme {
        val mockStats = listOf(
            StatSlot(35, StatInfo("hp")),
            StatSlot(55, StatInfo("attack")),
            StatSlot(40, StatInfo("defense")),
            StatSlot(50, StatInfo("special-attack")),
            StatSlot(50, StatInfo("special-defense")),
            StatSlot(90, StatInfo("speed"))
        )
        val mockDetail = PokemonDetail(
            25,
            "pikachu",
            4,
            60,
            listOf(AbilitySlot(AbilityInfo("static"))),
            mockStats,
            emptyList())
        PokemonDetailContent(25,
            "Pikachu",
            mockDetail,
            null,
            translatedTypes = listOf("ELÉCTRICO"),
            translatedAbilities = listOf("Estática"),
            translatedGrowth = "MEDIO",
            onBack = {}
        )
    }
}
