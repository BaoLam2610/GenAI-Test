package com.lambao.training.data.repository

import com.lambao.training.data.local.LocalDataSource
import com.lambao.training.data.mapper.AccountMapper
import com.lambao.training.data.remote.RemoteDataSource
import com.lambao.training.domain.model.Account
import com.lambao.training.domain.repository.AccountRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class AccountRepositoryImpl(
    private val remoteDataSource: RemoteDataSource,
    private val localDataSource: LocalDataSource,
    private val mapper: AccountMapper
) : AccountRepository {

    override suspend fun getAccounts(): Flow<List<Account>> {
        return localDataSource.getAccounts().map { entities ->
            entities.map { mapper.mapToDomain(it) }
        }
    }

    override suspend fun getAccountById(id: String): Flow<Account?> {
        return localDataSource.getAccounts().map { entities ->
            entities.find { it.id == id }?.let { mapper.mapToDomain(it) }
        }
    }

    override suspend fun refreshAccounts() {
        try {
            val remoteAccounts = remoteDataSource.getAccounts()
            val entities = remoteAccounts.map { mapper.mapToEntity(it) }
            localDataSource.insertAccounts(entities)
        } catch (e: Exception) {
            // Handle error - local data remains available
            throw e
        }
    }
}
