package com.example.franciscabenitez_tm.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object XanoClient {
    private const val BASE_URL = "https://x8ki-letl-twmt.n7.xano.io/api:_D8aanwl/"

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val auth: AuthApi by lazy {
        retrofit.create(AuthApi::class.java)
    }
}