package com.lambao.training.di

import com.lambao.training.domain.usecase.GetAccountsUseCase
import org.koin.dsl.module

val useCaseModule = module {
    factory {
        GetAccountsUseCase(get())
    }
}
