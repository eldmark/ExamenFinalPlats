package com.dmark123.examenplats.Data.Local.repository

import com.dmark123.simulacro.Data.Local.Dao.WordDao
import com.dmark123.simulacro.Data.Local.entity.MeaningEntity
import com.dmark123.simulacro.Data.Local.entity.WordEntity
import com.dmark123.simulacro.Data.Local.entity.WordWithMeanings


// WordRepository.kt
class WordRepository(private val wordDao: WordDao) {

    suspend fun getAllWordsWithMeanings(): List<WordWithMeanings> {
        return wordDao.getAllWordsWithMeanings()
    }

    suspend fun insertWordWithMeanings(word: WordEntity, meanings: List<MeaningEntity>) {
        val wordId = wordDao.insertWord(word).toInt()
        meanings.forEach {
            wordDao.insertMeaning(it.copy(wordId = wordId))
        }
    }

    suspend fun clearAll() = wordDao.clearAll()
}
