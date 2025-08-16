package com.lambao.training.presentation.accounts

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.lambao.training.R
import com.lambao.training.databinding.FragmentAccountsBinding
import com.lambao.training.presentation.base.BaseFragment
import kotlinx.coroutines.launch

class AccountsFragment : BaseFragment<FragmentAccountsBinding>() {
    
    private val viewModel: AccountsViewModel by viewModels()
    private lateinit var adapter: AccountsAdapter
    
    override fun getLayoutId(): Int = R.layout.fragment_accounts
    
    override fun initViews() {
        setupRecyclerView()
        setupSwipeRefresh()
        setupObservers()
    }
    
    override fun observeData() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.state.collect { state ->
                updateUI(state)
            }
        }
    }
    
    private fun setupRecyclerView() {
        adapter = AccountsAdapter { account ->
            viewModel.onEvent(AccountsEvent.AccountClicked(account))
            navigateToDetail(account.id)
        }
        
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = this@AccountsFragment.adapter
        }
    }
    
    private fun setupSwipeRefresh() {
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.onEvent(AccountsEvent.Refresh)
        }
    }
    
    private fun setupObservers() {
        // Additional observers can be added here if needed
    }
    
    private fun updateUI(state: AccountsState) {
        // Update loading state
        binding.progressBar.visibility = if (state.isLoading) View.VISIBLE else View.GONE
        
        // Update swipe refresh state
        binding.swipeRefresh.isRefreshing = state.isRefreshing
        
        // Update accounts list
        adapter.submitList(state.accounts)
        
        // Handle error state
        state.error?.let { error ->
            // Show error message (you can implement a snackbar or toast here)
        }
    }
    
    private fun navigateToDetail(accountId: String) {
        val action = AccountsFragmentDirections.actionAccountsFragmentToAccountDetailFragment(accountId)
        findNavController().navigate(action)
    }
}
