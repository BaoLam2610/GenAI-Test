package com.lambao.training.data.local

import com.lambao.training.data.entity.AccountEntity
import kotlinx.coroutines.flow.Flow

class LocalDataSource(
    private val accountDao: AccountDao
) {
    fun getAccounts(): Flow<List<AccountEntity>> {
        return accountDao.getAllAccounts()
    }

    suspend fun getAccountById(id: String): Flow<AccountEntity?> {
        return accountDao.getAccountById(id)
    }

    suspend fun insertAccounts(accounts: List<AccountEntity>) {
        accountDao.insertAccounts(accounts)
    }

    suspend fun deleteAllAccounts() {
        accountDao.deleteAllAccounts()
    }
}
