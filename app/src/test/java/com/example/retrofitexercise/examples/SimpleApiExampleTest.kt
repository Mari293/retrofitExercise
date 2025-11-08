package com.example.retrofitexercise.examples

import com.example.retrofitexercise.data.api.RetrofitClient
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.test.runTest
import org.junit.Test

/**
 * Ejemplos simples de pruebas de la API
 * Estos tests requieren conexión a Internet
 * 
 * Para ejecutar solo estos tests:
 * .\gradlew test --tests "SimpleApiExampleTest"
 */
class SimpleApiExampleTest {

    private val apiService = RetrofitClient.pokeApiService

    @Test
    fun `ejemplo 1 - obtener lista de 5 pokemon`() = runTest {
        // When: Hacemos una llamada a la API
        val response = apiService.getPokemonList(limit = 5, offset = 0)

        // Then: Verificamos la respuesta
        println("✅ Total de Pokémon en la API: ${response.count}")
        println("✅ Pokémon obtenidos: ${response.results.size}")
        
        response.results.forEachIndexed { index, pokemon ->
            println("   ${index + 1}. ${pokemon.name.capitalize()} - ID: ${pokemon.getId()}")
        }

        assertThat(response.results).hasSize(5)
        assertThat(response.results[0].name).isEqualTo("bulbasaur")
    }

    @Test
    fun `ejemplo 2 - obtener detalles de Pikachu`() = runTest {
        // When: Buscamos a Pikachu por ID
        val pikachu = apiService.getPokemonDetail(25)

        // Then: Mostramos sus datos
        println("\n✅ Detalles de ${pikachu.name.capitalize()}:")
        println("   ID: ${pikachu.id}")
        println("   Altura: ${pikachu.height / 10.0} m")
        println("   Peso: ${pikachu.weight / 10.0} kg")
        println("   Tipos: ${pikachu.types.joinToString { it.type.name }}")
        println("   Sprite: ${pikachu.sprites.frontDefault}")

        assertThat(pikachu.name).isEqualTo("pikachu")
        assertThat(pikachu.types[0].type.name).isEqualTo("electric")
    }

    @Test
    fun `ejemplo 3 - buscar pokemon por nombre`() = runTest {
        // When: Buscamos Charizard por nombre
        val charizard = apiService.getPokemonDetailByName("charizard")

        // Then: Mostramos información
        println("\n✅ ${charizard.name.capitalize()} encontrado:")
        println("   ID: ${charizard.id}")
        println("   Tipos: ${charizard.types.joinToString { it.type.name }}")
        
        assertThat(charizard.id).isEqualTo(6)
        assertThat(charizard.types).hasSize(2)
    }

    @Test
    fun `ejemplo 4 - comparar tres pokemon`() = runTest {
        // When: Obtenemos los 3 primeros Pokémon
        val bulbasaur = apiService.getPokemonDetail(1)
        val ivysaur = apiService.getPokemonDetail(2)
        val venusaur = apiService.getPokemonDetail(3)

        // Then: Comparamos sus pesos
        println("\n✅ Comparación de pesos:")
        println("   ${bulbasaur.name}: ${bulbasaur.weight / 10.0} kg")
        println("   ${ivysaur.name}: ${ivysaur.weight / 10.0} kg")
        println("   ${venusaur.name}: ${venusaur.weight / 10.0} kg")

        assertThat(bulbasaur.weight).isLessThan(ivysaur.weight)
        assertThat(ivysaur.weight).isLessThan(venusaur.weight)
    }

    @Test
    fun `ejemplo 5 - verificar estructura de respuesta`() = runTest {
        // When: Obtenemos un Pokémon
        val pokemon = apiService.getPokemonDetail(1)

        // Then: Verificamos que todos los campos existan
        println("\n✅ Verificando estructura de datos:")
        println("   ✓ ID presente: ${pokemon.id}")
        println("   ✓ Nombre presente: ${pokemon.name}")
        println("   ✓ Altura presente: ${pokemon.height}")
        println("   ✓ Peso presente: ${pokemon.weight}")
        println("   ✓ Tipos presente: ${pokemon.types.isNotEmpty()}")
        println("   ✓ Sprites presente: ${pokemon.sprites.frontDefault != null}")

        // Verificaciones
        assertThat(pokemon.id).isGreaterThan(0)
        assertThat(pokemon.name).isNotEmpty()
        assertThat(pokemon.height).isGreaterThan(0)
        assertThat(pokemon.weight).isGreaterThan(0)
        assertThat(pokemon.types).isNotEmpty()
    }
}
