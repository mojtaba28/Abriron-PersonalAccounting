package com.example.accounting.feature.contacts

import androidx.lifecycle.viewModelScope
import com.example.accounting.core.base.BaseViewModel
import com.example.accounting.domain.model.Contact
import com.example.accounting.domain.usecase.contact.GetContactsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class ContactViewModel @Inject constructor(
    private val getContactsUseCase: GetContactsUseCase
) : BaseViewModel() {

    private val _contacts = MutableStateFlow<List<Contact>>(emptyList())
    val contacts: StateFlow<List<Contact>> = _contacts

    init {
        getContactsUseCase()
            .onEach { _contacts.value = it }
            .launchIn(viewModelScope)
    }
}
