package com.aradsheybak.cleanarchitecturesmaple.core.domain.usecase

import com.aradsheybak.cleanarchitecturesmaple.core.domain.repository.ProductRepository

class GetCategoriesUseCase(private val productRepository: ProductRepository) {
    suspend fun execute() = productRepository.getCategories()
}