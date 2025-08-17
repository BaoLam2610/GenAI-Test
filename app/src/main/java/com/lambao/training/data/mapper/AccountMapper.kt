package com.lambao.training.data.mapper

import com.lambao.training.data.dto.AccountDto
import com.lambao.training.domain.model.Account

object AccountMapper {
    fun mapDtoToDomain(dto: AccountDto): Account {
        return Account(
            id = dto.id,
            accountHolderName = dto.accountHolderName,
            balance = dto.balance,
            accountNumber = dto.accountNumber,
            currency = dto.currency,
            createdAt = dto.createdAt
        )
    }
    
    fun mapDtoListToDomainList(dtoList: List<AccountDto>): List<Account> {
        return dtoList.map { mapDtoToDomain(it) }
    }
}
