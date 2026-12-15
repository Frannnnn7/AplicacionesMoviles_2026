package com.example.franciscabenitez_tm.data.remote

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    val usuario: String,
    val password: String
)

data class SignupRequest(
    val tipodecuenta: String,
    val name: String,
    val usuario: String,
    val fechadenacimiento: String,
    val direccion: String,
    val numerodetelefono: String,
    val password: String
)

data class AuthResponse(
    @SerializedName("authToken")
    val authToken: String? = null,
    @SerializedName("user_id")
    val userId: Long? = null
)

data class ServicioFumigacion(
    val id: Int = 0,
    @SerializedName("nombre")
    val prestador: String = "",
    val ubicacion: String = "",
    @SerializedName("distanciaKm")
    val distanciaKm: Int = 0,
    @SerializedName("precioPorHectarea")
    val precioPorHectarea: Int = 0
)

data class SolicitudCliente(
    val id: Int = 0,
    @SerializedName("nombre")
    val cliente: String = "",
    val ubicacion: String = "",
    @SerializedName("distancia_km")
    val distanciaKm: Int = 0,
    val hectareas: Int = 0,
    @SerializedName("presupuesto_total")
    val presupuestoTotal: String = ""
)

data class NuevaOfertaRequest(
    @SerializedName("nombre")
    val prestador: String,
    val ubicacion: String,
    @SerializedName("distanciaKm")
    val distanciaKm: Int,
    @SerializedName("precioPorHectarea")
    val precioPorHectarea: Int
)

data class NuevaSolicitudRequest(
    @SerializedName("nombre")
    val cliente: String,
    val ubicacion: String,
    @SerializedName("distancia_km")
    val distanciaKm: Int,
    val hectareas: Int,
    @SerializedName("presupuesto_total")
    val presupuestoTotal: String
)