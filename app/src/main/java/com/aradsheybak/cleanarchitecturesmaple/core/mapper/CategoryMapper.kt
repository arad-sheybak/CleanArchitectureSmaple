package com.aradsheybak.cleanarchitecturesmaple.core.mapper

import com.aradsheybak.cleanarchitecturesmaple.core.domain.entity.Category
import com.aradsheybak.cleanarchitecturesmaple.data.remote.dto.CategoryResponse

fun CategoryResponse.toDomain() = Category(id, name, products.map { it.toDomain() })
