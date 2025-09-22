package com.example.recipefinderapp.Retrofit

import retrofit2.http.Query
import com.example.recipefinderapp.Data.Retrofit.MealResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface MealApi{

    @GET("search.php")
    suspend fun searchMeals(@Query("s") query: String) : MealResponse

    @GET("lookup.php")
    suspend fun getMealById(@Query("i") id : String) : MealResponse

    companion object{
        private val BASE_URL = "https://www.themealdb.com/api/json/v1/1/"
        fun create() : MealApi{
            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(MealApi::class.java)
        }
    }

}