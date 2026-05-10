package com.example.test03

import androidx.room.withTransaction
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
class WordViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = WordDatabase.getDatabase(application).wordDao()

    private val _searchQuery = MutableStateFlow("")

    val allWords: LiveData<List<WordWithTranslations>> = _searchQuery
        .debounce(300)
        .distinctUntilChanged()
        .flatMapLatest { query ->
            if (query.isBlank()) {
                dao.getAllWordsWithTranslations()
            } else {
                dao.searchAll("%$query%")
            }
        }
        .flowOn(Dispatchers.IO)
        .asLiveData()

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun insertWordWithTranslations(word: WordEntity, translations: List<TranslationEntity>) =
        viewModelScope.launch(Dispatchers.IO) {
            val database = WordDatabase.getDatabase(getApplication())

            database.withTransaction {
                val newWordId = dao.insertWord(word)
                translations.forEach { translation ->
                    // word_id emas, wordId bo'lishi kerak:
                    dao.insertTranslation(translation.copy(wordId = newWordId))
                }
            }
        }
}