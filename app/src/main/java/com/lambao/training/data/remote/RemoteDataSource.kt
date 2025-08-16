package com.lambao.training.data.remote

import com.lambao.training.data.dto.AccountDto
import retrofit2.HttpException
import java.io.IOException

class RemoteDataSource(
    private val apiService: AccountApiService
) {
    suspend fun getAccounts(): List<AccountDto> {
        return try {
            apiService.getAccounts()
        } catch (e: HttpException) {
            throw IOException("HTTP error: ${e.code()}")
        } catch (e: IOException) {
            throw IOException("Network error: ${e.message}")
        } catch (e: Exception) {
            throw IOException("Unknown error: ${e.message}")
        }
    }

    suspend fun getAccountById(id: String): AccountDto {
        return try {
            apiService.getAccountById(id)
        } catch (e: HttpException) {
            throw IOException("HTTP error: ${e.code()}")
        } catch (e: IOException) {
            throw IOException("Network error: ${e.message}")
        } catch (e: Exception) {
            throw IOException("Unknown error: ${e.message}")
        }
    }
}
