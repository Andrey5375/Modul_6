package com.example.nobellaureates.presentation.detail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.nobellaureates.data.repository.NobelRepositoryImpl
import com.example.nobellaureates.domain.model.NobelPrize
import com.example.nobellaureates.domain.usecase.GetPrizesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class PrizeDetailState {
    object Loading : PrizeDetailState()
    data class Success(val prize: NobelPrize) : PrizeDetailState()
    data class Error(val message: String) : PrizeDetailState()
}

class PrizeDetailViewModel(
    private val awardYear: String,
    private val category: String
) : ViewModel() {
    private val getPrizesUseCase = GetPrizesUseCase(NobelRepositoryImpl())
    private val _state = MutableStateFlow<PrizeDetailState>(PrizeDetailState.Loading)
    val state: StateFlow<PrizeDetailState> = _state

    init { load() }

    fun load() {
        viewModelScope.launch {
            _state.value = PrizeDetailState.Loading
            try {
                val prizes = getPrizesUseCase()
                val prize = prizes.find { it.awardYear == awardYear && it.category == category }
                if (prize != null) _state.value = PrizeDetailState.Success(prize)
                else _state.value = PrizeDetailState.Error("Премия не найдена")
            } catch (e: Exception) {
                _state.value = PrizeDetailState.Error(e.message ?: "Ошибка")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrizeDetailScreen(
    awardYear: String,
    category: String,
    onBack: () -> Unit,
    viewModel: PrizeDetailViewModel = viewModel(factory = object : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            @Suppress("UNCHECKED_CAST")
            return PrizeDetailViewModel(awardYear, category) as T
        }
    })
) {
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Детали премии") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
                    }
                }
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            when (val s = state) {
                is PrizeDetailState.Loading -> CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                is PrizeDetailState.Error -> {
                    Column(modifier = Modifier.align(Alignment.Center), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Ошибка: ${s.message}")
                        Spacer(Modifier.height(8.dp))
                        Button(onClick = { viewModel.load() }) { Text("Повторить") }
                    }
                }
                is PrizeDetailState.Success -> {
                    val prize = s.prize
                    Column(
                        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            AssistChip(onClick = {}, label = { Text(prize.awardYear) })
                            AssistChip(onClick = {}, label = { Text(prize.category) })
                        }

                        prize.laureates.forEach { laureate ->
                            Card(modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text("Лауреат", style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Text(laureate.displayName, style = MaterialTheme.typography.titleMedium)
                                    if (laureate.portion.isNotEmpty() && laureate.portion != "1") {
                                        Text("Доля: ${laureate.portion}", style = MaterialTheme.typography.bodySmall)
                                    }
                                    if (laureate.motivation.isNotEmpty()) {
                                        Spacer(Modifier.height(4.dp))
                                        Text("Мотивация:", style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        Text(laureate.motivation, style = MaterialTheme.typography.bodyMedium)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
