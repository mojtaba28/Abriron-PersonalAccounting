package com.example.accounting.domain.model

import java.util.Date

data class Budget(
    val id: Long = 0,
    val categoryId: Long,
    val amount: Double,
    val startDate: Date,
    val endDate: Date
)
