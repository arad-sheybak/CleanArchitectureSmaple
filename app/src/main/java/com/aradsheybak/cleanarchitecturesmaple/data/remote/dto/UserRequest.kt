package com.aradsheybak.cleanarchitecturesmaple.data.remote.dto

import com.aradsheybak.cleanarchitecturesmaple.core.domain.entity.User

data class UserRequest(val name: String? = null, val email: String, val password: String) {
    companion object {
        fun fromUser(user: User, password: String) = UserRequest(user.name, user.email, password)
    }
}