package com.lambao.training.data.remote

import com.lambao.training.data.dto.AccountDto
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * Retrofit API service interface for network calls
 * Following Clean Architecture principles
 */
interface ApiService {

    /**
     * Get all accounts from the API
     */
    @GET("accounts")
    suspend fun getAccounts(): List<AccountDto>

    /**
     * Get account details by ID
     */
    @GET("accounts/{id}")
    suspend fun getAccountById(@Path("id") id: String): AccountDto
}