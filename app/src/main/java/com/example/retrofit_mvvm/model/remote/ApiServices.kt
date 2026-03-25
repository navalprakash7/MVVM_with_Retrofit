package com.example.retrofit_mvvm.model.remote

import com.example.retrofit_mvvm.model.dtos.PixabayResponse
import retrofit2.http.GET
import retrofit2.http.Query

//https://pixabay.com/api/?key=40308333-07c19e899666cb68334ed3a46&q=yellow

interface ApiServices {
    @GET("api/")
    suspend fun getImages(
        @Query("key") apiKey:String = "40308333-07c19e899666cb68334ed3a46",
        @Query("q") query:String
    ): PixabayResponse
}

//Here we define HTTP services like GET, POST, PUT, PATCH, DELETE.