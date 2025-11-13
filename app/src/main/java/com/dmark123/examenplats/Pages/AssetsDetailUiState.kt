package com.dmark123.examenplats.Pages

import com.dmark123.examenplats.Data.Local.entity.AssetEntity

sealed class AssetDetailUiState {
    object Loading : AssetDetailUiState()
    data class Success(
        val asset: AssetEntity,
        val timestamp: String?,
        val isOffline: Boolean
    ) : AssetDetailUiState()
    data class Error(val message: String) : AssetDetailUiState()
}

