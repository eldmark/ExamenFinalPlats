package com.dmark123.examenplats.Data.network.api

import android.util.Log
import com.dmark123.examenplats.Data.network.HttpClientFactory
import com.dmark123.examenplats.Data.network.dto.AssetDetailResponse
import com.dmark123.examenplats.Data.network.dto.AssetDto
import com.dmark123.examenplats.Data.network.dto.AssetListResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class CoinCapApiService(private val client: HttpClient) {

    suspend fun getAssets(): List<AssetDto> {
        Log.d("CoinCapApiService", "getAssets called")
        try {
            val url = "https://api.coincap.io/v2/assets"
            Log.d("CoinCapApiService", "Making request to: $url")
            val response: AssetListResponse = client.get(url).body()
            Log.d("CoinCapApiService", "getAssets successful, got ${response.data.size} assets")
            return response.data
        } catch (e: Exception) {
            Log.e("CoinCapApiService", "Error in getAssets", e)
            throw e
        }
    }

    suspend fun getAssetDetail(id: String): AssetDto {
        Log.d("CoinCapApiService", "getAssetDetail called for id: $id")
        try {
            val url = "https://api.coincap.io/v2/assets/$id"
            Log.d("CoinCapApiService", "Making request to: $url")
            val response: AssetDetailResponse = client.get(url).body()
            Log.d("CoinCapApiService", "getAssetDetail successful for id: $id")
            return response.data
        } catch (e: Exception) {
            Log.e("CoinCapApiService", "Error in getAssetDetail for id: $id", e)
            throw e
        }
    }

    companion object {
        fun create(): CoinCapApiService {
            Log.d("CoinCapApiService", "Creating CoinCapApiService")
            val client = HttpClientFactory.create()
            return CoinCapApiService(client)
        }
    }
}
