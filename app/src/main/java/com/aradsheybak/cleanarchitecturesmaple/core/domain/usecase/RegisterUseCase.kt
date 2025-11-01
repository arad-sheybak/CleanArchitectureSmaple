package com.aradsheybak.cleanarchitecturesmaple.core.domain.usecase

import com.aradsheybak.cleanarchitecturesmaple.core.domain.entity.User
import com.aradsheybak.cleanarchitecturesmaple.core.domain.repository.UserRepository

class RegisterUseCase(private val userRepository: UserRepository) {
    suspend fun execute(user: User, password: String) = userRepository.register(user, password)
}