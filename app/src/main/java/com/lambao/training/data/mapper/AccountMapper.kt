package com.lambao.training.data.mapper

import com.lambao.training.data.dto.AccountDto
import com.lambao.training.domain.model.Account

/**
 * Mapper to transform between DTO and Domain models
 * Following Clean Architecture principles
 */
object AccountMapper {

    /**
     * Convert AccountDto to Account domain model
     */
    fun AccountDto.toDomain(): Account {
        return Account(
            id = this.id,
            createdAt = this.createdAt,
            accountHolderName = this.accountHolderName,
            balance = this.balance,
            accountNumber = this.accountNumber,
            currency = this.currency
        )
    }

    /**
     * Convert list of AccountDto to list of Account domain models
     */
    fun List<AccountDto>.toDomain(): List<Account> {
        return this.map { it.toDomain() }
    }
}