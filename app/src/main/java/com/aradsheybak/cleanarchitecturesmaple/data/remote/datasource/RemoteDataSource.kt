package com.aradsheybak.cleanarchitecturesmaple.data.remote.datasource

import com.aradsheybak.cleanarchitecturesmaple.core.domain.entity.User
import com.aradsheybak.cleanarchitecturesmaple.core.mapper.toDomain
import com.aradsheybak.cleanarchitecturesmaple.data.remote.api.ApiService
import com.aradsheybak.cleanarchitecturesmaple.data.remote.dto.UserRequest

class RemoteDataSource(private val apiService: ApiService) {

    suspend fun login(email: String, password: String) =
        apiService.login(UserRequest.fromUser(User("", "", email), password)).toDomain()

    suspend fun register(user: User, password: String) =
        apiService.register(UserRequest.fromUser(user, password)).toDomain()

    suspend fun getCategories() = apiService.getCategories().map { it.toDomain() }

    suspend fun getProductsByCategory(categoryId: String) =
        apiService.getProductsByCategory(categoryId).map { it.toDomain() }
}