package com.aradsheybak.cleanarchitecturesmaple.core.domain.usecase

import com.aradsheybak.cleanarchitecturesmaple.core.domain.repository.CartRepository

class GetCartItemsUseCase(private val cartRepository: CartRepository) {
    fun execute() = cartRepository.getCartItems()
}