package com.dmark123.examenplats.Data.network.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AssetListResponse(
    val data: List<AssetDto>
)

@Serializable
data class AssetDetailResponse(
    val data: AssetDto
)

@Serializable
data class AssetDto(
    val id: String,
    val rank: String? = null,
    val symbol: String,
    val name: String,
    val supply: String? = null,
    @SerialName("maxSupply") val maxSupply: String? = null,
    @SerialName("marketCapUsd") val marketCapUsd: String? = null,
    @SerialName("priceUsd") val priceUsd: String? = null,
    @SerialName("changePercent24Hr") val changePercent24Hr: String? = null
)
