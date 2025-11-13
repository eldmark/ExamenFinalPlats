package com.dmark123.examenplats.Data.Local.entity


import androidx.room.Embedded
import androidx.room.Relation

data class WordWithMeanings(
    @Embedded val word: WordEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "wordId"
    )
    val meanings: List<MeaningEntity>
)
