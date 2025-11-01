package com.aradsheybak.cleanarchitecturesmaple.data.remote.dto

data class UserResponse(val id: String, val name: String, val email: String, val token: String? = null)
