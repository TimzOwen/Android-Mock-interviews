package com.timzowen.sheepify.di

import com.timzowen.sheepify.repository.ArticleRepository
import com.timzowen.sheepify.ui.screens.ArticleViewModel
import org.koin.dsl.module
import org.koin.androidx.viewmodel.dsl.viewModel

val appModule = module {

    single { ArticleRepository() }
    viewModel { ArticleViewModel(get()) }
}