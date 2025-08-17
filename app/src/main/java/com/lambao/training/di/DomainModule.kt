package com.lambao.training.di

import com.lambao.training.domain.usecase.GetAccountDetailUseCase
import com.lambao.training.domain.usecase.GetAccountsUseCase
import org.koin.dsl.module

/**
 * Koin module for Domain layer dependencies
 */
val domainModule = module {

    // Use Cases
    factory {
        GetAccountsUseCase(get())
    }

    factory {
        GetAccountDetailUseCase(get())
    }
}
