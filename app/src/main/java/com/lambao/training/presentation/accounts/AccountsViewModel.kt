package com.lambao.training.presentation.accounts

import androidx.lifecycle.viewModelScope
import com.lambao.training.domain.model.Account
import com.lambao.training.domain.usecase.GetAccountsUseCase
import com.lambao.training.presentation.base.BaseViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

/**
 * ViewModel for Accounts List Screen
 * Following MVVM pattern with Clean Architecture
 */
class AccountsViewModel(
    private val getAccountsUseCase: GetAccountsUseCase
) : BaseViewModel() {

    private val _accounts = MutableStateFlow<List<Account>>(emptyList())
    val accounts: StateFlow<List<Account>> = _accounts.asStateFlow()

    init {
        loadAccounts()
    }

    /**
     * Load accounts from the repository
     */
    fun loadAccounts() {
        launchWithErrorHandling {
            setLoading(true)
            getAccountsUseCase()
                .catch { exception ->
                    handleError(exception)
                }
                .collect { accountsList ->
                    _accounts.value = accountsList
                    setLoading(false)
                }
        }
    }

    /**
     * Refresh accounts data
     */
    fun refreshAccounts() {
        loadAccounts()
    }

    /**
     * Handle account item click
     */
    fun onAccountClick(account: Account) {
        // Navigate to detail screen - will be implemented with navigation
        // emitEvent(BaseEvent.Navigate(R.id.action_accounts_to_detail))
    }
}
