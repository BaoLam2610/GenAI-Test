package com.lambao.training.domain.repository

import com.lambao.training.domain.entity.Account
import kotlinx.coroutines.flow.Flow

interface AccountRepository {
    suspend fun getAccounts(): Flow<List<Account>>
}
