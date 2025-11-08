package com.cafeteria.app.network

import android.content.Context
import com.cafeteria.app.data.local.CartDataStore
import com.cafeteria.app.data.local.RegionDataStore
import com.cafeteria.app.data.local.ReviewDataStore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

/**
 * Módulo Hilt COMPLETO - Com TODOS os DataStores
 * SUBSTITUIR: app/src/main/java/com/cafeteria/app/network/NetworkModule.kt
 */
@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    // ========== REDE ==========

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        return OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .retryOnConnectionFailure(true)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://fake-coffee-api.vercel.app/")
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): ApiService {
        return retrofit.create(ApiService::class.java)
    }

    // ========== DATASTORE (TODOS!) ==========

    @Provides
    @Singleton
    fun provideCartDataStore(
        @ApplicationContext context: Context
    ): CartDataStore {
        return CartDataStore(context)
    }

    @Provides
    @Singleton
    fun provideRegionDataStore(
        @ApplicationContext context: Context
    ): RegionDataStore {
        return RegionDataStore(context)
    }

    @Provides
    @Singleton
    fun provideReviewDataStore(
        @ApplicationContext context: Context
    ): ReviewDataStore {
        return ReviewDataStore(context)
    }
}