package com.aradsheybak.cleanarchitecturesmaple.core.domain.repository

import com.aradsheybak.cleanarchitecturesmaple.core.domain.entity.Category
import com.aradsheybak.cleanarchitecturesmaple.core.domain.entity.Product

interface ProductRepository {
    suspend fun getCategories(): List<Category>
    suspend fun getProductsByCategory(categoryId: String): List<Product>
}