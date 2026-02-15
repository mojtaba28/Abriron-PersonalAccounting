package com.example.accounting.feature.accounts

import androidx.lifecycle.viewModelScope
import com.example.accounting.core.base.BaseViewModel
import com.example.accounting.domain.model.Account
import com.example.accounting.domain.usecase.account.GetAccountsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class AccountViewModel @Inject constructor(
    private val getAccountsUseCase: GetAccountsUseCase
) : BaseViewModel() {

    private val _accounts = MutableStateFlow<List<Account>>(emptyList())
    val accounts: StateFlow<List<Account>> = _accounts

    init {
        getAccountsUseCase()
            .onEach { _accounts.value = it }
            .launchIn(viewModelScope)
    }
}
