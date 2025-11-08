package com.example.retrofitexercise.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrofitexercise.data.model.PokemonBasic
import com.example.retrofitexercise.data.model.PokemonDetail
import com.example.retrofitexercise.data.repository.PokemonRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class PokemonUiState {
    object Loading : PokemonUiState()
    data class Success(val pokemonList: List<PokemonBasic>) : PokemonUiState()
    data class Error(val message: String) : PokemonUiState()
}

sealed class PokemonDetailUiState {
    object Idle : PokemonDetailUiState()
    object Loading : PokemonDetailUiState()
    data class Success(val pokemon: PokemonDetail) : PokemonDetailUiState()
    data class Error(val message: String) : PokemonDetailUiState()
}

class PokemonViewModel : ViewModel() {
    
    private val repository = PokemonRepository()
    
    private val _uiState = MutableStateFlow<PokemonUiState>(PokemonUiState.Loading)
    val uiState: StateFlow<PokemonUiState> = _uiState.asStateFlow()
    
    private val _detailUiState = MutableStateFlow<PokemonDetailUiState>(PokemonDetailUiState.Idle)
    val detailUiState: StateFlow<PokemonDetailUiState> = _detailUiState.asStateFlow()
    
    init {
        loadPokemonList()
    }
    
    fun loadPokemonList(limit: Int = 50, offset: Int = 0) {
        viewModelScope.launch {
            _uiState.value = PokemonUiState.Loading
            repository.getPokemonList(limit, offset)
                .onSuccess { pokemonList ->
                    _uiState.value = PokemonUiState.Success(pokemonList)
                }
                .onFailure { exception ->
                    _uiState.value = PokemonUiState.Error(
                        exception.message ?: "Error desconocido"
                    )
                }
        }
    }
    
    fun loadPokemonDetail(id: Int) {
        viewModelScope.launch {
            _detailUiState.value = PokemonDetailUiState.Loading
            repository.getPokemonDetail(id)
                .onSuccess { pokemon ->
                    _detailUiState.value = PokemonDetailUiState.Success(pokemon)
                }
                .onFailure { exception ->
                    _detailUiState.value = PokemonDetailUiState.Error(
                        exception.message ?: "Error desconocido"
                    )
                }
        }
    }
    
    fun clearDetailState() {
        _detailUiState.value = PokemonDetailUiState.Idle
    }
}
