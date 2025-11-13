package com.dmark123.examenplats.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.dmark123.examenplats.Data.Local.repository.AssetRepository

class ViewModelFactory(
    private val repository: AssetRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(AssetsViewModel::class.java) ->
                AssetsViewModel(repository) as T
            modelClass.isAssignableFrom(AssetDetailViewModel::class.java) ->
                AssetDetailViewModel(repository) as T
            else -> throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}

