package com.example.retrofitexercise.viewmodel

import com.example.retrofitexercise.data.model.PokemonBasic
import com.example.retrofitexercise.data.model.PokemonDetail
import com.example.retrofitexercise.data.model.PokemonSprites
import com.example.retrofitexercise.data.model.PokemonType
import com.example.retrofitexercise.data.model.PokemonTypeSlot
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class PokemonViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var viewModel: PokemonViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = PokemonViewModel()
    }

    @After
    fun teardown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `viewModel starts with Loading state`() = runTest {
        // When - ViewModel is initialized (in setup)
        
        // Then
        val initialState = viewModel.uiState.value
        assertThat(initialState).isInstanceOf(PokemonUiState.Loading::class.java)
    }

    @Test
    fun `detailUiState starts as Idle`() = runTest {
        // When - ViewModel is initialized
        
        // Then
        val initialState = viewModel.detailUiState.value
        assertThat(initialState).isInstanceOf(PokemonDetailUiState.Idle::class.java)
    }

    @Test
    fun `clearDetailState sets detailUiState to Idle`() = runTest {
        // Given
        viewModel.loadPokemonDetail(1)
        advanceUntilIdle()

        // When
        viewModel.clearDetailState()

        // Then
        val state = viewModel.detailUiState.value
        assertThat(state).isInstanceOf(PokemonDetailUiState.Idle::class.java)
    }

    @Test
    fun `PokemonUiState sealed class has correct subclasses`() {
        // Given
        val loading: PokemonUiState = PokemonUiState.Loading
        val success: PokemonUiState = PokemonUiState.Success(emptyList())
        val error: PokemonUiState = PokemonUiState.Error("Test error")

        // Then
        assertThat(loading).isInstanceOf(PokemonUiState.Loading::class.java)
        assertThat(success).isInstanceOf(PokemonUiState.Success::class.java)
        assertThat(error).isInstanceOf(PokemonUiState.Error::class.java)
    }

    @Test
    fun `PokemonDetailUiState sealed class has correct subclasses`() {
        // Given
        val idle: PokemonDetailUiState = PokemonDetailUiState.Idle
        val loading: PokemonDetailUiState = PokemonDetailUiState.Loading
        
        val mockPokemon = PokemonDetail(
            id = 1,
            name = "test",
            height = 1,
            weight = 1,
            types = emptyList(),
            sprites = PokemonSprites(null, null, null, null)
        )
        val success: PokemonDetailUiState = PokemonDetailUiState.Success(mockPokemon)
        val error: PokemonDetailUiState = PokemonDetailUiState.Error("Test error")

        // Then
        assertThat(idle).isInstanceOf(PokemonDetailUiState.Idle::class.java)
        assertThat(loading).isInstanceOf(PokemonDetailUiState.Loading::class.java)
        assertThat(success).isInstanceOf(PokemonDetailUiState.Success::class.java)
        assertThat(error).isInstanceOf(PokemonDetailUiState.Error::class.java)
    }

    @Test
    fun `Success state contains pokemon list`() {
        // Given
        val pokemonList = listOf(
            PokemonBasic("pikachu", "https://pokeapi.co/api/v2/pokemon/25/"),
            PokemonBasic("bulbasaur", "https://pokeapi.co/api/v2/pokemon/1/")
        )

        // When
        val successState = PokemonUiState.Success(pokemonList)

        // Then
        assertThat(successState.pokemonList).hasSize(2)
        assertThat(successState.pokemonList[0].name).isEqualTo("pikachu")
        assertThat(successState.pokemonList[1].name).isEqualTo("bulbasaur")
    }

    @Test
    fun `Error state contains error message`() {
        // Given
        val errorMessage = "Network connection failed"

        // When
        val errorState = PokemonUiState.Error(errorMessage)

        // Then
        assertThat(errorState.message).isEqualTo(errorMessage)
    }

    @Test
    fun `DetailSuccess state contains pokemon detail`() {
        // Given
        val pokemon = PokemonDetail(
            id = 25,
            name = "pikachu",
            height = 4,
            weight = 60,
            types = listOf(
                PokemonTypeSlot(1, PokemonType("electric", "url"))
            ),
            sprites = PokemonSprites("front.png", null, null, null)
        )

        // When
        val successState = PokemonDetailUiState.Success(pokemon)

        // Then
        assertThat(successState.pokemon.id).isEqualTo(25)
        assertThat(successState.pokemon.name).isEqualTo("pikachu")
        assertThat(successState.pokemon.types).hasSize(1)
    }
}
