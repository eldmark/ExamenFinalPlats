package com.dmark123.examenplats.Pages

import com.dmark123.examenplats.Data.Local.entity.AssetEntity


sealed class AssetsUiState {
    object Loading : AssetsUiState()
    data class Success(
        val assets: List<AssetEntity>,
        val timestamp: String?,
        val isOffline: Boolean
    ) : AssetsUiState()
    data class Error(val message: String) : AssetsUiState()
}