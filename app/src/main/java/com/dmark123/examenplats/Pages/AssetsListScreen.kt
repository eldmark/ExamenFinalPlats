package com.dmark123.examenplats.Pages

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dmark123.examenplats.Data.Local.entity.AssetEntity
import com.dmark123.examenplats.ui.viewmodel.AssetsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AssetsListScreen(
    viewModel: AssetsViewModel,
    onAssetClick: (String) -> Unit,
    onOfflineClick: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.loadAssets()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Crypto Assets") },
                actions = {
                    IconButton(onClick = {
                        viewModel.loadAssets(forceRemote = true)
                    }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Refresh")
                    }
                    TextButton(onClick = {
                        onOfflineClick()
                    }) {
                        Text("Ver Offline", color = MaterialTheme.colorScheme.onPrimary)
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (uiState) {
                is AssetsUiState.Loading -> LoadingState()
                is AssetsUiState.Error -> ErrorState(
                    message = (uiState as AssetsUiState.Error).message,
                    onRetry = { viewModel.loadAssets(forceRemote = true) }
                )
                is AssetsUiState.Success -> {
                    val success = uiState as AssetsUiState.Success
                    SuccessState(
                        assets = success.assets,
                        timestamp = success.timestamp,
                        isOffline = success.isOffline,
                        onAssetClick = onAssetClick
                    )
                }
            }
        }
    }
}

@Composable
fun LoadingState() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            CircularProgressIndicator()
            Spacer(modifier = Modifier.height(16.dp))
            Text("Cargando criptomonedas...")
        }
    }
}

@Composable
fun ErrorState(message: String, onRetry: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Error: $message",
                color = Color.Red,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = onRetry) {
                Text("Reintentar")
            }
        }
    }
}

@Composable
fun SuccessState(
    assets: List<AssetEntity>,
    timestamp: String?,
    isOffline: Boolean,
    onAssetClick: (String) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        if (timestamp != null) {
            Text(
                text = if (isOffline)
                    "Viendo data del $timestamp"
                else
                    "Viendo data más reciente",
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .padding(8.dp),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodySmall
            )
        }

        if (assets.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("No hay datos disponibles")
            }
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(assets) { asset ->
                    AssetItem(asset = asset, onClick = { onAssetClick(asset.id) })
                    HorizontalDivider()
                }
            }
        }
    }
}

@Composable
fun AssetItem(asset: AssetEntity, onClick: () -> Unit) {
    val changeColor =
        if ((asset.changePercent24Hr?.toDoubleOrNull() ?: 0.0) >= 0) Color(0xFF4CAF50)
        else Color(0xFFF44336)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(asset.name, fontWeight = FontWeight.Bold)
            Text(asset.symbol, style = MaterialTheme.typography.bodySmall)
        }
        Column(horizontalAlignment = Alignment.End) {
            Text("$${String.format("%.2f", asset.priceUsd?.toDoubleOrNull() ?: 0.0)}")
            Text(
                "${String.format("%.2f", asset.changePercent24Hr?.toDoubleOrNull() ?: 0.0)}%",
                color = changeColor,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
