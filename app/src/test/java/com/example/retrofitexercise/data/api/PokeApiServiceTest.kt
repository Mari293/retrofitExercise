package com.example.retrofitexercise.data.api

import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.runBlocking
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Before
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class PokeApiServiceTest {

    private lateinit var mockWebServer: MockWebServer
    private lateinit var apiService: PokeApiService

    @Before
    fun setup() {
        mockWebServer = MockWebServer()
        apiService = Retrofit.Builder()
            .baseUrl(mockWebServer.url("/"))
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PokeApiService::class.java)
    }

    @After
    fun teardown() {
        mockWebServer.shutdown()
    }

    @Test
    fun `getPokemonList returns successful response`() = runBlocking {
        // Given
        val mockResponse = """
            {
                "count": 1302,
                "next": "https://pokeapi.co/api/v2/pokemon?offset=20&limit=20",
                "previous": null,
                "results": [
                    {
                        "name": "bulbasaur",
                        "url": "https://pokeapi.co/api/v2/pokemon/1/"
                    },
                    {
                        "name": "ivysaur",
                        "url": "https://pokeapi.co/api/v2/pokemon/2/"
                    }
                ]
            }
        """.trimIndent()

        mockWebServer.enqueue(
            MockResponse()
                .setBody(mockResponse)
                .setResponseCode(200)
        )

        // When
        val response = apiService.getPokemonList(limit = 20, offset = 0)

        // Then
        assertThat(response.count).isEqualTo(1302)
        assertThat(response.results).hasSize(2)
        assertThat(response.results[0].name).isEqualTo("bulbasaur")
        assertThat(response.results[1].name).isEqualTo("ivysaur")
    }

    @Test
    fun `getPokemonDetail returns correct pokemon data`() = runBlocking {
        // Given
        val mockResponse = """
            {
                "id": 25,
                "name": "pikachu",
                "height": 4,
                "weight": 60,
                "types": [
                    {
                        "slot": 1,
                        "type": {
                            "name": "electric",
                            "url": "https://pokeapi.co/api/v2/type/13/"
                        }
                    }
                ],
                "sprites": {
                    "front_default": "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/25.png",
                    "front_shiny": "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/shiny/25.png",
                    "back_default": null,
                    "other": {
                        "official-artwork": {
                            "front_default": "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/25.png"
                        }
                    }
                }
            }
        """.trimIndent()

        mockWebServer.enqueue(
            MockResponse()
                .setBody(mockResponse)
                .setResponseCode(200)
        )

        // When
        val response = apiService.getPokemonDetail(25)

        // Then
        assertThat(response.id).isEqualTo(25)
        assertThat(response.name).isEqualTo("pikachu")
        assertThat(response.height).isEqualTo(4)
        assertThat(response.weight).isEqualTo(60)
        assertThat(response.types).hasSize(1)
        assertThat(response.types[0].type.name).isEqualTo("electric")
    }

    @Test
    fun `getPokemonDetailByName returns correct pokemon data`() = runBlocking {
        // Given
        val mockResponse = """
            {
                "id": 1,
                "name": "bulbasaur",
                "height": 7,
                "weight": 69,
                "types": [
                    {
                        "slot": 1,
                        "type": {
                            "name": "grass",
                            "url": "https://pokeapi.co/api/v2/type/12/"
                        }
                    },
                    {
                        "slot": 2,
                        "type": {
                            "name": "poison",
                            "url": "https://pokeapi.co/api/v2/type/4/"
                        }
                    }
                ],
                "sprites": {
                    "front_default": "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/1.png",
                    "front_shiny": null,
                    "back_default": null,
                    "other": null
                }
            }
        """.trimIndent()

        mockWebServer.enqueue(
            MockResponse()
                .setBody(mockResponse)
                .setResponseCode(200)
        )

        // When
        val response = apiService.getPokemonDetailByName("bulbasaur")

        // Then
        assertThat(response.id).isEqualTo(1)
        assertThat(response.name).isEqualTo("bulbasaur")
        assertThat(response.types).hasSize(2)
        assertThat(response.types[0].type.name).isEqualTo("grass")
        assertThat(response.types[1].type.name).isEqualTo("poison")
    }

    @Test
    fun `api request sends correct query parameters`() = runBlocking {
        // Given
        mockWebServer.enqueue(
            MockResponse()
                .setBody("""{"count":0,"next":null,"previous":null,"results":[]}""")
                .setResponseCode(200)
        )

        // When
        apiService.getPokemonList(limit = 50, offset = 100)

        // Then
        val request = mockWebServer.takeRequest()
        assertThat(request.path).contains("limit=50")
        assertThat(request.path).contains("offset=100")
    }
}
