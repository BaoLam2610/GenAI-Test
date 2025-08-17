package com.lambao.training.di

import com.lambao.training.presentation.viewmodel.AccountListViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {
    viewModel {
        AccountListViewModel(get())
    }
}
