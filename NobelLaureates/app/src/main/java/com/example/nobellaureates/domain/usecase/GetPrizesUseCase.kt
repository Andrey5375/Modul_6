package com.example.nobellaureates.domain.usecase

import com.example.nobellaureates.domain.model.NobelPrize
import com.example.nobellaureates.domain.repository.NobelRepository

class GetPrizesUseCase(private val repository: NobelRepository) {
    suspend operator fun invoke(): List<NobelPrize> = repository.getPrizes()
}
