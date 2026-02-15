package com.example.accounting.data.repository

import com.example.accounting.data.local.dao.ContactDao
import com.example.accounting.data.mapper.toDomain
import com.example.accounting.data.mapper.toEntity
import com.example.accounting.domain.model.Contact
import com.example.accounting.domain.repository.ContactRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ContactRepositoryImpl @Inject constructor(private val dao: ContactDao) : ContactRepository {
    override fun getAllContacts(): Flow<List<Contact>> =
        dao.getAllContacts().map { entities -> entities.map { it.toDomain() } }

    override fun getContactById(id: Long): Flow<Contact?> =
        dao.getContactById(id).map { it?.toDomain() }

    override suspend fun insertContact(contact: Contact) =
        dao.insertContact(contact.toEntity())

    override suspend fun updateContact(contact: Contact) =
        dao.updateContact(contact.toEntity())

    override suspend fun deleteContact(contact: Contact) =
        dao.deleteContact(contact.toEntity())
}
