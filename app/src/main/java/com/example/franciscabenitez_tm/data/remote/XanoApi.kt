package com.example.franciscabenitez_tm.data.remote

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface AuthApi {

    @POST("auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<AuthResponse>

    @POST("auth/signup")
    suspend fun signup(
        @Body request: SignupRequest
    ): Response<AuthResponse>
}

interface OfertasApi {

    @GET("ofertas")
    suspend fun obtenerOfertas(): List<ServicioFumigacion>

    @POST("ofertas")
    suspend fun crearOferta(
        @Body body: NuevaOfertaRequest
    ): ServicioFumigacion
}

interface SolicitudesApi {

    @GET("solicitudes")
    suspend fun obtenerSolicitudes(): List<SolicitudCliente>

    @POST("solicitudes")
    suspend fun crearSolicitud(
        @Body body: NuevaSolicitudRequest
    ): SolicitudCliente
}