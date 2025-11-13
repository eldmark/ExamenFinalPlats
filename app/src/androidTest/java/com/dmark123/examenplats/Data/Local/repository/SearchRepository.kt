package com.dmark123.examenplats.Data.Local.repository

import com.dmark123.simulacro.Data.Local.Dao.WordDao
import com.dmark123.simulacro.Data.Local.entity.MeaningEntity
import com.dmark123.simulacro.Data.Local.entity.WordEntity
import com.dmark123.simulacro.Data.network.api.DictionaryApi

class SearchRepository(
    private val wordDao: WordDao,
    private val api: DictionaryApi
) {
    suspend fun fetchAndSaveWord(word: String): Result<Unit> {
        val result = api.getWord(word)
        return result.mapCatching { dto ->
            val wordEntity = WordEntity(
                word = dto.word,
                phonetic = dto.phonetic ?: ""
            )

            val meanings = dto.meanings?.mapNotNull { meaning ->
                val definition = meaning.definitions?.firstOrNull()?.definition
                if (meaning.partOfSpeech != null && definition != null) {
                    MeaningEntity(
                        wordId = 0,
                        partOfSpeech = meaning.partOfSpeech,
                        definition = definition
                    )
                } else null
            } ?: emptyList()

            insertWordWithMeanings(wordEntity, meanings)
        }
    }

    suspend fun getAllWordsWithMeanings() = wordDao.getAllWordsWithMeanings()
    suspend fun insertWordWithMeanings(word: WordEntity, meanings: List<MeaningEntity>) {
        val id = wordDao.insertWord(word).toInt()
        meanings.forEach { wordDao.insertMeaning(it.copy(wordId = id)) }
    }

    suspend fun clearAll() = wordDao.clearAll()
}