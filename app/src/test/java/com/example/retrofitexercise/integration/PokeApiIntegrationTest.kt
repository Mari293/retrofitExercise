package com.example.retrofitexercise.integration

import com.example.retrofitexercise.data.api.RetrofitClient
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Ignore
import org.junit.Test

/**
 * Test de integración que prueba la API real de PokeAPI
 * Requiere conexión a Internet para ejecutarse
 * 
 * Estos tests están marcados como @Ignore por defecto para no requerir conexión
 * Elimina @Ignore para ejecutarlos cuando tengas Internet
 */
@OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
@Ignore("Integration tests - requires Internet connection")
class PokeApiIntegrationTest {

    private val testDispatcher = StandardTestDispatcher()
    private val apiService = RetrofitClient.pokeApiService

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun teardown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `fetch pokemon list from real API`() = runTest {
        // When
        val response = apiService.getPokemonList(limit = 10, offset = 0)

        // Then
        assertThat(response.count).isGreaterThan(0)
        assertThat(response.results).isNotEmpty()
        assertThat(response.results.size).isAtMost(10)
        assertThat(response.results[0].name).isNotEmpty()
        assertThat(response.results[0].url).contains("pokemon")
    }

    @Test
    fun `fetch pikachu details from real API`() = runTest {
        // When
        val pokemon = apiService.getPokemonDetail(25)

        // Then
        assertThat(pokemon.id).isEqualTo(25)
        assertThat(pokemon.name).isEqualTo("pikachu")
        assertThat(pokemon.height).isGreaterThan(0)
        assertThat(pokemon.weight).isGreaterThan(0)
        assertThat(pokemon.types).isNotEmpty()
        assertThat(pokemon.types[0].type.name).isEqualTo("electric")
    }

    @Test
    fun `fetch bulbasaur by name from real API`() = runTest {
        // When
        val pokemon = apiService.getPokemonDetailByName("bulbasaur")

        // Then
        assertThat(pokemon.id).isEqualTo(1)
        assertThat(pokemon.name).isEqualTo("bulbasaur")
        assertThat(pokemon.types).hasSize(2)
        assertThat(pokemon.types.map { it.type.name }).contains("grass")
        assertThat(pokemon.types.map { it.type.name }).contains("poison")
    }

    @Test
    fun `fetch charizard details from real API`() = runTest {
        // When
        val pokemon = apiService.getPokemonDetail(6)

        // Then
        assertThat(pokemon.id).isEqualTo(6)
        assertThat(pokemon.name).isEqualTo("charizard")
        assertThat(pokemon.sprites.frontDefault).isNotNull()
        assertThat(pokemon.sprites.other?.officialArtwork?.frontDefault).isNotNull()
    }

    @Test
    fun `fetch pokemon list with pagination`() = runTest {
        // When
        val firstPage = apiService.getPokemonList(limit = 5, offset = 0)
        val secondPage = apiService.getPokemonList(limit = 5, offset = 5)

        // Then
        assertThat(firstPage.results).hasSize(5)
        assertThat(secondPage.results).hasSize(5)
        assertThat(firstPage.results[0].name).isNotEqualTo(secondPage.results[0].name)
        assertThat(firstPage.next).isNotNull()
    }

    @Test
    fun `verify pokemon sprites are accessible`() = runTest {
        // When
        val pokemon = apiService.getPokemonDetail(1)

        // Then
        assertThat(pokemon.sprites.frontDefault).isNotNull()
        assertThat(pokemon.sprites.frontDefault).contains("sprites")
        assertThat(pokemon.sprites.frontDefault).contains("pokemon")
    }

    @Test
    fun `fetch multiple pokemon and verify unique ids`() = runTest {
        // When
        val pokemon1 = apiService.getPokemonDetail(1)
        val pokemon2 = apiService.getPokemonDetail(2)
        val pokemon3 = apiService.getPokemonDetail(3)

        // Then
        val ids = listOf(pokemon1.id, pokemon2.id, pokemon3.id)
        assertThat(ids).containsNoDuplicates()
        assertThat(ids).containsExactly(1, 2, 3)
    }

    @Test
    fun `verify pokemon types are correctly formatted`() = runTest {
        // When
        val pokemon = apiService.getPokemonDetail(1) // Bulbasaur

        // Then
        pokemon.types.forEach { typeSlot ->
            assertThat(typeSlot.type.name).isNotEmpty()
            assertThat(typeSlot.type.url).contains("type")
            assertThat(typeSlot.slot).isGreaterThan(0)
        }
    }
}
