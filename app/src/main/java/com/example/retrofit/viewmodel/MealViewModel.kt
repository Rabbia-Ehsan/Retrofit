package com.example.retrofit.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrofit.model.Meal
import com.example.retrofit.repository.MealRepository
import kotlinx.coroutines.launch

class MealViewModel : ViewModel() {

    private val repository = MealRepository()

    val meals = MutableLiveData<List<Meal>>()

    fun searchMeals(query: String) {

        viewModelScope.launch {

            val response =
                repository.searchMeals(query)

            if (response.isSuccessful) {

                meals.value =
                    response.body()?.meals
            }
        }
    }
}