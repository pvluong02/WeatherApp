package com.example.activity.Utils

sealed class Result<out T> {
    data class Success<out T>(val data: T ) : Result<T>()
    data class Errror(val exception: Exception) : Result<Nothing>()
}