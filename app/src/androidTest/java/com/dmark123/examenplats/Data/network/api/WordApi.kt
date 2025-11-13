package com.dmark123.examenplats.Data.network.api

import com.dmark123.simulacro.Data.network.dto.WordDto
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.http.*

class DictionaryApi(private val client: HttpClient) {

    suspend fun getWord(word: String): Result<WordDto> {
        return try {
            val response: List<WordDto> = client.get {
                url(word)
                contentType(ContentType.Application.Json)
            }.body()

            if (response.isNotEmpty()) {
                Result.success(response.first())
            } else {
                Result.failure(Exception("No results found"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
