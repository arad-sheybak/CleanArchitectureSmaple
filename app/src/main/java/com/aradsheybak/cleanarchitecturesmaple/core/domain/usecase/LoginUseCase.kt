package com.aradsheybak.cleanarchitecturesmaple.core.domain.usecase

import com.aradsheybak.cleanarchitecturesmaple.core.domain.repository.UserRepository

class LoginUseCase(private val userRepository: UserRepository) {
    suspend fun execute(email: String, password: String) = userRepository.login(email, password)
}