package com.example.retrofit.repository

import com.example.retrofit.Api.RetrofitInstance

class MealRepository {

    suspend fun searchMeals(query: String) =

        RetrofitInstance.api.searchMeals(query)
}