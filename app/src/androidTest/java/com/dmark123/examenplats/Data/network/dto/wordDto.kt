package com.dmark123.examenplats.Data.network.dto

import kotlinx.serialization.Serializable

@Serializable
data class DefinitionDto(
    val definition: String? = null
)

@Serializable
data class MeaningDto(
    val partOfSpeech: String? = null,
    val definitions: List<DefinitionDto>? = null
)

@Serializable
data class WordDto(
    val word: String,
    val phonetic: String? = null,
    val meanings: List<MeaningDto>? = null
)