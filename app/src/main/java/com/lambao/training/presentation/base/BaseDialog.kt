package com.lambao.training.presentation.base

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.databinding.DataBindingUtil
import androidx.databinding.ViewDataBinding
import androidx.fragment.app.DialogFragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import kotlinx.coroutines.launch

/**
 * Base Dialog class that provides common functionality for all DialogFragments
 * Following Clean Architecture and MVVM pattern with DataBinding
 */
abstract class BaseDialog<DB : ViewDataBinding, VM : BaseViewModel> : DialogFragment() {

    protected var _binding: DB? = null
    protected val binding get() = _binding!!
    
    protected abstract val viewModel: VM
    protected abstract val layoutId: Int

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = DataBindingUtil.inflate(inflater, layoutId, container, false)
        binding.lifecycleOwner = viewLifecycleOwner
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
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
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.error.collect { errorMessage ->
                showError(errorMessage)
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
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
            is BaseEvent.NavigateBack -> {
                dismiss()
                findNavController().navigateUp()
            }
            is BaseEvent.Navigate -> {
                dismiss()
                findNavController().navigate(event.destination)
            }
        }
    }

    /**
     * Show error message
     */
    protected open fun showError(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_LONG).show()
    }

    /**
     * Show toast message
     */
    protected fun showToast(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
