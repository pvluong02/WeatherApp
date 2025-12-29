package com.example.activity.ViewModel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.activity.Data.Model.WeatherResponse
import com.example.activity.Data.Repository.WeatherRepository
import com.example.activity.Utils.Result
import kotlinx.coroutines.launch
import kotlin.math.log


class WeatherViewModel(private val repository: WeatherRepository) : ViewModel() {
    private val _weatherData = MutableLiveData<WeatherResponse>() // theo dõi sự thay đổi của biến theo thời gian thực
    val weatherData:LiveData<WeatherResponse> = _weatherData

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String>()
    val errorMessage: LiveData<String> = _errorMessage

    // xử lý logic tác động lên ui
    //
    fun fetchWeatherData(location: String) {
        _isLoading.value = true
        viewModelScope.launch {
            val result = repository.GetWeatherData(location)
            when(result ) {
                is Result.Success -> {
                    _weatherData.value = result.data
                    _errorMessage.value = ""
                }
                is Result.Errror -> {
                    _errorMessage.value = result.exception.message ?: ""
                }
            }
            _isLoading.value = false
        }
    }
}
