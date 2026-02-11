package com.soumith.reminder.domain.repository

import com.soumith.reminder.data.local.dao.CategoryDao
import com.soumith.reminder.data.local.entity.CategoryEntity
import com.soumith.reminder.domain.model.Category
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CategoryRepository(
    private val categoryDao: CategoryDao
) {
    fun getAllCategories(): Flow<List<Category>> {
        return categoryDao.getAllCategories().map { categories ->
            categories.map { it.toDomainModel() }
        }
    }
    
    fun getCategoryById(categoryId: Long): Flow<Category?> {
        return categoryDao.getCategoryById(categoryId).map { it?.toDomainModel() }
    }
    
    suspend fun insertCategory(category: Category): Long {
        return categoryDao.insertCategory(category.toEntity())
    }
    
    suspend fun updateCategory(category: Category) {
        categoryDao.updateCategory(category.toEntity())
    }
    
    suspend fun deleteCategory(category: Category) {
        categoryDao.deleteCategory(category.toEntity())
    }
    
    suspend fun deleteCategoryById(categoryId: Long) {
        categoryDao.deleteCategoryById(categoryId)
    }
    
    private fun CategoryEntity.toDomainModel(): Category {
        return Category(
            id = id,
            name = name,
            color = color,
            icon = icon,
            createdAt = createdAt,
            sortOrder = sortOrder
        )
    }
    
    private fun Category.toEntity(): CategoryEntity {
        return CategoryEntity(
            id = id,
            name = name,
            color = color,
            icon = icon,
            createdAt = createdAt,
            sortOrder = sortOrder
        )
    }
}
