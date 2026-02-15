package com.example.accounting.data.mapper

import com.example.accounting.data.local.entity.*
import com.example.accounting.domain.model.*
import java.util.Date

fun TransactionEntity.toDomain() = Transaction(
    id = id,
    amount = amount,
    date = Date(date),
    type = type,
    categoryId = categoryId,
    fromAccountId = fromAccountId,
    toAccountId = toAccountId,
    contactId = contactId,
    note = note
)

fun Transaction.toEntity() = TransactionEntity(
    id = id,
    amount = amount,
    date = date.time,
    type = type,
    categoryId = categoryId,
    fromAccountId = fromAccountId,
    toAccountId = toAccountId,
    contactId = contactId,
    note = note
)

fun CategoryEntity.toDomain() = Category(id, name, type)
fun Category.toEntity() = CategoryEntity(id, name, type)

fun AccountEntity.toDomain() = Account(id, name, type, balance)
fun Account.toEntity() = AccountEntity(id, name, type, balance)

fun ContactEntity.toDomain() = Contact(id, name, phoneNumber, balance)
fun Contact.toEntity() = ContactEntity(id, name, phoneNumber, balance)

fun BudgetEntity.toDomain() = Budget(id, categoryId, amount, Date(startDate), Date(endDate))
fun Budget.toEntity() = BudgetEntity(id, categoryId, amount, startDate.time, endDate.time)
