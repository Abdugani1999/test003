package com.example.test03

import android.os.Bundle
import android.widget.EditText
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private val viewModel: WordViewModel by viewModels()
    private lateinit var adapter: WordAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rvWords = findViewById<RecyclerView>(R.id.rvWords)
        val etSearch = findViewById<EditText>(R.id.etSearch)

        adapter = WordAdapter()
        rvWords.layoutManager = LinearLayoutManager(this)
        rvWords.adapter = adapter

        viewModel.allWords.observe(this) { words ->
            adapter.submitList(words)
        }

        etSearch.addTextChangedListener { text ->
            viewModel.setSearchQuery(text.toString())
        }

        // Test uchun ma'lumot qo'shish
        addSampleDataOnce()
    }

    private fun addSampleDataOnce() {
        // Bu yerda wordId deb yozilishi shart
        val word = WordEntity(article = "der", wordDe = "Tisch")
        val translations = listOf(
            TranslationEntity(wordId = 0, translation = "stol"),
            TranslationEntity(wordId = 0, translation = "parta")
        )
        viewModel.insertWordWithTranslations(word, translations)
    }
}