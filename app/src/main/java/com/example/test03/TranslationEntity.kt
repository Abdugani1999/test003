package com.example.test03

import androidx.room.*

@Entity(
    tableName = "translations",
    foreignKeys = [ForeignKey(
        entity = WordEntity::class,
        parentColumns = ["id"],
        childColumns = ["word_id"], // Bazadagi ustun nomi
        onDelete = ForeignKey.CASCADE
    )],
    indices = [
        Index(value = ["word_id"]),
        Index(value = ["translation"])
    ]
)
data class TranslationEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "word_id") val wordId: Long,
    @ColumnInfo(collate = ColumnInfo.NOCASE) val translation: String,
    val lang: String = "uz"
)