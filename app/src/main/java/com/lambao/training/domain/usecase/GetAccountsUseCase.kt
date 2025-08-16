package com.lambao.training.domain.usecase

import com.lambao.training.domain.model.Account
import com.lambao.training.domain.repository.AccountRepository
import kotlinx.coroutines.flow.Flow

class GetAccountsUseCase(
    private val repository: AccountRepository
) {
    suspend operator fun invoke(): Flow<List<Account>> {
        return repository.getAccounts()
    }
}
