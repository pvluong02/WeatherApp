package com.example.activity.Ui

import android.content.Context
import android.os.Bundle
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.activity.Data.Api.RetrofitClient
import com.example.activity.Data.Api.WeatherApiService
import com.example.activity.Data.Model.WeatherResponse
import com.example.activity.Data.Repository.WeatherRepository
import com.example.activity.ViewModel.WeatherViewModel
import com.example.activity.ViewModel.WeatherViewModelFactory
import com.example.activity.databinding.ActivityMainBinding

private lateinit var binding: ActivityMainBinding
class MainActivity : AppCompatActivity() {

    private val viewModel: WeatherViewModel by viewModels {
        WeatherViewModelFactory(
            WeatherRepository(RetrofitClient.instance)
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        InitView()
        SetUpObservers()
    }

    private fun SetUpObservers() {
        viewModel.weatherData.observe(this, { weatherData ->
            weatherData?.let {
                UpdateWeatherUi(it)
            }
        })

        viewModel.isLoading.observe(this, {isloading ->
            binding.progressBar.visibility = if (isloading) View.VISIBLE else View.GONE
        })

        viewModel.errorMessage.observe(this, {errorMessage ->
            if (errorMessage.isNotEmpty()) {
                binding.tvError.text = errorMessage
                binding.tvError.visibility = View.VISIBLE
                binding.weatherCard.visibility = View.GONE

            }
            else {
                binding.tvError.visibility = View.GONE
            }


        })
    }

    private fun UpdateWeatherUi(weatherRespose: WeatherResponse) {
        binding.tvLocation.text = "${weatherRespose.location.name}, ${weatherRespose.location.country}"
        binding.tvTemperature.text = "${weatherRespose.current.temp_c}ºC"
        binding.tvCondition.text = weatherRespose.current.condition.text
        binding.tvFeelsLike.text = "${weatherRespose.current.feelslike_c}ºC"
        binding.tvHumidity.text = "${weatherRespose.current.humidity}%"
        binding.tvWind.text = "${weatherRespose.current.wind_kph}Km/h"

        binding.weatherCard.visibility = View.VISIBLE
    }

    private fun InitView() {
        binding.btnSearch.setOnClickListener {
            val location = binding.etSearch.text.toString()
            if (location.isNotEmpty()) {
                //hideKeyBoard()
                viewModel.fetchWeatherData(location)
            }
            else {
                binding.etSearch.error = "Please enter location"
                Toast.makeText(this, "Please enter location", Toast.LENGTH_SHORT).show()
            }

        }
    }

//    private fun hideKeyBoard() {
//        val view = this.currentFocus
//        view?.let {
//            val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
//            imm.hideSoftInputFromWindow(it.windowToken, 0)
//        }
//    }


}

