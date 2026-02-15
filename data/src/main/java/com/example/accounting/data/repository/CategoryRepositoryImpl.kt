package com.example.accounting.data.repository

import com.example.accounting.data.local.dao.CategoryDao
import com.example.accounting.data.mapper.toDomain
import com.example.accounting.data.mapper.toEntity
import com.example.accounting.domain.model.Category
import com.example.accounting.domain.model.TransactionType
import com.example.accounting.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor(private val dao: CategoryDao) : CategoryRepository {
    override fun getAllCategories(): Flow<List<Category>> =
        dao.getAllCategories().map { entities -> entities.map { it.toDomain() } }

    override fun getCategoriesByType(type: TransactionType): Flow<List<Category>> =
        dao.getCategoriesByType(type).map { entities -> entities.map { it.toDomain() } }

    override suspend fun insertCategory(category: Category) =
        dao.insertCategory(category.toEntity())

    override suspend fun updateCategory(category: Category) =
        dao.updateCategory(category.toEntity())

    override suspend fun deleteCategory(category: Category) =
        dao.deleteCategory(category.toEntity())
}
