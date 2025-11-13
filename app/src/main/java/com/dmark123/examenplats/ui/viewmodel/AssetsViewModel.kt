package com.dmark123.examenplats.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dmark123.examenplats.Data.Local.repository.AssetRepository
import com.dmark123.examenplats.Pages.AssetsUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AssetsViewModel(
    private val repository: AssetRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<AssetsUiState>(value = AssetsUiState.Loading)
    val uiState: StateFlow<AssetsUiState> = _uiState

    /**
     * Carga la lista de criptomonedas desde internet o localmente.
     */
    fun loadAssets(forceRemote: Boolean = true) {
        Log.d("AssetsViewModel", "loadAssets called with forceRemote: $forceRemote")
        viewModelScope.launch {
            _uiState.value = AssetsUiState.Loading
            try {
                Log.d("AssetsViewModel", "Calling repository.getAssets")
                val (assets, timestamp) = repository.getAssets(forceRemote)
                Log.d("AssetsViewModel", "Got ${assets.size} assets from repository")
                if (assets.isEmpty()) {
                    Log.w("AssetsViewModel", "No assets returned from repository")
                    _uiState.value = AssetsUiState.Error("No hay datos disponibles.")
                } else {
                    Log.d("AssetsViewModel", "Setting success state with ${assets.size} assets")
                    _uiState.value = AssetsUiState.Success(
                        assets = assets,
                        timestamp = timestamp,
                        isOffline = !forceRemote
                    )
                }
            } catch (e: Exception) {
                Log.e("AssetsViewModel", "Error loading assets", e)
                _uiState.value = AssetsUiState.Error("Error al cargar: ${e.message}")
            }
        }
    }

    /**
     * Guarda los datos localmente (modo offline).
     * Sobrescribe la base y guarda el timestamp en DataStore.
     */
    fun saveOfflineData() {
        viewModelScope.launch {
            try {
                val (assets, timestamp) = repository.getAssets(forceRemote = true)
                _uiState.value = AssetsUiState.Success(
                    assets = assets,
                    timestamp = timestamp,
                    isOffline = false
                )
            } catch (e: Exception) {
                _uiState.value = AssetsUiState.Error("No se pudo guardar offline: ${e.message}")
            }
        }
    }
}