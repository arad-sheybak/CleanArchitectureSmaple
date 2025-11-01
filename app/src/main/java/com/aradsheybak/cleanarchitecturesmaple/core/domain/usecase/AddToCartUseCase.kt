package com.aradsheybak.cleanarchitecturesmaple.core.domain.usecase

import com.aradsheybak.cleanarchitecturesmaple.core.domain.entity.Product
import com.aradsheybak.cleanarchitecturesmaple.core.domain.repository.CartRepository

class AddToCartUseCase(private val cartRepository: CartRepository) {
    fun execute(product: Product, quantity: Int) = cartRepository.addToCart(product, quantity)
}