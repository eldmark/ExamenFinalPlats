package com.dmark123.examenplats.Pages

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import com.dmark123.examenplats.Data.Local.entity.AssetEntity
import com.dmark123.examenplats.Pages.AssetDetailUiState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dmark123.examenplats.ui.viewmodel.AssetDetailViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AssetDetailScreen(
    viewModel: AssetDetailViewModel,
    assetId: String,
    onBackClick: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(assetId) {
        viewModel.loadAssetDetail(assetId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle de Criptomoneda") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Volver"
                        )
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
                is AssetDetailUiState.Loading -> DetailLoadingState()
                is AssetDetailUiState.Error -> DetailErrorState((uiState as AssetDetailUiState.Error).message)
                is AssetDetailUiState.Success -> {
                    val success = uiState as AssetDetailUiState.Success
                    DetailSuccessState(
                        asset = success.asset,
                        timestamp = success.timestamp,
                        isOffline = success.isOffline
                    )
                }
            }
        }
    }
}

@Composable
fun DetailLoadingState() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator()
    }
}

@Composable
fun DetailErrorState(message: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(
            text = "Error: $message",
            color = Color.Red,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun DetailSuccessState(
    asset: AssetEntity,
    timestamp: String?,
    isOffline: Boolean
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Estado online/offline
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
            Spacer(modifier = Modifier.height(12.dp))
        }

        // Nombre y símbolo
        Text(
            text = "${asset.name} (${asset.symbol})",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Precio
        Text(
            text = "Precio: $${String.format("%.2f", asset.priceUsd?.toDoubleOrNull() ?: 0.0)} USD",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Cambio porcentual
        val changeColor =
            if (asset.changePercent24Hr?.toDoubleOrNull() ?: 0.0 >= 0) Color(0xFF4CAF50)
            else Color(0xFFF44336)

        Text(
            text = "Cambio 24h: ${String.format("%.2f", asset.changePercent24Hr?.toDoubleOrNull() ?: 0.0)}%",
            color = changeColor,
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Otros detalles
        InfoRow("Supply", asset.supply)
        InfoRow("Max Supply", asset.maxSupply)
        InfoRow("Market Cap (USD)", asset.marketCapUsd)
    }
}

@Composable
fun InfoRow(label: String, value: String?) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, fontWeight = FontWeight.Medium)
        Text(value ?: "N/A", textAlign = TextAlign.End)
    }
}
