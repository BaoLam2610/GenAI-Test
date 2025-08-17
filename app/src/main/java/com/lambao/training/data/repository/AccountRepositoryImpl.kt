package com.lambao.training.data.repository

import com.lambao.training.data.api.AccountApiService
import com.lambao.training.domain.entity.Account
import com.lambao.training.domain.repository.AccountRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class AccountRepositoryImpl(
    private val apiService: AccountApiService
) : AccountRepository {
    
    override suspend fun getAccounts(): Flow<List<Account>> = flow {
        try {
            val accountDtos = apiService.getAccounts()
            val accounts = accountDtos.map { dto ->
                Account(
                    id = dto.id,
                    accountHolderName = dto.accountHolderName,
                    balance = dto.balance,
                    accountNumber = dto.accountNumber,
                    currency = dto.currency,
                    createdAt = dto.createdAt
                )
            }
            emit(accounts)
        } catch (e: Exception) {
            emit(emptyList())
        }
    }
}
