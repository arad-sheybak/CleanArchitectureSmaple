package com.aradsheybak.cleanarchitecturesmaple.core.mapper

import com.aradsheybak.cleanarchitecturesmaple.core.domain.entity.User
import com.aradsheybak.cleanarchitecturesmaple.data.remote.dto.UserResponse

fun UserResponse.toDomain() = User(id, name, email)
