package com.example.retrofit.Api

import com.example.retrofit.model.MealResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query
interface MealApi {
    @GET("search.php")
    suspend fun searchMeals(
        @Query("s") query: String
    ): Response<MealResponse>
}