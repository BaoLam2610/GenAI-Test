package com.lambao.training.data.remote

import com.lambao.training.data.dto.AccountDto

/**
 * Remote data source for handling API calls
 * Following Clean Architecture principles
 */
class RemoteDataSource(
    private val apiService: ApiService
) {

    /**
     * Fetch all accounts from the API
     */
    suspend fun getAccounts(): List<AccountDto> {
        return apiService.getAccounts()
    }

    /**
     * Fetch account details by ID from the API
     */
    suspend fun getAccountById(id: String): AccountDto {
        return apiService.getAccountById(id)
    }
}
