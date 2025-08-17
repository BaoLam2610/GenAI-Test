package com.lambao.training.domain.usecase

import com.lambao.training.domain.model.Account
import com.lambao.training.domain.repository.AccountRepository
import com.lambao.training.domain.usecase.base.NoParamsFlowUseCase
import kotlinx.coroutines.flow.Flow

/**
 * UseCase for getting all accounts
 * Returns Flow for reactive updates
 */
class GetAccountsUseCase(
    private val accountRepository: AccountRepository
) : NoParamsFlowUseCase<List<Account>>() {

    override operator fun invoke(): Flow<List<Account>> {
        return accountRepository.getAccounts()
    }
}
