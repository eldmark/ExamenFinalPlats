package com.dmark123.examenplats.Data.Local.db

import androidx.databinding.adapters.Converters
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.dmark123.simulacro.Data.Local.Dao.WordDao
import com.dmark123.simulacro.Data.Local.entity.MeaningEntity
import com.dmark123.simulacro.Data.Local.entity.WordEntity


@Database(entities = [WordEntity::class, MeaningEntity::class], version = 1)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun wordDao(): WordDao
}