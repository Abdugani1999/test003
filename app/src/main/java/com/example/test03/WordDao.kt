package com.example.test03

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface WordDao {
    // 1. So'zni qo'shish (U yangi yaratilgan ID ni qaytarishi shart: Long)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWord(word: WordEntity): Long

    // 2. Tarjimani qo'shish
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTranslation(translation: TranslationEntity)

    // 3. Qidiruv (Buni boya yozgan edik)
    @Transaction
    @Query("SELECT * FROM words WHERE word_de LIKE :query")
    fun searchAll(query: String): Flow<List<WordWithTranslations>>

    // 4. Hammasini olish
    @Transaction
    @Query("SELECT * FROM words ORDER BY word_de ASC")
    fun getAllWordsWithTranslations(): Flow<List<WordWithTranslations>>
}