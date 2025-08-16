package com.lambao.training.domain.model

data class Account(
    val id: String,
    val accountHolderName: String,
    val accountNumber: String,
    val balance: Double,
    val currency: String,
    val createdAt: String
) {
    val formattedBalance: String
        get() = "$currency $balance"
    
    val accountType: String
        get() = when {
            accountHolderName.contains("Loan", ignoreCase = true) -> "Loan"
            accountHolderName.contains("Credit", ignoreCase = true) -> "Credit"
            accountHolderName.contains("Savings", ignoreCase = true) -> "Savings"
            accountHolderName.contains("Checking", ignoreCase = true) -> "Checking"
            accountHolderName.contains("Money Market", ignoreCase = true) -> "Money Market"
            else -> "Other"
        }
    
    val accountIcon: Int
        get() = when (accountType) {
            "Loan" -> android.R.drawable.ic_menu_edit
            "Credit" -> android.R.drawable.ic_menu_credit_card
            "Savings" -> android.R.drawable.ic_menu_save
            "Checking" -> android.R.drawable.ic_menu_view
            "Money Market" -> android.R.drawable.ic_menu_agenda
            else -> android.R.drawable.ic_menu_info_details
        }
}
