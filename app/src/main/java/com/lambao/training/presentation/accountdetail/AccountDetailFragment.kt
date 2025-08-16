package com.lambao.training.presentation.accountdetail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.lambao.training.R
import com.lambao.training.databinding.FragmentAccountDetailBinding
import com.lambao.training.presentation.base.BaseFragment
import kotlinx.coroutines.launch

class AccountDetailFragment : BaseFragment<FragmentAccountDetailBinding>() {
    
    private val viewModel: AccountDetailViewModel by viewModels()
    private val args: AccountDetailFragmentArgs by navArgs()
    
    override fun getLayoutId(): Int = R.layout.fragment_account_detail
    
    override fun initViews() {
        setupToolbar()
        loadAccount()
    }
    
    override fun observeData() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.state.collect { state ->
                updateUI(state)
            }
        }
    }
    
    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            findNavController().navigateUp()
        }
    }
    
    private fun loadAccount() {
        viewModel.onEvent(AccountDetailEvent.LoadAccount(args.accountId))
    }
    
    private fun updateUI(state: AccountDetailState) {
        // Update loading state
        binding.progressBar.visibility = if (state.isLoading) View.VISIBLE else View.GONE
        
        // Update account details
        state.account?.let { account ->
            binding.accountDetail = account
            binding.executePendingBindings()
            
            // Update toolbar title
            binding.toolbar.title = account.accountHolderName
        }
        
        // Handle error state
        state.error?.let { error ->
            // Show error message (you can implement a snackbar or toast here)
        }
    }
}
