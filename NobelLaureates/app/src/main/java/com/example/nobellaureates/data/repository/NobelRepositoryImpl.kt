package com.example.nobellaureates.data.repository

import com.example.nobellaureates.data.remote.NobelApi
import com.example.nobellaureates.data.remote.dto.LaureateDto
import com.example.nobellaureates.domain.model.Laureate
import com.example.nobellaureates.domain.model.NobelPrize
import com.example.nobellaureates.domain.repository.NobelRepository

class NobelRepositoryImpl : NobelRepository {
    private val api = NobelApi()

    override suspend fun getPrizes(): List<NobelPrize> {
        val response = api.getPrizes(limit = 100)
        return response.nobelPrizes.map { dto ->
            NobelPrize(
                awardYear = dto.awardYear,
                category = dto.category.en,
                laureates = dto.laureates.map { it.toLaureate() }
            )
        }
    }

    private fun LaureateDto.toLaureate(): Laureate = Laureate(
        id = id,
        displayName = fullName?.en ?: orgName?.en ?: "Unknown",
        portion = portion,
        motivation = motivation?.en ?: ""
    )
}
