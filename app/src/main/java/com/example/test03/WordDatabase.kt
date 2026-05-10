package com.example.test03

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// Ikkala jadval (Entity) ham shu yerda bo'lishi shart!
@Database(
    entities = [WordEntity::class, TranslationEntity::class],
    version = 1, // Agar yangi baza bo'lsa, 1 dan boshlagan ma'qul
    exportSchema = false
)
abstract class WordDatabase : RoomDatabase() {

    // WordDao ni bazaga ulaymiz
    abstract fun wordDao(): WordDao

    companion object {
        @Volatile
        private var INSTANCE: WordDatabase? = null

        fun getDatabase(context: Context): WordDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    WordDatabase::class.java,
                    "word_database"
                )
                    // MANA SHU QATOR BAZANI ASSETS'DAN KO'CHIRIB OLADI:
                    .createFromAsset("databases/lugat_bazasi.db")

                    .fallbackToDestructiveMigration() // Versiya o'zgarsa xatolikni oldini oladi
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}