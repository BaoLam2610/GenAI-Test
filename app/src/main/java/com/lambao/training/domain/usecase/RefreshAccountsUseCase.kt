package com.lambao.training.domain.usecase

import com.lambao.training.domain.repository.AccountRepository

class RefreshAccountsUseCase(
    private val repository: AccountRepository
) {
    suspend operator fun invoke() {
        repository.refreshAccounts()
    }
}
