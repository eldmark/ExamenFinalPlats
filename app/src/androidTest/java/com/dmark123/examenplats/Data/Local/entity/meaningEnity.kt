package com.dmark123.examenplats.Data.Local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "meanings")
data class MeaningEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val wordId: Int,
    val partOfSpeech: String,
    val definition: String
)
