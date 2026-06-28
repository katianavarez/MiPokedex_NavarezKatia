package navarez.katia.composepokedex.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import navarez.katia.composepokedex.dummies.showPokemonList
import navarez.katia.composepokedex.screens.PokedexMenuScreen
import navarez.katia.composepokedex.screens.PokemonDetail

@Composable
fun PokedexNavigation() {
    val navController = rememberNavController()

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = PokedexMenu,
            Modifier.padding(paddingValues = innerPadding)
        ) {
            composable<PokedexMenu> {
                PokedexMenuScreen(
                    pokemonList = showPokemonList(),
                    onPokemonClick = {
                        pokemonId ->
                        navController.navigate(route = PokemonDetailRoute(pokemonId))
                    }
                )
            }

            composable<PokemonDetailRoute> { backStackEntry ->
                val route: PokemonDetailRoute = backStackEntry.toRoute()
                val pokemon = showPokemonList()[route.pokemonId]
                PokemonDetail(pokemon)
            }
        }
    }
}