package com.lambao.training.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.lambao.training.domain.model.Account
import com.lambao.training.domain.usecase.GetAccountsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AccountListViewModel(
    private val getAccountsUseCase: GetAccountsUseCase
) : ViewModel() {
    
    private val _accounts = MutableStateFlow<List<Account>>(emptyList())
    val accounts: StateFlow<List<Account>> = _accounts.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()
    
    // LiveData for DataBinding compatibility
    val isLoadingLiveData = _isLoading.asLiveData()
    
    init {
        loadAccounts()
    }
    
    fun loadAccounts() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            
            getAccountsUseCase()
                .onSuccess { accountList ->
                    _accounts.value = accountList
                }
                .onFailure { exception ->
                    _error.value = exception.message ?: "Unknown error occurred"
                }
            
            _isLoading.value = false
        }
    }
    
    fun clearError() {
        _error.value = null
    }
}