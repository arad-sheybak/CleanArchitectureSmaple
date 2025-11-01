package com.aradsheybak.cleanarchitecturesmaple.data.repository

import com.aradsheybak.cleanarchitecturesmaple.core.domain.repository.ProductRepository
import com.aradsheybak.cleanarchitecturesmaple.data.remote.datasource.RemoteDataSource

class ProductRepositoryImpl(private val remoteDataSource: RemoteDataSource) : ProductRepository {
    override suspend fun getCategories() = remoteDataSource.getCategories()
    override suspend fun getProductsByCategory(categoryId: String) = remoteDataSource.getProductsByCategory(categoryId)
}
