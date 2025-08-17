package com.lambao.training.domain.repository

import com.lambao.training.domain.model.Account
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for Account data operations
 * Following Clean Architecture principles - Domain layer defines the contract
 */
interface AccountRepository {

    /**
     * Get all accounts as a Flow for reactive updates
     */
    fun getAccounts(): Flow<List<Account>>

    /**
     * Get account details by ID
     */
    suspend fun getAccountById(id: String): Account
}
