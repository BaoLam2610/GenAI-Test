package com.lambao.training.domain.usecase

import com.lambao.training.domain.model.Account
import com.lambao.training.domain.repository.AccountRepository

class GetAccountsUseCase(
    private val accountRepository: AccountRepository
) {
    suspend operator fun invoke(): Result<List<Account>> {
        return accountRepository.getAccounts()
    }
}