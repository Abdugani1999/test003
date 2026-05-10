package com.example.test03

import androidx.room.*

@Entity(
    tableName = "words",
    indices = [
        Index(value = ["word_de"]),
        Index(value = ["word_de", "article", "type"], unique = true),
        Index(value = ["is_favorite"])
    ]
)
data class WordEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "word_de", collate = ColumnInfo.NOCASE) val wordDe: String,
    @ColumnInfo(defaultValue = "") val article: String = "",
    @ColumnInfo(defaultValue = "other") val type: String = "other",
    @ColumnInfo(name = "is_favorite", defaultValue = "0") val isFavorite: Boolean = false
)