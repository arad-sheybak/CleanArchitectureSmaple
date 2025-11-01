package com.aradsheybak.cleanarchitecturesmaple.data.remote.dto

data class CategoryResponse(val id: String, val name: String, val products: List<ProductResponse>)
