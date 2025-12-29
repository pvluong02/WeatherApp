package com.example.activity.Data.Repository
import com.example.activity.Data.Api.WeatherApiService
import com.example.activity.Data.Model.WeatherResponse
import com.example.activity.Utils.Result
import retrofit2.Response

class WeatherRepository (private val apiService: WeatherApiService){
    suspend fun GetWeatherData(location: String) : Result<WeatherResponse> {
        return try {
            val response: Response<WeatherResponse> = apiService.GetCurrencyWeather(
                key = "679ca92f0d784915a4584133251212",
                q = location
            )
            if (response.isSuccessful) {
                val weatherResponse = response.body()
                if (weatherResponse != null) {
                    Result.Success(weatherResponse)// đóng gói gía trị
                } else {
                    Result.Errror(Exception("Reponse body is null"),)
                }
            } else {
                Result.Errror(Exception("Resquest fail with code ${response.code()}"),)
            }
        }catch (e: Exception) {
            Result.Errror(e)
        }
    }
}