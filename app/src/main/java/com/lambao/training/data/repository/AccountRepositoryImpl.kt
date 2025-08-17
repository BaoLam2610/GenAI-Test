package com.lambao.training.data.repository

import com.lambao.training.data.mapper.AccountMapper.toDomain
import com.lambao.training.data.remote.RemoteDataSource
import com.lambao.training.domain.model.Account
import com.lambao.training.domain.repository.AccountRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

/**
 * Implementation of AccountRepository
 * Coordinates between RemoteDataSource and LocalDataSource (if needed)
 * Following Clean Architecture principles
 */
class AccountRepositoryImpl(
    private val remoteDataSource: RemoteDataSource
) : AccountRepository {

    /**
     * Get all accounts from remote source
     * Returns Flow for reactive updates
     */
    override fun getAccounts(): Flow<List<Account>> = flow {
        try {
            val accountsDto = remoteDataSource.getAccounts()
            val accounts = accountsDto.toDomain()
            emit(accounts)
        } catch (e: Exception) {
            throw e
        }
    }

    /**
     * Get account details by ID from remote source
     */
    override suspend fun getAccountById(id: String): Account {
        return try {
            val accountDto = remoteDataSource.getAccountById(id)
            accountDto.toDomain()
        } catch (e: Exception) {
            throw e
        }
    }
}
