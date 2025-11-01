package com.aradsheybak.cleanarchitecturesmaple.data.repository

import com.aradsheybak.cleanarchitecturesmaple.core.domain.entity.CartItem
import com.aradsheybak.cleanarchitecturesmaple.core.domain.entity.Product
import com.aradsheybak.cleanarchitecturesmaple.core.domain.repository.CartRepository


class CartRepositoryImpl : CartRepository {
    private val cartItems = mutableListOf<CartItem>()
    override fun addToCart(product: Product, quantity: Int) { cartItems.add(CartItem(product, quantity)) }
    override fun getCartItems() = cartItems
}