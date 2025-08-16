package com.lambao.training.presentation.accounts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lambao.training.domain.model.Account
import com.lambao.training.domain.usecase.GetAccountsUseCase
import com.lambao.training.domain.usecase.RefreshAccountsUseCase
import com.lambao.training.presentation.base.BaseViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AccountsViewModel(
    private val getAccountsUseCase: GetAccountsUseCase,
    private val refreshAccountsUseCase: RefreshAccountsUseCase
) : BaseViewModel() {

    private val _state = MutableStateFlow(AccountsState())
    val state: StateFlow<AccountsState> = _state

    init {
        loadAccounts()
    }

    fun loadAccounts() {
        launchCoroutine {
            _state.value = _state.value.copy(isLoading = true)
            try {
                val accounts = getAccountsUseCase()
                accounts.collect { accountList ->
                    _state.value = _state.value.copy(
                        accounts = accountList,
                        isLoading = false,
                        error = null
                    )
                }
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = e.message ?: "An unknown error occurred"
                )
            }
        }
    }

    fun refreshAccounts() {
        launchCoroutine {
            _state.value = _state.value.copy(isRefreshing = true)
            try {
                refreshAccountsUseCase()
                loadAccounts() // Reload accounts after refresh
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isRefreshing = false,
                    error = e.message ?: "Failed to refresh accounts"
                )
            }
        }
    }

    fun onAccountClick(account: Account) {
        _state.value = _state.value.copy(selectedAccount = account)
    }

    fun clearError() {
        _state.value = _state.value.copy(error = null)
    }

    fun clearSelectedAccount() {
        _state.value = _state.value.copy(selectedAccount = null)
    }
}

data class AccountsState(
    val accounts: List<Account> = emptyList(),
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val error: String? = null,
    val selectedAccount: Account? = null
)

sealed class AccountsEvent {
    object Refresh : AccountsEvent()
    data class AccountClicked(val account: Account) : AccountsEvent()
}
