package com.lambao.training.domain.repository

import com.lambao.training.domain.model.Account

interface AccountRepository {
    suspend fun getAccounts(): Result<List<Account>>
}
