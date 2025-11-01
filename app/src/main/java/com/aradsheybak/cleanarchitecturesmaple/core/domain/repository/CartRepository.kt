package com.aradsheybak.cleanarchitecturesmaple.core.domain.repository

import com.aradsheybak.cleanarchitecturesmaple.core.domain.entity.CartItem
import com.aradsheybak.cleanarchitecturesmaple.core.domain.entity.Product

interface CartRepository {
    fun addToCart(product: Product, quantity: Int)
    fun getCartItems(): List<CartItem>
}
