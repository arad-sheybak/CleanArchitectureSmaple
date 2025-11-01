package com.aradsheybak.cleanarchitecturesmaple.data.repository

import com.aradsheybak.cleanarchitecturesmaple.core.domain.entity.User
import com.aradsheybak.cleanarchitecturesmaple.core.domain.repository.UserRepository
import com.aradsheybak.cleanarchitecturesmaple.data.remote.datasource.RemoteDataSource

class UserRepositoryImpl(private val remoteDataSource: RemoteDataSource) : UserRepository {
    override suspend fun login(email: String, password: String) = remoteDataSource.login(email, password)
    override suspend fun register(user: User, password: String) = remoteDataSource.register(user, password)
}