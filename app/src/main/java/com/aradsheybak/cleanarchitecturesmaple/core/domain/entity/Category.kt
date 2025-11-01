package com.aradsheybak.cleanarchitecturesmaple.core.domain.entity

data class Category(
    val id: String,
    val name: String,
    val products: List<Product>
)
