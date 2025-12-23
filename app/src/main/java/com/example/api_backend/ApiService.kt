package com.example.api_backend

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface ApiService {

    @POST("login.php")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    @GET("ranking.php")
    suspend fun getRanking(@Query("user_id") userId: Int): Ranking
}
