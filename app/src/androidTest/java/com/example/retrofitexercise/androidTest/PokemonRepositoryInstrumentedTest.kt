package com.example.retrofitexercise.androidTest

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.retrofitexercise.data.repository.PokemonRepository
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.runBlocking
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Test instrumentado que se ejecuta en un dispositivo Android
 * Prueba el repositorio con la API real
 */
@RunWith(AndroidJUnit4::class)
class PokemonRepositoryInstrumentedTest {

    private lateinit var repository: PokemonRepository

    @Before
    fun setup() {
        repository = PokemonRepository()
    }

    @Test
    fun getPokemonList_returnsSuccessWithData() = runBlocking {
        // When
        val result = repository.getPokemonList(limit = 20)

        // Then
        assertThat(result.isSuccess).isTrue()
        val pokemonList = result.getOrNull()
        assertThat(pokemonList).isNotNull()
        assertThat(pokemonList).isNotEmpty()
        assertThat(pokemonList?.size).isAtMost(20)
    }

    @Test
    fun getPokemonDetail_validId_returnsSuccess() = runBlocking {
        // When
        val result = repository.getPokemonDetail(25) // Pikachu

        // Then
        assertThat(result.isSuccess).isTrue()
        val pokemon = result.getOrNull()
        assertThat(pokemon).isNotNull()
        assertThat(pokemon?.id).isEqualTo(25)
        assertThat(pokemon?.name).isEqualTo("pikachu")
    }

    @Test
    fun getPokemonDetailByName_validName_returnsSuccess() = runBlocking {
        // When
        val result = repository.getPokemonDetailByName("bulbasaur")

        // Then
        assertThat(result.isSuccess).isTrue()
        val pokemon = result.getOrNull()
        assertThat(pokemon).isNotNull()
        assertThat(pokemon?.name).isEqualTo("bulbasaur")
        assertThat(pokemon?.id).isEqualTo(1)
    }

    @Test
    fun getPokemonDetail_invalidId_returnsFailure() = runBlocking {
        // When
        val result = repository.getPokemonDetail(999999)

        // Then
        assertThat(result.isFailure).isTrue()
    }

    @Test
    fun getPokemonDetailByName_invalidName_returnsFailure() = runBlocking {
        // When
        val result = repository.getPokemonDetailByName("notapokemon12345")

        // Then
        assertThat(result.isFailure).isTrue()
    }

    @Test
    fun getPokemonList_withOffset_returnsCorrectPage() = runBlocking {
        // When
        val firstPage = repository.getPokemonList(limit = 5, offset = 0)
        val secondPage = repository.getPokemonList(limit = 5, offset = 5)

        // Then
        assertThat(firstPage.isSuccess).isTrue()
        assertThat(secondPage.isSuccess).isTrue()
        
        val firstList = firstPage.getOrNull()
        val secondList = secondPage.getOrNull()
        
        assertThat(firstList?.get(0)?.name)
            .isNotEqualTo(secondList?.get(0)?.name)
    }
}
