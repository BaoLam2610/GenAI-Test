package com.lambao.training.domain.model

/**
 * Domain model for Account
 * Clean representation for UI layer representing financial account information
 */
data class Account(
    val id: String,
    val createdAt: String,
    val accountHolderName: String,
    val balance: String,
    val accountNumber: String,
    val currency: String
)