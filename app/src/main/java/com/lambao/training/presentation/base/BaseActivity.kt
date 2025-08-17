package com.lambao.training.presentation.base

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.databinding.ViewDataBinding
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

/**
 * Base Activity class that provides common functionality for all Activities
 * Following Clean Architecture and MVVM pattern with DataBinding
 */
abstract class BaseActivity<DB : ViewDataBinding, VM : BaseViewModel> : AppCompatActivity() {

    protected lateinit var binding: DB
    protected abstract val viewModel: VM
    protected abstract val layoutId: Int

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Initialize DataBinding
        binding = DataBindingUtil.setContentView(this, layoutId)
        binding.lifecycleOwner = this
        
        // Setup ViewModel
        setupViewModel()
        
        // Setup UI
        setupUI()
        
        // Observe common states
        observeCommonStates()
    }

    /**
     * Setup ViewModel binding
     */
    protected abstract fun setupViewModel()

    /**
     * Setup UI components
     */
    protected open fun setupUI() {
        // Override in child classes if needed
    }

    /**
     * Observe common states from BaseViewModel
     */
    private fun observeCommonStates() {
        lifecycleScope.launch {
            viewModel.error.collect { errorMessage ->
                showError(errorMessage)
            }
        }

        lifecycleScope.launch {
            viewModel.events.collect { event ->
                handleEvent(event)
            }
        }
    }

    /**
     * Handle one-time events
     */
    protected open fun handleEvent(event: BaseEvent) {
        when (event) {
            is BaseEvent.ShowToast -> showToast(event.message)
            is BaseEvent.NavigateBack -> onBackPressed()
            is BaseEvent.Navigate -> {
                // Handle navigation - override in child classes
            }
        }
    }

    /**
     * Show error message
     */
    protected open fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }

    /**
     * Show toast message
     */
    protected fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroy() {
        super.onDestroy()
        if (::binding.isInitialized) {
            binding.unbind()
        }
    }
}