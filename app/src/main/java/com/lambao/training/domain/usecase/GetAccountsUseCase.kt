package com.lambao.training.domain.usecase

import com.lambao.training.domain.entity.Account
import com.lambao.training.domain.repository.AccountRepository
import kotlinx.coroutines.flow.Flow

class GetAccountsUseCase(
    private val accountRepository: AccountRepository
) {
    suspend operator fun invoke(): Flow<List<Account>> {
        return accountRepository.getAccounts()
    }
}