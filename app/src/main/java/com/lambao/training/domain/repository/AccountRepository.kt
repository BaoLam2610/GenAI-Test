package com.lambao.training.domain.repository

import com.lambao.training.domain.model.Account
import kotlinx.coroutines.flow.Flow

interface AccountRepository {
    suspend fun getAccounts(): Flow<List<Account>>
    suspend fun getAccountById(id: String): Flow<Account?>
    suspend fun refreshAccounts()
}
