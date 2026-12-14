package com.example.franciscabenitez_tm.data.remote

import com.google.gson.JsonObject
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
    val prestador: String = "",
    val ubicacion: String = "",
    @SerializedName("distancia_km")
    val distanciaKm: Int = 0,
    @SerializedName("precio_por_hectarea")
    val precioPorHectarea: String = ""
)

data class SolicitudCliente(
    val id: Int = 0,
    val cliente: String = "",
    val ubicacion: String = "",
    @SerializedName("distancia_km")
    val distanciaKm: Int = 0,
    val hectareas: Int = 0,
    @SerializedName("presupuesto_total")
    val presupuestoTotal: String = ""
)

data class NuevaOfertaRequest(
    val prestador: String,
    val ubicacion: String,
    @SerializedName("distancia_km")
    val distancia_km: Int,
    @SerializedName("precio_por_hectarea")
    val precio_por_hectarea: String
)

data class NuevaSolicitudRequest(
    val cliente: String,
    val ubicacion: String,
    @SerializedName("distancia_km")
    val distancia_km: Int,
    val hectareas: Int,
    @SerializedName("presupuesto_total")
    val presupuesto_total: String
)