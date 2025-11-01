package com.aradsheybak.cleanarchitecturesmaple.core.domain.usecase

import com.aradsheybak.cleanarchitecturesmaple.core.domain.repository.ProductRepository

class GetProductsByCategoryUseCase(private val productRepository: ProductRepository) {
    suspend fun execute(categoryId: String) = productRepository.getProductsByCategory(categoryId)
}