package com.example.nobellaureates.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NobelResponseDto(
    @SerialName("nobelPrizes") val nobelPrizes: List<NobelPrizeDto> = emptyList()
)

@Serializable
data class NobelPrizeDto(
    @SerialName("awardYear") val awardYear: String = "",
    @SerialName("category") val category: CategoryDto = CategoryDto(),
    @SerialName("dateAwarded") val dateAwarded: String? = null,
    @SerialName("prizeAmount") val prizeAmount: Long? = null,
    @SerialName("laureates") val laureates: List<LaureateDto> = emptyList()
)

@Serializable
data class CategoryDto(
    @SerialName("en") val en: String = "",
    @SerialName("se") val se: String? = null,
    @SerialName("no") val no: String? = null
)

@Serializable
data class LaureateDto(
    @SerialName("id") val id: String = "",
    @SerialName("knowledgeType") val knowledgeType: String? = null,
    @SerialName("fullName") val fullName: NameDto? = null,
    @SerialName("orgName") val orgName: NameDto? = null,
    @SerialName("portion") val portion: String = "",
    @SerialName("sortOrder") val sortOrder: String = "",
    @SerialName("motivation") val motivation: MotivationDto? = null,
    @SerialName("links") val links: List<LinkDto> = emptyList()
)

@Serializable
data class NameDto(
    @SerialName("en") val en: String? = null,
    @SerialName("se") val se: String? = null,
    @SerialName("no") val no: String? = null
)

@Serializable
data class MotivationDto(
    @SerialName("en") val en: String? = null,
    @SerialName("se") val se: String? = null,
    @SerialName("no") val no: String? = null
)

@Serializable
data class LinkDto(
    @SerialName("rel") val rel: String = "",
    @SerialName("href") val href: String = "",
    @SerialName("action") val action: String = "",
    @SerialName("types") val types: String = ""
)
