package com.example.rxJava

import io.reactivex.rxjava3.core.Single
import retrofit2.http.GET

interface ApiService {
    @GET("users")
    fun getUsers(): Single<List<User>>
}

data class User(
    val id: Int,
    val name: String,
    val email: String
)