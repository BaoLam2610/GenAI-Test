package com.lambao.training.data.repository

import com.lambao.training.data.mapper.AccountMapper
import com.lambao.training.data.remote.ApiService
import com.lambao.training.domain.model.Account
import com.lambao.training.domain.repository.AccountRepository

class AccountRepositoryImpl(
    private val apiService: ApiService
) : AccountRepository {
    
    override suspend fun getAccounts(): Result<List<Account>> {
        return try {
            val response = apiService.getAccounts()
            if (response.isSuccessful) {
                val accountDtos = response.body() ?: emptyList()
                val accounts = AccountMapper.mapDtoListToDomainList(accountDtos)
                Result.success(accounts)
            } else {
                Result.failure(Exception("Failed to fetch accounts: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
