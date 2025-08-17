package com.lambao.training.presentation.detail

import androidx.lifecycle.SavedStateHandle
import com.lambao.training.domain.model.Account
import com.lambao.training.domain.usecase.GetAccountDetailUseCase
import com.lambao.training.presentation.base.BaseViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * ViewModel for Account Detail Screen
 * Following MVVM pattern with Clean Architecture
 */
class AccountDetailViewModel(
    private val getAccountDetailUseCase: GetAccountDetailUseCase,
    private val savedStateHandle: SavedStateHandle
) : BaseViewModel() {

    private val _account = MutableStateFlow<Account?>(null)
    val account: StateFlow<Account?> = _account.asStateFlow()

    private val accountId: String = savedStateHandle.get<String>("accountId") ?: ""

    init {
        if (accountId.isNotEmpty()) {
            loadAccountDetail()
        }
    }

    /**
     * Load account details by ID
     */
    private fun loadAccountDetail() {
        launchWithErrorHandling {
            setLoading(true)
            try {
                val accountDetail = getAccountDetailUseCase(accountId)
                _account.value = accountDetail
            } catch (exception: Exception) {
                handleError(exception)
            } finally {
                setLoading(false)
            }
        }
    }

    /**
     * Refresh account details
     */
    fun refreshAccountDetail() {
        loadAccountDetail()
    }
}
