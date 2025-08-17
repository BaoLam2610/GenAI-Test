package com.lambao.training.presentation.accounts

import androidx.core.view.isVisible
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.lambao.training.R
import com.lambao.training.databinding.FragmentAccountsBinding
import com.lambao.training.presentation.accounts.adapter.AccountsAdapter
import com.lambao.training.presentation.base.BaseFragment
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

/**
 * Fragment for displaying list of accounts
 * Following MVVM pattern with Clean Architecture
 */
class AccountsFragment : BaseFragment<FragmentAccountsBinding, AccountsViewModel>() {

    override val viewModel: AccountsViewModel by viewModel()
    override val layoutId: Int = R.layout.fragment_accounts

    private lateinit var accountsAdapter: AccountsAdapter

    override fun setupViewModel() {
        binding.viewModel = viewModel
    }

    override fun setupUI() {
        setupRecyclerView()
        setupSwipeRefresh()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        accountsAdapter = AccountsAdapter { account ->
            // Navigate to detail screen
            val action = AccountsFragmentDirections.actionAccountsToDetail(account.id)
            findNavController().navigate(action)
        }

        binding.rvAccounts.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = accountsAdapter
            setHasFixedSize(true)
        }
    }

    private fun setupSwipeRefresh() {
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.refreshAccounts()
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.accounts.collect { accounts ->
                accountsAdapter.submitList(accounts)
                updateEmptyState(accounts.isEmpty())
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.isLoading.collect { isLoading ->
                binding.progressBar.isVisible = isLoading && accountsAdapter.itemCount == 0
                binding.swipeRefresh.isRefreshing = isLoading && accountsAdapter.itemCount > 0
            }
        }
    }

    private fun updateEmptyState(isEmpty: Boolean) {
        binding.emptyState.isVisible = isEmpty && !viewModel.isLoading.value
        binding.rvAccounts.isVisible = !isEmpty
    }
}
