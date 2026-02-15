package com.example.accounting.data.repository

import com.example.accounting.data.local.dao.AccountDao
import com.example.accounting.data.mapper.toDomain
import com.example.accounting.data.mapper.toEntity
import com.example.accounting.domain.model.Account
import com.example.accounting.domain.repository.AccountRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class AccountRepositoryImpl @Inject constructor(private val dao: AccountDao) : AccountRepository {
    override fun getAllAccounts(): Flow<List<Account>> =
        dao.getAllAccounts().map { entities -> entities.map { it.toDomain() } }

    override fun getAccountById(id: Long): Flow<Account?> =
        dao.getAccountById(id).map { it?.toDomain() }

    override suspend fun insertAccount(account: Account) =
        dao.insertAccount(account.toEntity())

    override suspend fun updateAccount(account: Account) =
        dao.updateAccount(account.toEntity())

    override suspend fun deleteAccount(account: Account) =
        dao.deleteAccount(account.toEntity())
}
