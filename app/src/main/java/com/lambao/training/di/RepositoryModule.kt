package com.lambao.training.di

import com.lambao.training.data.repository.AccountRepositoryImpl
import com.lambao.training.domain.repository.AccountRepository
import org.koin.dsl.module

val repositoryModule = module {
    single<AccountRepository> {
        AccountRepositoryImpl(get())
    }
}
