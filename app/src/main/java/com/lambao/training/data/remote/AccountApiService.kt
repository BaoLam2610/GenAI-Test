package com.lambao.training.data.remote

import com.lambao.training.data.dto.AccountDto
import retrofit2.http.GET
import retrofit2.http.Path

interface AccountApiService {
    
    @GET("accounts")
    suspend fun getAccounts(): List<AccountDto>
    
    @GET("accounts/{id}")
    suspend fun getAccountById(@Path("id") id: String): AccountDto
}
