package com.example.retrofit_mvvm.model.dtos

data class PixabayResponse(
    val hits: List<Hit>,
    val total: Int,
    val totalHits: Int
)

//This data class act as a template for full complete jason, and it holds data from jason