package com.dmark123.examenplats.ui.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dmark123.examenplats.Data.Local.repository.AssetRepository
import com.dmark123.examenplats.Pages.AssetDetailUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AssetDetailViewModel(
    private val repository: AssetRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<AssetDetailUiState>(AssetDetailUiState.Loading)
    val uiState: StateFlow<AssetDetailUiState> = _uiState

    /**
     * Carga el detalle del asset desde la API o localmente.
     * Si no hay conexión, intenta cargar los datos guardados.
     */
    fun loadAssetDetail(id: String, forceRemote: Boolean = true) {
        viewModelScope.launch {
            _uiState.value = AssetDetailUiState.Loading
            try {
                val (asset, timestamp) = repository.getAssetDetail(id, forceRemote)
                if (asset == null) {
                    _uiState.value = AssetDetailUiState.Error("No se encontró información local.")
                } else {
                    _uiState.value = AssetDetailUiState.Success(
                        asset = asset,
                        timestamp = timestamp,
                        isOffline = !forceRemote
                    )
                }
            } catch (e: Exception) {
                _uiState.value = AssetDetailUiState.Error("Error al cargar detalle: ${e.message}")
            }
        }
    }
}
