package com.example.test03

import androidx.room.Embedded
import androidx.room.Relation

data class WordWithTranslations(
    @Embedded val word: WordEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "word_id" // BU MUHIM: TranslationEntity'dagi @ColumnInfo nomi
    )
    val translations: List<TranslationEntity>
)