package com.dmark123.examenplats.Data.Local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.dmark123.examenplats.Data.Local.Dao.AssetDao
import com.dmark123.examenplats.Data.Local.entity.AssetEntity

@Database(entities = [AssetEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun assetDao(): AssetDao
}