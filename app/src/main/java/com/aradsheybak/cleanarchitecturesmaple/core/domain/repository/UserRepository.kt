package com.aradsheybak.cleanarchitecturesmaple.core.domain.repository

import com.aradsheybak.cleanarchitecturesmaple.core.domain.entity.User

interface UserRepository {
    suspend fun login(email: String, password: String): User
    suspend fun register(user: User, password: String): User
}