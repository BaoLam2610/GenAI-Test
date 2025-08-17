package com.lambao.training.domain.usecase

import com.lambao.training.domain.model.Account
import com.lambao.training.domain.repository.AccountRepository
import com.lambao.training.domain.usecase.base.UseCase

/**
 * UseCase for getting account details by ID
 */
class GetAccountDetailUseCase(
    private val accountRepository: AccountRepository
) : UseCase<String, Account>() {

    override suspend operator fun invoke(params: String): Account {
        return accountRepository.getAccountById(params)
    }
}
