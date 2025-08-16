package com.lambao.training.data.dto

import com.google.gson.annotations.SerializedName

data class AccountDto(
    @SerializedName("id")
    val id: String,
    
    @SerializedName("accountHolderName")
    val accountHolderName: String,
    
    @SerializedName("accountNumber")
    val accountNumber: String,
    
    @SerializedName("balance")
    val balance: String,
    
    @SerializedName("currency")
    val currency: String,
    
    @SerializedName("createdAt")
    val createdAt: String
)
