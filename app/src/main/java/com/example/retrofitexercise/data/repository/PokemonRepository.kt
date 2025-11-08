package com.example.retrofitexercise.data.repository

import com.example.retrofitexercise.data.api.RetrofitClient
import com.example.retrofitexercise.data.model.PokemonBasic
import com.example.retrofitexercise.data.model.PokemonDetail

class PokemonRepository {
    
    private val apiService = RetrofitClient.pokeApiService
    
    suspend fun getPokemonList(limit: Int = 20, offset: Int = 0): Result<List<PokemonBasic>> {
        return try {
            val response = apiService.getPokemonList(limit, offset)
            Result.success(response.results)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getPokemonDetail(id: Int): Result<PokemonDetail> {
        return try {
            val response = apiService.getPokemonDetail(id)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getPokemonDetailByName(name: String): Result<PokemonDetail> {
        return try {
            val response = apiService.getPokemonDetailByName(name)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
