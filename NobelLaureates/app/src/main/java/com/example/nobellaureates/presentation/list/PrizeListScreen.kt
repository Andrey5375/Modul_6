package com.example.nobellaureates.presentation.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.nobellaureates.domain.model.NobelPrize

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrizeListScreen(
    onPrizeClick: (String, String) -> Unit,
    viewModel: PrizeListViewModel = viewModel()
) {
    val state by viewModel.state.collectAsState()
    val selectedYear by viewModel.selectedYear.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val availableYears by viewModel.availableYears.collectAsState()
    val availableCategories by viewModel.availableCategories.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Нобелевские лауреаты") }) }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            // Filters
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                DropdownSelector(
                    modifier = Modifier.weight(1f),
                    label = "Год",
                    options = availableYears,
                    selected = selectedYear,
                    onSelect = { viewModel.selectedYear.value = it }
                )
                DropdownSelector(
                    modifier = Modifier.weight(1f),
                    label = "Категория",
                    options = availableCategories,
                    selected = selectedCategory,
                    onSelect = { viewModel.selectedCategory.value = it }
                )
            }

            Box(modifier = Modifier.fillMaxSize()) {
                when (val s = state) {
                    is PrizeListState.Loading -> {
                        CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    }
                    is PrizeListState.Error -> {
                        Column(
                            modifier = Modifier.align(Alignment.Center),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("Ошибка: ${s.message}")
                            Spacer(Modifier.height(8.dp))
                            Button(onClick = { viewModel.loadPrizes() }) { Text("Повторить") }
                        }
                    }
                    is PrizeListState.Success -> {
                        if (s.prizes.isEmpty()) {
                            Text(
                                "Нет результатов",
                                modifier = Modifier.align(Alignment.Center)
                            )
                        } else {
                            LazyColumn(contentPadding = PaddingValues(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(s.prizes, key = { "${it.awardYear}_${it.category}" }) { prize ->
                                    PrizeItem(prize = prize, onClick = {
                                        onPrizeClick(prize.awardYear, prize.category)
                                    })
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PrizeItem(prize: NobelPrize, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AssistChip(onClick = {}, label = { Text(prize.awardYear) })
                AssistChip(onClick = {}, label = { Text(prize.category) })
            }
            Spacer(Modifier.height(4.dp))
            Text(prize.displayName, style = MaterialTheme.typography.titleMedium)
            if (prize.briefMotivation.isNotEmpty()) {
                Spacer(Modifier.height(4.dp))
                Text(
                    prize.briefMotivation,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownSelector(
    modifier: Modifier = Modifier,
    label: String,
    options: List<String>,
    selected: String,
    onSelect: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it },
        modifier = modifier
    ) {
        OutlinedTextField(
            value = if (selected.isEmpty()) "Все" else selected,
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier.menuAnchor().fillMaxWidth(),
            singleLine = true
        )
        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(if (option.isEmpty()) "Все" else option) },
                    onClick = { onSelect(option); expanded = false }
                )
            }
        }
    }
}
