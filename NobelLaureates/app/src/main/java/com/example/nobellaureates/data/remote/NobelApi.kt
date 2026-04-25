package com.example.nobellaureates.data.remote

import com.example.nobellaureates.data.remote.dto.NobelResponseDto
import io.ktor.client.call.*
import io.ktor.client.request.*

class NobelApi {
    private val client = KtorClient.client
    private val baseUrl = KtorClient.BASE_URL

    suspend fun getPrizes(limit: Int = 100, offset: Int = 0): NobelResponseDto =
        client.get("$baseUrl/nobelPrizes") {
            parameter("limit", limit)
            parameter("offset", offset)
            parameter("sort", "desc")
        }.body()
}
