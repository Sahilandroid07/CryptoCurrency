package com.cryptocurrency.data.di

import com.cryptocurrency.common.Constants
import com.cryptocurrency.data.remote.service.CoinPaprikaService
import com.cryptocurrency.data.repository.CoinRepositoryImpl
import com.cryptocurrency.domain.repository.CoinRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideCoinPaprikaApi(): CoinPaprikaService {
        return Retrofit.Builder()
            .baseUrl(Constants.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CoinPaprikaService::class.java)
    }

    @Provides
    @Singleton
    fun provideCoinRepository(service: CoinPaprikaService): CoinRepository {
        return CoinRepositoryImpl(service)
    }
}