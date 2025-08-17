package com.lambao.training.di

import com.lambao.training.presentation.accounts.AccountsViewModel
import com.lambao.training.presentation.detail.AccountDetailViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

/**
 * Koin module for Presentation layer dependencies
 */
val presentationModule = module {

    // ViewModels
    viewModel {
        AccountsViewModel(get())
    }

    viewModel {
        AccountDetailViewModel(get(), get())
    }
}
