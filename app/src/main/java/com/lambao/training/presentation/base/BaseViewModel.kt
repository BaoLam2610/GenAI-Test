package com.lambao.training.presentation.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Base ViewModel class that provides common functionality for all ViewModels
 * Following Clean Architecture and MVVM pattern
 */
abstract class BaseViewModel : ViewModel() {

    // Loading state
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    // Error handling
    private val _error = MutableSharedFlow<String>()
    val error: SharedFlow<String> = _error.asSharedFlow()

    // One-time events
    private val _events = MutableSharedFlow<BaseEvent>()
    val events: SharedFlow<BaseEvent> = _events.asSharedFlow()

    // Exception handler for coroutines
    protected val exceptionHandler = CoroutineExceptionHandler { _, exception ->
        handleError(exception)
    }

    /**
     * Launch a coroutine with error handling
     */
    protected fun launchWithErrorHandling(
        block: suspend CoroutineScope.() -> Unit
    ) {
        viewModelScope.launch(exceptionHandler) {
            block()
        }
    }

    /**
     * Set loading state
     */
    protected fun setLoading(isLoading: Boolean) {
        _isLoading.value = isLoading
    }

    /**
     * Handle errors
     */
    protected open fun handleError(throwable: Throwable) {
        setLoading(false)
        val errorMessage = throwable.message ?: "An unknown error occurred"
        viewModelScope.launch {
            _error.emit(errorMessage)
        }
    }

    /**
     * Emit one-time events
     */
    protected fun emitEvent(event: BaseEvent) {
        viewModelScope.launch {
            _events.emit(event)
        }
    }
}

/**
 * Base class for one-time events
 */
sealed class BaseEvent {
    data class ShowToast(val message: String) : BaseEvent()
    data class Navigate(val destination: Int) : BaseEvent()
    object NavigateBack : BaseEvent()
}
