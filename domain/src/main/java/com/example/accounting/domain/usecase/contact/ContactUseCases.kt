package com.example.accounting.domain.usecase.contact

import com.example.accounting.domain.model.Contact
import com.example.accounting.domain.repository.ContactRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetContactsUseCase @Inject constructor(private val repository: ContactRepository) {
    operator fun invoke(): Flow<List<Contact>> = repository.getAllContacts()
}

class AddContactUseCase @Inject constructor(private val repository: ContactRepository) {
    suspend operator fun invoke(contact: Contact) = repository.insertContact(contact)
}
