package com.example.franciscabenitez_tm.model

import java.text.NumberFormat
import java.util.GregorianCalendar
import java.util.Locale

object ValidacionesFumigapp {

    fun esFechaValida(fecha: String): Boolean {
        val partes = fecha.trim().split("/")
        if (partes.size != 3 || partes[2].length != 4) return false

        val dia = partes[0].toIntOrNull() ?: return false
        val mes = partes[1].toIntOrNull() ?: return false
        val anio = partes[2].toIntOrNull() ?: return false

        return try {
            val calendario = GregorianCalendar().apply {
                isLenient = false
                set(anio, mes - 1, dia)
                time
            }
            calendario.get(GregorianCalendar.YEAR) == anio
        } catch (_: IllegalArgumentException) {
            false
        }
    }

    fun contrasenasCoinciden(contrasena: String, confirmar: String): Boolean {
        return contrasena.isNotBlank() &&
                confirmar.isNotBlank() &&
                contrasena == confirmar
    }

    fun esPrestador(tipoCuenta: String): Boolean {
        return tipoCuenta.equals("prestador", ignoreCase = true) ||
                tipoCuenta.equals("Prestador de servicio", ignoreCase = true)
    }

    fun validarSolicitudCliente(
        nombre: String,
        ubicacion: String,
        hectareas: String,
        presupuesto: String
    ): Boolean {
        val hectareasNum = hectareas.trim().toIntOrNull() ?: return false
        val montoNum = presupuesto.filter { it.isDigit() }.toLongOrNull() ?: return false
        return nombre.isNotBlank() &&
                ubicacion.isNotBlank() &&
                hectareasNum > 0 &&
                montoNum > 0
    }

    fun formatearPesos(valor: String, porHectarea: Boolean = false): String {
        val limpio = valor.filter { it.isDigit() }
        val numero = limpio.toLongOrNull()
        val formateado = if (numero != null) {
            val localeCl = Locale.Builder()
                .setLanguage("es")
                .setRegion("CL")
                .build()
            val nf = NumberFormat.getNumberInstance(localeCl)
            "$${nf.format(numero)}"
        } else {
            val texto = valor.trim()
            if (texto.startsWith("$")) texto else "$$texto"
        }
        return if (porHectarea) "$formateado / ha" else formateado
    }
}