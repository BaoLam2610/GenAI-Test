package com.lambao.training.domain.entity

data class Account(
    val id: String,
    val accountHolderName: String,
    val balance: String,
    val accountNumber: String,
    val currency: String,
    val createdAt: String
)