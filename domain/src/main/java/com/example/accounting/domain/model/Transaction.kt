package com.example.accounting.domain.model

import java.util.Date

data class Transaction(
    val id: Long = 0,
    val amount: Double,
    val date: Date,
    val type: TransactionType,
    val categoryId: Long? = null,
    val fromAccountId: Long? = null,
    val toAccountId: Long? = null,
    val contactId: Long? = null,
    val note: String = ""
)
