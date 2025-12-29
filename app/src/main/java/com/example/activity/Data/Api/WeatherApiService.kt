package com.example.activity.Data.Api
import com.example.activity.Data.Model.WeatherResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.http.QueryMap

interface WeatherApiService {
    @GET("v1/current.json")
    suspend fun GetCurrencyWeather(
        @Query ("key") key: String,
        @Query ("q") q: String,
        @Query ("aqi") aqi: String = "yes"
    ): Response<WeatherResponse>
}