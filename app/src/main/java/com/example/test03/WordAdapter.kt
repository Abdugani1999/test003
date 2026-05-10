package com.example.test03

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView

// Bu klass bazadagi ma'lumotlarni item_word.xml dizayniga joylashtirib beradi
class WordAdapter : ListAdapter<WordWithTranslations, WordAdapter.WordViewHolder>(WordDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WordViewHolder {
        // Har bir qator uchun item_word.xml ni yuklaymiz
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_word, parent, false)
        return WordViewHolder(view)
    }

    override fun onBindViewHolder(holder: WordViewHolder, position: Int) {
        // Ma'lumotni aniq bir qatorga bog'laymiz
        val item = getItem(position)
        holder.bind(item)
    }

    class WordViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val tvArticle: TextView = view.findViewById(R.id.tvArticle)
        private val tvGermanWord: TextView = view.findViewById(R.id.tvGermanWord)
        private val tvTranslations: TextView = view.findViewById(R.id.tvTranslations)

        fun bind(data: WordWithTranslations) {
            // Nemischa artikl va so'zni o'rnatamiz
            tvArticle.text = data.word.article
            tvGermanWord.text = data.word.wordDe

            // Barcha tarjimalarni vergul bilan ajratib bitta qatorga yig'amiz
            tvTranslations.text = data.translations.joinToString(", ") { it.translation }
        }
    }

    // Bu qism ro'yxat o'zgarganda (qidiruvda) faqat kerakli qatorlarni yangilashga yordam beradi
    class WordDiffCallback : DiffUtil.ItemCallback<WordWithTranslations>() {
        override fun areItemsTheSame(oldItem: WordWithTranslations, newItem: WordWithTranslations) =
            oldItem.word.id == newItem.word.id

        override fun areContentsTheSame(oldItem: WordWithTranslations, newItem: WordWithTranslations) =
            oldItem == newItem
    }
}