package com.lambao.training.presentation.accountdetail

import androidx.lifecycle.ViewModel
import com.lambao.training.domain.model.Account
import com.lambao.training.domain.usecase.GetAccountByIdUseCase
import com.lambao.training.presentation.base.BaseViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class AccountDetailViewModel(
    private val getAccountByIdUseCase: GetAccountByIdUseCase
) : BaseViewModel() {

    private val _state = MutableStateFlow(AccountDetailState())
    val state: StateFlow<AccountDetailState> = _state

    fun loadAccount(accountId: String) {
        launchCoroutine {
            _state.value = _state.value.copy(isLoading = true)
            try {
                val accountFlow = getAccountByIdUseCase(accountId)
                accountFlow.collect { account ->
                    _state.value = _state.value.copy(
                        account = account,
                        isLoading = false,
                        error = null
                    )
                }
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to load account details"
                )
            }
        }
    }

    fun clearError() {
        _state.value = _state.value.copy(error = null)
    }
}

data class AccountDetailState(
    val account: Account? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

sealed class AccountDetailEvent {
    data class LoadAccount(val accountId: String) : AccountDetailEvent()
}
