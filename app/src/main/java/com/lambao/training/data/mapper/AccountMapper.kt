package com.lambao.training.data.mapper

import com.lambao.training.data.dto.AccountDto
import com.lambao.training.data.entity.AccountEntity
import com.lambao.training.domain.model.Account

object AccountMapper {
    
    fun mapToEntity(dto: AccountDto): AccountEntity {
        return AccountEntity(
            id = dto.id,
            accountHolderName = dto.accountHolderName,
            accountNumber = dto.accountNumber,
            balance = dto.balance.toDoubleOrNull() ?: 0.0,
            currency = dto.currency,
            createdAt = dto.createdAt
        )
    }
    
    fun mapToDomain(entity: AccountEntity): Account {
        return Account(
            id = entity.id,
            accountHolderName = entity.accountHolderName,
            accountNumber = entity.accountNumber,
            balance = entity.balance,
            currency = entity.currency,
            createdAt = entity.createdAt
        )
    }
    
    fun mapToDomain(dto: AccountDto): Account {
        return Account(
            id = dto.id,
            accountHolderName = dto.accountHolderName,
            accountNumber = dto.accountNumber,
            balance = dto.balance.toDoubleOrNull() ?: 0.0,
            currency = dto.currency,
            createdAt = dto.createdAt
        )
    }
}
