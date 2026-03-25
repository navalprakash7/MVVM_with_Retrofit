package com.example.retrofit_mvvm.model.repository

import com.example.retrofit_mvvm.model.dtos.Hit
import com.example.retrofit_mvvm.model.remote.RetrofitInstance
import retrofit2.http.Query

class ImageRepository {

    private val apiService by lazy { RetrofitInstance.getApiServices() }

    suspend fun getImages(query: String) : Result<List<Hit>>{
        return try {
            val response = apiService.getImages(query = query)
            Result.success(response.hits)
        }catch (e: Exception){
            Result.failure(e)
        }
    }
}

//Repository pattern is used for getting data from dtos where data is currently hold and from server