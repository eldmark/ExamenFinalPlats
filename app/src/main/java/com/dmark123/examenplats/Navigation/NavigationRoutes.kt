package com.dmark123.examenplats.Navigation

import kotlinx.serialization.Serializable

/**
 * Objetos de datos serializables para la navegación
 */
@Serializable
object AssetsListRoute

@Serializable
data class AssetDetailRoute(
    val assetId: String
)