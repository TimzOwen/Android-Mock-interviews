package com.timzowen.sheepify.repository

import com.timzowen.sheepify.data.Article
import kotlinx.coroutines.delay

class ArticleRepository {
    suspend fun getAllArticles(): List<Article> {
        delay(2000)

        return listOf(
            Article("1", "The Code Master", "Write good readable code"),
            Article("2", "MVVM Architecture", "Good modern android patterns"),
            Article("3", "Compose Ui", "Good reusable components"),
            Article("4", "Navigation 3", "great navigation and back stack"),
        )
    }
}