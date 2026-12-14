package com.example.franciscabenitez_tm

import com.example.franciscabenitez_tm.model.ValidacionesFumigapp
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FumigappUnitTest {

    // 1. Validación de fecha de nacimiento (casos válidos y casos borde)
    @Test
    fun fechaNacimiento_validaFechasRealesYRechazaCasosBorde() {
        assertTrue(ValidacionesFumigapp.esFechaValida("07/11/2005"))
        assertTrue(ValidacionesFumigapp.esFechaValida("29/02/2024")) // Año bisiesto
        assertFalse(ValidacionesFumigapp.esFechaValida("29/02/2025")) // No bisiesto
        assertFalse(ValidacionesFumigapp.esFechaValida("31/04/2025")) // Abril tiene 30 días
        assertFalse(ValidacionesFumigapp.esFechaValida("2005-11-07")) // Formato incorrecto
        assertFalse(ValidacionesFumigapp.esFechaValida("")) // Vacío
    }

    // 2. Validación de contraseñas (registro y edición de perfil)
    @Test
    fun contrasenas_validaCoincidenciaYRechazaVacios() {
        assertTrue(ValidacionesFumigapp.contrasenasCoinciden("Fumigapp2026", "Fumigapp2026"))
        assertFalse(ValidacionesFumigapp.contrasenasCoinciden("Fumigapp2026", "OtraClave"))
        assertFalse(ValidacionesFumigapp.contrasenasCoinciden("", ""))
        assertFalse(ValidacionesFumigapp.contrasenasCoinciden("   ", "   "))
    }

    // 3. Regla de negocio de roles (Cliente vs Prestador)
    @Test
    fun rolUsuario_identificaPrestadorYClienteCorrectamente() {
        assertTrue(ValidacionesFumigapp.esPrestador("Prestador de servicio"))
        assertTrue(ValidacionesFumigapp.esPrestador("prestador"))
        assertFalse(ValidacionesFumigapp.esPrestador("Cliente"))
        assertFalse(ValidacionesFumigapp.esPrestador(""))
    }

    // 4. Validación de solicitud de fumigación (campos y límites numéricos)
    @Test
    fun solicitudCliente_validaCamposYRechazaValoresInvalidos() {
        assertTrue(
            ValidacionesFumigapp.validarSolicitudCliente(
                nombre = "Juan Pérez",
                ubicacion = "Rancagua",
                hectareas = "5",
                presupuesto = "150000"
            )
        )
        assertFalse(
            ValidacionesFumigapp.validarSolicitudCliente(
                nombre = "Juan Pérez",
                ubicacion = "Rancagua",
                hectareas = "0", // Caso borde: 0 hectáreas
                presupuesto = "150000"
            )
        )
        assertFalse(
            ValidacionesFumigapp.validarSolicitudCliente(
                nombre = "Juan Pérez",
                ubicacion = "Rancagua",
                hectareas = "-3", // Caso borde: negativo
                presupuesto = "150000"
            )
        )
        assertFalse(
            ValidacionesFumigapp.validarSolicitudCliente(
                nombre = "",
                ubicacion = "Rancagua",
                hectareas = "5",
                presupuesto = "0"
            )
        )
    }

    // 5. Formateo de precios en pesos chilenos
    @Test
    fun formatearPesos_formateaMontosConYSinHectarea() {
        assertEquals("$150.000", ValidacionesFumigapp.formatearPesos("150000"))
        assertEquals("$25.000 / ha", ValidacionesFumigapp.formatearPesos("25000", porHectarea = true))
        assertEquals("$10.000", ValidacionesFumigapp.formatearPesos("$10.000"))
    }
}