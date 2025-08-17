package com.lambao.training.data.dto

import com.google.gson.annotations.SerializedName

/**
 * Data Transfer Object for Account API response
 * Represents financial account information
 */
data class AccountDto(
    @SerializedName("id")
    val id: String,
    
    @SerializedName("createdAt")
    val createdAt: String,
    
    @SerializedName("accountHolderName")
    val accountHolderName: String,
    
    @SerializedName("balance")
    val balance: String,
    
    @SerializedName("accountNumber")
    val accountNumber: String,
    
    @SerializedName("currency")
    val currency: String
)