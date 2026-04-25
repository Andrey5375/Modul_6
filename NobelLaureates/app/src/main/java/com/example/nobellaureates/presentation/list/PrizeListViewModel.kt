package com.example.nobellaureates.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nobellaureates.data.repository.NobelRepositoryImpl
import com.example.nobellaureates.domain.model.NobelPrize
import com.example.nobellaureates.domain.usecase.GetPrizesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.SharingStarted

sealed class PrizeListState {
    object Loading : PrizeListState()
    data class Success(val prizes: List<NobelPrize>) : PrizeListState()
    data class Error(val message: String) : PrizeListState()
}

class PrizeListViewModel : ViewModel() {
    private val getPrizesUseCase = GetPrizesUseCase(NobelRepositoryImpl())

    private val _allPrizes = MutableStateFlow<List<NobelPrize>>(emptyList())
    private val _loading = MutableStateFlow(true)
    private val _error = MutableStateFlow<String?>(null)

    val selectedYear = MutableStateFlow("")
    val selectedCategory = MutableStateFlow("")

    val availableYears: StateFlow<List<String>> = _allPrizes
        .combine(MutableStateFlow(Unit)) { prizes, _ ->
            listOf("") + prizes.map { it.awardYear }.distinct().sorted().reversed()
        }.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    val availableCategories: StateFlow<List<String>> = _allPrizes
        .combine(MutableStateFlow(Unit)) { prizes, _ ->
            listOf("") + prizes.map { it.category }.distinct().sorted()
        }.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    val state: StateFlow<PrizeListState> = combine(
        _allPrizes, _loading, _error, selectedYear, selectedCategory
    ) { prizes, loading, error, year, category ->
        when {
            loading -> PrizeListState.Loading
            error != null -> PrizeListState.Error(error)
            else -> {
                val filtered = prizes.filter { prize ->
                    (year.isEmpty() || prize.awardYear == year) &&
                    (category.isEmpty() || prize.category == category)
                }
                PrizeListState.Success(filtered)
            }
        }
    }.stateIn(viewModelScope, SharingStarted.Eagerly, PrizeListState.Loading)

    init {
        loadPrizes()
    }

    fun loadPrizes() {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            try {
                _allPrizes.value = getPrizesUseCase()
                _loading.value = false
            } catch (e: Exception) {
                _error.value = e.message ?: "Unknown error"
                _loading.value = false
            }
        }
    }
}
