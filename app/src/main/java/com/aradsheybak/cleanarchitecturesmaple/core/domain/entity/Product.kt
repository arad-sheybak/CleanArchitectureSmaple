package com.aradsheybak.cleanarchitecturesmaple.core.domain.entity

data class Product(val id: String,
                   val name: String,
                   val price: Double,
                   val discount: Double,
                   val size: String,
                   val imageUrl: String){
    fun getFinalPrice(): Double = price - (price * discount / 100)

}
