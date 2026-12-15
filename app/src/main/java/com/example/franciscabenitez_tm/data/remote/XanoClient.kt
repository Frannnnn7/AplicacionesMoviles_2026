package com.example.franciscabenitez_tm.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object XanoClient {
    private const val BASE_URL = "https://x8ki-letl-twmt.n7.xano.io/api:_D8aanwl/"
    private const val TABLAS_BASE_URL = "https://x8ki-letl-twmt.n7.xano.io/api:NJT47sQr/"

    private fun retrofit(baseUrl: String): Retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val retrofit: Retrofit by lazy {
        retrofit(BASE_URL)
    }

    val auth: AuthApi by lazy {
        retrofit.create(AuthApi::class.java)
    }

    val ofertas: OfertasApi by lazy {
        retrofit(TABLAS_BASE_URL).create(OfertasApi::class.java)
    }

    val solicitudes: SolicitudesApi by lazy {
        retrofit(TABLAS_BASE_URL).create(SolicitudesApi::class.java)
    }
}