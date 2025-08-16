package com.lambao.training.presentation.accountdetail

import com.lambao.training.domain.model.Account

data class AccountDetailState(
    val account: Account? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)
