package com.cafeteria.app.network

import com.cafeteria.app.data.model.Product
import retrofit2.Response
import retrofit2.http.GET

/**
 * Interface do Retrofit para consumir a Fake Coffee API
 */
interface ApiService {
    @GET("api")
    suspend fun getProducts(): Response<List<Product>>
}