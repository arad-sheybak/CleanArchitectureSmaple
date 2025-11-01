package com.aradsheybak.cleanarchitecturesmaple.core.domain.entity

data class CartItem(
    val product: Product,
    val quantity: Int
) {
    fun calculateItemTotal(): Double = product.getFinalPrice() * quantity

}
