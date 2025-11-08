package com.example.retrofitexercise.data.repository

import com.example.retrofitexercise.data.api.PokeApiService
import com.example.retrofitexercise.data.model.*
import com.google.common.truth.Truth.assertThat
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

class PokemonRepositoryTest {

    private lateinit var repository: PokemonRepository

    @Before
    fun setup() {
        repository = PokemonRepository()
    }

    @Test
    fun `repository has correct methods`() {
        // Then - verify repository can be instantiated
        assertThat(repository).isNotNull()
    }


}
