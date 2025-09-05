package com.example.semana03

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.semana03.ui.theme.Semana03Theme


data class Pokemon(val name: String, val url: String, val type: String)


val pokemonList = listOf(
    Pokemon("Bulbasaur", "https://pokeapi.co/api/v2/pokemon/1/", "Planta"),
    Pokemon("Ivysaur", "https://pokeapi.co/api/v2/pokemon/2/", "Planta"),
    Pokemon("Venusaur", "https://pokeapi.co/api/v2/pokemon/3/", "Planta"),
    Pokemon("Charmander", "https://pokeapi.co/api/v2/pokemon/4/", "Fuego"),
    Pokemon("Charmeleon", "https://pokeapi.co/api/v2/pokemon/5/", "Fuego"),
    Pokemon("Charizard", "https://pokeapi.co/api/v2/pokemon/6/", "Fuego"),
    Pokemon("Squirtle", "https://pokeapi.co/api/v2/pokemon/7/", "Agua"),
    Pokemon("Wartortle", "https://pokeapi.co/api/v2/pokemon/8/", "Agua"),
    Pokemon("Blastoise", "https://pokeapi.co/api/v2/pokemon/9/", "Agua"),
    Pokemon("Caterpie", "https://pokeapi.co/api/v2/pokemon/10/", "Bicho"),
    Pokemon("Metapod", "https://pokeapi.co/api/v2/pokemon/11/", "Bicho"),
    Pokemon("Butterfree", "https://pokeapi.co/api/v2/pokemon/12/", "Bicho"),
    Pokemon("Weedle", "https://pokeapi.co/api/v2/pokemon/13/", "Bicho"),
    Pokemon("Kakuna", "https://pokeapi.co/api/v2/pokemon/14/", "Bicho"),
    Pokemon("Beedrill", "https://pokeapi.co/api/v2/pokemon/15/", "Bicho"),
    Pokemon("Pidgey", "https://pokeapi.co/api/v2/pokemon/16/", "Volador"),
    Pokemon("Pidgeotto", "https://pokeapi.co/api/v2/pokemon/17/", "Volador"),
    Pokemon("Pidgeot", "https://pokeapi.co/api/v2/pokemon/18/", "Volador"),
    Pokemon("Rattata", "https://pokeapi.co/api/v2/pokemon/19/", "Normal"),
    Pokemon("Raticate", "https://pokeapi.co/api/v2/pokemon/20/", "Normal")
)


fun getTypeColors(type: String): List<Color> {
    return when (type.lowercase()) {
        "planta" -> listOf(Color(0xFF78C850), Color(0xFF4E8234))
        "fuego" -> listOf(Color(0xFFF08030), Color(0xFFDD5D1C))
        "agua" -> listOf(Color(0xFF6890F0), Color(0xFF386CEB))
        "bicho" -> listOf(Color(0xFFA8B820), Color(0xFF6D7815))
        "volador" -> listOf(Color(0xFFA890F0), Color(0xFF6D5E9C))
        "normal" -> listOf(Color(0xFFA8A878), Color(0xFF6D6D4E))
        else -> listOf(Color.LightGray, Color.Gray)
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Semana03Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PokemonList(
                        pokemons = pokemonList,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


@Composable
fun PokemonList(pokemons: List<Pokemon>, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        itemsIndexed(pokemons) { index, pokemon ->
            PokemonCard(pokemon, index + 1)
        }
    }
}

@Composable
fun PokemonCard(pokemon: Pokemon, number: Int) {
    val gradientColors = getTypeColors(pokemon.type)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box(
            modifier = Modifier
                .background(Brush.horizontalGradient(gradientColors))
                .padding(16.dp)
        ) {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "#${number.toString().padStart(3, '0')}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(
                        text = pokemon.name,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // URL
                Text(
                    text = pokemon.url,
                    fontSize = 14.sp,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(6.dp))

                // Badge de tipo
                TypeBadge(type = pokemon.type)
            }
        }
    }
}


@Composable
fun TypeBadge(type: String) {
    Surface(
        color = Color.White.copy(alpha = 0.25f),
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(
            text = type,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.White,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PokemonListPreview() {
    Semana03Theme {
        PokemonList(pokemons = pokemonList)
    }
}
