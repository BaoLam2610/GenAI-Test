package com.lambao.training.di

import com.lambao.training.data.remote.ApiService
import com.lambao.training.data.remote.RemoteDataSource
import com.lambao.training.data.repository.AccountRepositoryImpl
import com.lambao.training.domain.repository.AccountRepository
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

/**
 * Koin module for Data layer dependencies
 */
val dataModule = module {

    // OkHttp Client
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

    // Retrofit
    single {
        Retrofit.Builder()
            .baseUrl("https://689bef8058a27b18087c7b97.mockapi.io/")
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    // API Service
    single<ApiService> {
        get<Retrofit>().create(ApiService::class.java)
    }

    // Remote Data Source
    single {
        RemoteDataSource(get())
    }

    // Repository
    single<AccountRepository> {
        AccountRepositoryImpl(get())
    }
}