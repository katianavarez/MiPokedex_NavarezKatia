package navarez.katia.composepokedex.navigation

import kotlinx.serialization.Serializable

@Serializable
object PokedexMenu

@Serializable
data class PokemonDetailRoute(val pokemonId: Int)