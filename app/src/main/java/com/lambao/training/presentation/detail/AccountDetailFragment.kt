package com.lambao.training.presentation.detail

import androidx.core.view.isVisible
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.lambao.training.R
import com.lambao.training.databinding.FragmentAccountDetailBinding
import com.lambao.training.presentation.base.BaseFragment
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Fragment for displaying account details
 * Following MVVM pattern with Clean Architecture
 */
class AccountDetailFragment : BaseFragment<FragmentAccountDetailBinding, AccountDetailViewModel>() {

    override val viewModel: AccountDetailViewModel by viewModel()
    override val layoutId: Int = R.layout.fragment_account_detail

    override fun setupViewModel() {
        binding.viewModel = viewModel
    }

    override fun setupUI() {
        setupToolbar()
        observeViewModel()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            findNavController().navigateUp()
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.isLoading.collect { isLoading ->
                binding.progressBar.isVisible = isLoading
            }
        }
    }
}