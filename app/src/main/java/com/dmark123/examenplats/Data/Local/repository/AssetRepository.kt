package com.dmark123.examenplats.Data.Local.repository

import android.util.Log
import com.dmark123.examenplats.Data.Local.Dao.AssetDao
import com.dmark123.examenplats.Data.Local.PreferencesManager
import com.dmark123.examenplats.Data.Local.entity.AssetEntity
import com.dmark123.examenplats.Data.network.api.CoinCapApiService
import kotlinx.coroutines.flow.first
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class AssetRepository(
    private val api: CoinCapApiService,
    private val dao: AssetDao,
    private val prefs: PreferencesManager
) {

    suspend fun fetchAssetsFromApi(): List<AssetEntity> {
        Log.d("AssetRepository", "fetchAssetsFromApi called")
        val dtoList = api.getAssets()
        Log.d("AssetRepository", "API returned ${dtoList.size} assets")
        return dtoList.map {
            AssetEntity(
                id = it.id,
                name = it.name,
                symbol = it.symbol,
                priceUsd = it.priceUsd,
                changePercent24Hr = it.changePercent24Hr,
                supply = it.supply,
                maxSupply = it.maxSupply,
                marketCapUsd = it.marketCapUsd
            )
        }
    }

    suspend fun getAssets(forceRemote: Boolean): Pair<List<AssetEntity>, String?> {
        Log.d("AssetRepository", "getAssets called with forceRemote: $forceRemote")
        return try {
            if (forceRemote) {
                Log.d("AssetRepository", "Fetching assets from API")
                val assets = fetchAssetsFromApi()
                Log.d("AssetRepository", "Clearing local database")
                dao.deleteAll()
                Log.d("AssetRepository", "Inserting ${assets.size} assets to database")
                dao.insertAll(assets)
                val timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"))
                Log.d("AssetRepository", "Saving timestamp: $timestamp")
                prefs.saveLastSyncTime(timestamp)
                assets to timestamp
            } else {
                Log.d("AssetRepository", "Fetching assets from local database")
                val localAssets = dao.getAllAssets().first()
                val time = prefs.lastSyncTime.first()
                Log.d("AssetRepository", "Got ${localAssets.size} local assets")
                localAssets to time
            }
        } catch (e: Exception) {
            Log.e("AssetRepository", "Error in getAssets, falling back to local", e)
            val localAssets = dao.getAllAssets().first()
            val time = prefs.lastSyncTime.first()
            localAssets to time
        }
    }

    suspend fun getAssetDetail(id: String, forceRemote: Boolean): Pair<AssetEntity?, String?> {
        Log.d("AssetRepository", "getAssetDetail called with id: $id and forceRemote: $forceRemote")
        return try {
            if (forceRemote) {
                Log.d("AssetRepository", "Fetching asset detail from API")
                val dto = api.getAssetDetail(id)
                Log.d("AssetRepository", "Got asset detail from API")
                val entity = AssetEntity(
                    id = dto.id,
                    name = dto.name,
                    symbol = dto.symbol,
                    priceUsd = dto.priceUsd,
                    changePercent24Hr = dto.changePercent24Hr,
                    supply = dto.supply,
                    maxSupply = dto.maxSupply,
                    marketCapUsd = dto.marketCapUsd
                )
                Log.d("AssetRepository", "Inserting asset to database")
                dao.insertAsset(entity)
                val timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"))
                Log.d("AssetRepository", "Saving timestamp: $timestamp")
                prefs.saveLastSyncTime(timestamp)
                entity to timestamp
            } else {
                Log.d("AssetRepository", "Fetching asset from local database")
                val local = dao.getAssetById(id)
                val time = prefs.lastSyncTime.first()
                Log.d("AssetRepository", "Got asset from local database")
                local to time
            }
        } catch (e: Exception) {
            Log.e("AssetRepository", "Error in getAssetDetail, falling back to local", e)
            val local = dao.getAssetById(id)
            val time = prefs.lastSyncTime.first()
            local to time
        }
    }
}
