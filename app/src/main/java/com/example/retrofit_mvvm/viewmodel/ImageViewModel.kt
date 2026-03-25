package com.example.retrofit_mvvm.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrofit_mvvm.model.dtos.Hit
import com.example.retrofit_mvvm.model.repository.ImageRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch



class ImageViewModel: ViewModel() {

    //Creates repository only when needed & Connects ViewModel → Data layer
    private val repository: ImageRepository by lazy {
        ImageRepository()
    }

    private val _uiState = MutableStateFlow(UiState()) //mutable data means can change and only used in viewModel layer, it holds current data such as Loading, data, error
    val uiState = _uiState.asStateFlow() //immutable means value can't change and only used in ui layer it means exposing data to ui
    private val _query = MutableStateFlow("") //Stores user search input, Initially empty string

    //Called when user types in search bar, User types "sea" → _query = "sea"
    fun updateQuery(query: String){
        _query.update { query }
    }

    //This is the core logic for search optimization.
    init {
        viewModelScope.launch {
            _query
                .filter { it.isNotEmpty() } //Ignore empty search
                .distinctUntilChanged() //Prevent duplicate API calls
                .debounce { 500 } //Wait 5 seconds after user stops typing
                //Now we calls getImages() with updated query
                .collectLatest { query-> getImages(query) } //Collect latest value & Cancels previous API call if new query comes
        }
    }

    //API Call Function
    fun getImages(query: String) = viewModelScope.launch{
        _uiState.update { UiState(isLoading = true) } //UI shows loading spinner
        val result = repository.getImages(query) //get Data from repository
        if(result.isSuccess){
            _uiState.update { UiState(data = result.getOrThrow()) }
        }else{
            _uiState.update { UiState(error = result.exceptionOrNull()?.message.toString()) }
        }
    }


}

data class UiState(
    val isLoading: Boolean = false,
    val error: String = "",
    val data: List<Hit>? = null
)

/*
We use viewModelScope.launch to run asynchronous work (like API calls) safely inside a ViewModel without blocking the UI
and automatically cancel it when ViewModel is destroyed
 */