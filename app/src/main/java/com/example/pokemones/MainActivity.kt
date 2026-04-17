package com.example.pokemones

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.pokemones.navigation.Screen
import com.example.pokemones.ui.screens.PokemonDetailScreen
import com.example.pokemones.ui.screens.PokemonListScreen
import com.example.pokemones.ui.theme.PokemonesTheme
import com.example.pokemones.ui.viewmodel.PokemonViewModel
import dagger.hilt.android.AndroidEntryPoint
import androidx.hilt.navigation.compose.hiltViewModel

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PokemonesTheme {
                val viewModel: PokemonViewModel = hiltViewModel()
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = Screen.List.route,
                ){
                    composable(Screen.List.route){
                        PokemonListScreen(
                            viewModel = viewModel,
                            onPokemonClick = { pokemonId ->
                                navController.navigate(Screen.Detail.createRoute(pokemonId))

                            })
                    }
                    composable(Screen.Detail.route){backStackEntry ->
                        val pokemonIdString = backStackEntry.arguments?.getString("pokemonId") ?: "0"
                        val pokemonId = pokemonIdString.toInt()
                        PokemonDetailScreen(
                            pokemonId = pokemonId,
                            viewModel = viewModel,
                            onBack = { navController.popBackStack()})
                    }
                }

            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PokemonesTheme {
        Greeting("Android")
    }
}