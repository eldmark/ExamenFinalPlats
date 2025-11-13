package com.dmark123.examenplats.Data.Local.Dao

import androidx.room.*
import com.dmark123.simulacro.Data.Local.entity.MeaningEntity
import com.dmark123.simulacro.Data.Local.entity.WordEntity
import com.dmark123.simulacro.Data.Local.entity.WordWithMeanings

@Dao
interface WordDao {
    @Transaction
    @Query("SELECT * FROM words ORDER BY id DESC")
    suspend fun getAllWordsWithMeanings(): List<WordWithMeanings>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWord(word: WordEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMeaning(meaning: MeaningEntity)

    @Query("DELETE FROM words")
    suspend fun clearAll()

    @Query("DELETE FROM words WHERE id = :wordId")
    suspend fun deleteWordById(wordId: Long)

    @Query("DELETE FROM meanings WHERE wordId = :wordId")
    suspend fun deleteMeaningsByWordId(wordId: Long)
    @Query("SELECT * FROM words WHERE id = :wordId")
    suspend fun getWordById(wordId: Long): WordEntity?

    @Query("SELECT * FROM meanings WHERE wordId = :wordId")
    suspend fun getMeaningsByWordId(wordId: Long): List<MeaningEntity>

    @Query("SELECT * FROM words WHERE word LIKE :query ORDER BY id DESC")
    suspend fun searchWords(query: String): List<WordEntity>
}
