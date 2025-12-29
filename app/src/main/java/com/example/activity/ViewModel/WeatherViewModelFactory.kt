package com.example.activity.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.activity.Data.Repository.WeatherRepository

/* là một máy tạo ra WeatherViewModel
    _ biết cách tạo ra ViewModel bằng cách truyền chính xác respository
    _ khi muốn thợ làm việc thì đưa thợ vào ViewModelProvider
    _ Model ViewModelProvider sẽ tự gọi thợ khi tạo viewModel

*/

class WeatherViewModelFactory(private val repository: WeatherRepository): ViewModelProvider.Factory{

    @Suppress("UNCHECKED CAST")
    override fun <T : ViewModel> create (modelClass: Class<T>):T {
        if (modelClass.isAssignableFrom(WeatherViewModel::class.java)){// kiểm tra đúng kiểu view Model chưa
            //isAssignableFrom là gọi kiểm tra ( nếu đúng là kiểu WeatherViewModel thì mới làm việc tiếp)
            return WeatherViewModel(repository) as T // trả về weatherViewModel có parameter là repository và ép kiểu về T (viewModel)
        }
        throw IllegalArgumentException("Unknow ViewModel class")
    }
}