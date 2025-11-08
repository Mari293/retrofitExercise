package com.example.retrofitexercise.data.model

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class PokemonModelTest {

    @Test
    fun `PokemonBasic getId extracts correct id from url`() {
        // Given
        val pokemon = PokemonBasic(
            name = "pikachu",
            url = "https://pokeapi.co/api/v2/pokemon/25/"
        )

        // When
        val id = pokemon.getId()

        // Then
        assertThat(id).isEqualTo(25)
    }

    @Test
    fun `PokemonBasic getImageUrl returns correct url`() {
        // Given
        val pokemon = PokemonBasic(
            name = "bulbasaur",
            url = "https://pokeapi.co/api/v2/pokemon/1/"
        )

        // When
        val imageUrl = pokemon.getImageUrl()

        // Then
        assertThat(imageUrl).isEqualTo(
            "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/1.png"
        )
    }

    @Test
    fun `PokemonBasic handles different id formats`() {
        // Given
        val pokemon1 = PokemonBasic("test1", "https://pokeapi.co/api/v2/pokemon/100/")
        val pokemon2 = PokemonBasic("test2", "https://pokeapi.co/api/v2/pokemon/999/")

        // When
        val id1 = pokemon1.getId()
        val id2 = pokemon2.getId()

        // Then
        assertThat(id1).isEqualTo(100)
        assertThat(id2).isEqualTo(999)
    }

    @Test
    fun `PokemonDetail contains all required fields`() {
        // Given
        val sprites = PokemonSprites(
            frontDefault = "front.png",
            frontShiny = "shiny.png",
            backDefault = "back.png",
            other = null
        )
        
        val types = listOf(
            PokemonTypeSlot(1, PokemonType("electric", "type_url"))
        )

        // When
        val pokemon = PokemonDetail(
            id = 25,
            name = "pikachu",
            height = 4,
            weight = 60,
            types = types,
            sprites = sprites
        )

        // Then
        assertThat(pokemon.id).isEqualTo(25)
        assertThat(pokemon.name).isEqualTo("pikachu")
        assertThat(pokemon.height).isEqualTo(4)
        assertThat(pokemon.weight).isEqualTo(60)
        assertThat(pokemon.types).hasSize(1)
        assertThat(pokemon.sprites.frontDefault).isEqualTo("front.png")
    }

    @Test
    fun `PokemonSprites handles null values correctly`() {
        // Given
        val sprites = PokemonSprites(
            frontDefault = "front.png",
            frontShiny = null,
            backDefault = null,
            other = null
        )

        // Then
        assertThat(sprites.frontDefault).isNotNull()
        assertThat(sprites.frontShiny).isNull()
        assertThat(sprites.backDefault).isNull()
        assertThat(sprites.other).isNull()
    }

    @Test
    fun `PokemonTypeSlot contains correct type information`() {
        // Given
        val type = PokemonType(name = "fire", url = "https://pokeapi.co/api/v2/type/10/")
        val typeSlot = PokemonTypeSlot(slot = 1, type = type)

        // Then
        assertThat(typeSlot.slot).isEqualTo(1)
        assertThat(typeSlot.type.name).isEqualTo("fire")
        assertThat(typeSlot.type.url).contains("type/10")
    }

    @Test
    fun `OfficialArtwork can be accessed from sprites`() {
        // Given
        val officialArtwork = OfficialArtwork(
            frontDefault = "https://artwork.url/image.png"
        )
        val otherSprites = OtherSprites(officialArtwork = officialArtwork)
        val sprites = PokemonSprites(
            frontDefault = "front.png",
            frontShiny = null,
            backDefault = null,
            other = otherSprites
        )

        // When
        val artworkUrl = sprites.other?.officialArtwork?.frontDefault

        // Then
        assertThat(artworkUrl).isNotNull()
        assertThat(artworkUrl).contains("artwork.url")
    }
}
