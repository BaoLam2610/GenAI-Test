package com.lambao.training.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "accounts")
data class AccountEntity(
    @PrimaryKey
    val id: String,
    val accountHolderName: String,
    val accountNumber: String,
    val balance: Double,
    val currency: String,
    val createdAt: String,
    val lastUpdated: Long = System.currentTimeMillis()
)
