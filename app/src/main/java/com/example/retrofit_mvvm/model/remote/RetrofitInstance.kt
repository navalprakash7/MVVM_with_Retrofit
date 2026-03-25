package com.example.retrofit_mvvm.model.remote


import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {

    // Creates and configures a Retrofit instance as a singleton object
    private fun getInstance(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://pixabay.com/") // Base URL of the API
            .addConverterFactory(GsonConverterFactory.create()) // Converts JSON response into Kotlin objects
            .build() // Builds the Retrofit instance
    }

    // Creates an implementation of all ApiServices like (get,post,delete etc.) to call API endpoints
    fun getApiServices(): ApiServices {
        return getInstance().create(ApiServices::class.java)
    }
}
