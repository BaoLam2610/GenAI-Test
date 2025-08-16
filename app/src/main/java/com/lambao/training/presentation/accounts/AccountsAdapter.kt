package com.lambao.training.presentation.accounts

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lambao.training.databinding.ItemAccountBinding
import com.lambao.training.domain.model.Account

class AccountsAdapter(
    private val onAccountClick: (Account) -> Unit
) : ListAdapter<Account, AccountsAdapter.AccountViewHolder>(AccountDiffCallback()) {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AccountViewHolder {
        val binding = ItemAccountBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return AccountViewHolder(binding, onAccountClick)
    }
    
    override fun onBindViewHolder(holder: AccountViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
    
    class AccountViewHolder(
        private val binding: ItemAccountBinding,
        private val onAccountClick: (Account) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(account: Account) {
            binding.account = account
            binding.root.setOnClickListener { onAccountClick(account) }
            binding.executePendingBindings()
        }
    }
    
    private class AccountDiffCallback : DiffUtil.ItemCallback<Account>() {
        override fun areItemsTheSame(oldItem: Account, newItem: Account): Boolean {
            return oldItem.id == newItem.id
        }
        
        override fun areContentsTheSame(oldItem: Account, newItem: Account): Boolean {
            return oldItem == newItem
        }
    }
}
