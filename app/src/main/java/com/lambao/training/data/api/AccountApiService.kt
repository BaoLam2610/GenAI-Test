package com.lambao.training.data.api

import com.lambao.training.data.dto.AccountDto
import retrofit2.http.GET

interface AccountApiService {
    @GET("accounts")
    suspend fun getAccounts(): List<AccountDto>
}
