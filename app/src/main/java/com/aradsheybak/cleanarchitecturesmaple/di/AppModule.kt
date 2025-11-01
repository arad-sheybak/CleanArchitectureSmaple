package com.aradsheybak.cleanarchitecturesmaple.di

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideRetrofit() = Retrofit.Builder()
        .baseUrl("https://api.yourapp.com/")
        .addConverterFactory(GsonConverterFactory.create()).build()

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit) = retrofit.create(ApiService::class.java)

    @Provides
    @Singleton
    fun provideRemoteDataSource(apiService: ApiService) = RemoteDataSource(apiService)

    @Provides
    @Singleton
    fun provideUserRepository(remoteDataSource: RemoteDataSource) =
        UserRepositoryImpl(remoteDataSource)

    @Provides
    @Singleton
    fun provideProductRepository(remoteDataSource: RemoteDataSource) =
        ProductRepositoryImpl(remoteDataSource)

    @Provides
    @Singleton
    fun provideCartRepository() = CartRepositoryImpl()

    @Provides
    fun provideLoginUseCase(userRepository: UserRepository) = LoginUseCase(userRepository)
    @Provides
    fun provideRegisterUseCase(userRepository: UserRepository) = RegisterUseCase(userRepository)
    @Provides
    fun provideGetCategoriesUseCase(productRepository: ProductRepository) =
        GetCategoriesUseCase(productRepository)

    @Provides
    fun provideGetProductsByCategoryUseCase(productRepository: ProductRepository) =
        GetProductsByCategoryUseCase(productRepository)

    @Provides
    fun provideAddToCartUseCase(cartRepository: CartRepository) = AddToCartUseCase(cartRepository)
    @Provides
    fun provideGetCartItemsUseCase(cartRepository: CartRepository) =
        GetCartItemsUseCase(cartRepository)
}
