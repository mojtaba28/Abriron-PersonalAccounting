package com.example.accounting.domain.usecase.category

import com.example.accounting.domain.model.Category
import com.example.accounting.domain.model.TransactionType
import com.example.accounting.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCategoriesUseCase @Inject constructor(private val repository: CategoryRepository) {
    operator fun invoke(type: TransactionType): Flow<List<Category>> = repository.getCategoriesByType(type)
}
