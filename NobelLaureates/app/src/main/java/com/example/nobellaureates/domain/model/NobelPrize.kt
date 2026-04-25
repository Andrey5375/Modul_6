package com.example.nobellaureates.domain.model

data class Laureate(
    val id: String,
    val displayName: String,
    val portion: String,
    val motivation: String
)

data class NobelPrize(
    val awardYear: String,
    val category: String,
    val laureates: List<Laureate>
) {
    val firstLaureate: Laureate? get() = laureates.firstOrNull()
    val briefMotivation: String get() = firstLaureate?.motivation?.take(100)
        ?.let { if (it.length == 100) "$it..." else it } ?: ""
    val displayName: String get() = firstLaureate?.displayName ?: "Организация"
}
