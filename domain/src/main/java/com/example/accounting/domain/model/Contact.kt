package com.example.accounting.domain.model

data class Contact(
    val id: Long = 0,
    val name: String,
    val phoneNumber: String = "",
    val balance: Double = 0.0 // positive means they owe us, negative means we owe them
)
