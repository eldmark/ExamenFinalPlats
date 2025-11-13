package com.dmark123.examenplats.Data.Local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "assets")
data class AssetEntity(
    @PrimaryKey val id: String,
    val name: String,
    val symbol: String,
    val priceUsd: String?,
    val changePercent24Hr: String?,
    val supply: String?,
    val maxSupply: String?,
    val marketCapUsd: String?
)