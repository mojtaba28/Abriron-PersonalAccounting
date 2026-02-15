package com.example.accounting.domain.usecase.account

import com.example.accounting.domain.model.Account
import com.example.accounting.domain.repository.AccountRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAccountsUseCase @Inject constructor(private val repository: AccountRepository) {
    operator fun invoke(): Flow<List<Account>> = repository.getAllAccounts()
}

class AddAccountUseCase @Inject constructor(private val repository: AccountRepository) {
    suspend operator fun invoke(account: Account) = repository.insertAccount(account)
}
