package com.example.accounting.feature.transactions

import androidx.lifecycle.viewModelScope
import com.example.accounting.core.base.BaseViewModel
import com.example.accounting.domain.model.Transaction
import com.example.accounting.domain.usecase.transaction.GetTransactionsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class TransactionViewModel @Inject constructor(
    private val getTransactionsUseCase: GetTransactionsUseCase
) : BaseViewModel() {

    private val _transactions = MutableStateFlow<List<Transaction>>(emptyList())
    val transactions: StateFlow<List<Transaction>> = _transactions

    init {
        loadTransactions()
    }

    private fun loadTransactions() {
        getTransactionsUseCase()
            .onEach { _transactions.value = it }
            .launchIn(viewModelScope)
    }
}
