package com.lambao.training.presentation.accounts

import com.lambao.training.domain.model.Account

data class AccountsState(
    val accounts: List<Account> = emptyList(),
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val error: String? = null,
    val selectedAccount: Account? = null
)
