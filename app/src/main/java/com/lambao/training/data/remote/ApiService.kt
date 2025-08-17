package com.lambao.training.data.remote

import com.lambao.training.data.dto.AccountDto
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {
    @GET("accounts")
    suspend fun getAccounts(): Response<List<AccountDto>>
}
