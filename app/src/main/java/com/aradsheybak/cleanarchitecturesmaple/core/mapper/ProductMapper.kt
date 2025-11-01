package com.aradsheybak.cleanarchitecturesmaple.core.mapper

import com.aradsheybak.cleanarchitecturesmaple.core.domain.entity.Product
import com.aradsheybak.cleanarchitecturesmaple.data.remote.dto.ProductResponse

fun ProductResponse.toDomain() = Product(id, name, price, discount, size, imageUrl)
