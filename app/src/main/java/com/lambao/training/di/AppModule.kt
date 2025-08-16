package com.lambao.training.di

import com.lambao.training.data.local.AppDatabase
import com.lambao.training.data.local.LocalDataSource
import com.lambao.training.data.mapper.AccountMapper
import com.lambao.training.data.remote.AccountApiService
import com.lambao.training.data.remote.RemoteDataSource
import com.lambao.training.data.repository.AccountRepositoryImpl
import com.lambao.training.domain.repository.AccountRepository
import com.lambao.training.domain.usecase.GetAccountByIdUseCase
import com.lambao.training.domain.usecase.GetAccountsUseCase
import com.lambao.training.domain.usecase.RefreshAccountsUseCase
import com.lambao.training.presentation.accountdetail.AccountDetailViewModel
import com.lambao.training.presentation.accounts.AccountsViewModel
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

val appModule = module {
    
    // Database
    single { AppDatabase.getDatabase(androidContext()) }
    single { get<AppDatabase>().accountDao() }
    
    // Network
    single {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        
        OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }
    
    single {
        Retrofit.Builder()
            .baseUrl("https://689bef8058a27b18087c7b97.mockapi.io/")
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
    
    single<AccountApiService> { get<Retrofit>().create(AccountApiService::class.java) }
    
    // Data Sources
    single<RemoteDataSource> { RemoteDataSource(get()) }
    single<LocalDataSource> { LocalDataSource(get()) }
    
    // Mapper
    single { AccountMapper }
    
    // Repository
    single<AccountRepository> { AccountRepositoryImpl(get(), get(), get()) }
    
    // Use Cases
    single { GetAccountsUseCase(get()) }
    single { GetAccountByIdUseCase(get()) }
    single { RefreshAccountsUseCase(get()) }
    
    // ViewModels
    viewModel { AccountsViewModel(get(), get()) }
    viewModel { AccountDetailViewModel(get()) }
}
