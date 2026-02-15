package com.example.accounting.data.repository

import com.example.accounting.data.local.dao.TransactionDao
import com.example.accounting.data.mapper.toDomain
import com.example.accounting.data.mapper.toEntity
import com.example.accounting.domain.model.Transaction
import com.example.accounting.domain.model.TransactionType
import com.example.accounting.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TransactionRepositoryImpl(private val dao: TransactionDao) : TransactionRepository {
    override fun getAllTransactions(): Flow<List<Transaction>> =
        dao.getAllTransactions().map { entities -> entities.map { it.toDomain() } }

    override fun getTransactionById(id: Long): Flow<Transaction?> =
        dao.getTransactionById(id).map { it?.toDomain() }

    override fun getTransactionsByType(type: TransactionType): Flow<List<Transaction>> =
        dao.getTransactionsByType(type).map { entities -> entities.map { it.toDomain() } }

    override suspend fun insertTransaction(transaction: Transaction) =
        dao.insertTransaction(transaction.toEntity())

    override suspend fun updateTransaction(transaction: Transaction) =
        dao.updateTransaction(transaction.toEntity())

    override suspend fun deleteTransaction(transaction: Transaction) =
        dao.deleteTransaction(transaction.toEntity())
}
