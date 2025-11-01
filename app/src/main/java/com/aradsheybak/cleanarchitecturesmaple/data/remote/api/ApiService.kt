package com.aradsheybak.cleanarchitecturesmaple.data.remote.api

import com.aradsheybak.cleanarchitecturesmaple.data.remote.dto.CategoryResponse
import com.aradsheybak.cleanarchitecturesmaple.data.remote.dto.ProductResponse
import com.aradsheybak.cleanarchitecturesmaple.data.remote.dto.UserRequest
import com.aradsheybak.cleanarchitecturesmaple.data.remote.dto.UserResponse

interface ApiService {
    @POST("login")
    suspend fun login(@Body request: UserRequest): UserResponse

    @POST("register")
    suspend fun register(@Body request: UserRequest): UserResponse

    @GET("categories")
    suspend fun getCategories(): List<CategoryResponse>

    @GET("categories/{id}/products")
    suspend fun getProductsByCategory(@Path("id") categoryId: String): List<ProductResponse>
}