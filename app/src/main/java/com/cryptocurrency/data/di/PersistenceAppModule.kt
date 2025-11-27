package com.cryptocurrency.data.di

import android.app.Application
import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object PersistenceAppModule {

    @Provides
    @Singleton
    private fun provideApplicationContext(context: Application): Context {
        return context.applicationContext
    }

}