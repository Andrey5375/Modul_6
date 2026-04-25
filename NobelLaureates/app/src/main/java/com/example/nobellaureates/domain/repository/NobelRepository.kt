package com.example.nobellaureates.domain.repository

import com.example.nobellaureates.domain.model.NobelPrize

interface NobelRepository {
    suspend fun getPrizes(): List<NobelPrize>
}
