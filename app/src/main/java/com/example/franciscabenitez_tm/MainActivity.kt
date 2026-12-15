package com.example.franciscabenitez_tm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.franciscabenitez_tm.data.remote.NuevaOfertaRequest
import com.example.franciscabenitez_tm.data.remote.NuevaSolicitudRequest
import com.example.franciscabenitez_tm.model.UsuarioState
import com.example.franciscabenitez_tm.model.ValidacionesFumigapp
import com.example.franciscabenitez_tm.repository.SesionManager
import com.example.franciscabenitez_tm.repository.XanoRepository
import com.example.franciscabenitez_tm.viewmodel.CrearSolicitud
import com.example.franciscabenitez_tm.viewmodel.EditarPerfil
import com.example.franciscabenitez_tm.viewmodel.Inicio
import com.example.franciscabenitez_tm.viewmodel.LogIn
import com.example.franciscabenitez_tm.viewmodel.PagPrincipal_Cli
import com.example.franciscabenitez_tm.viewmodel.PagPrincipal_Pres
import com.example.franciscabenitez_tm.viewmodel.Perfil
import com.example.franciscabenitez_tm.viewmodel.SingUp
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val sesionManager = SesionManager(this)
        val xanoRepository = XanoRepository()

        setContent {
            MaterialTheme {
                val scope = rememberCoroutineScope()

                var usuarioLogueado by remember {
                    mutableStateOf(
                        if (sesionManager.sesionIniciada()) {
                            sesionManager.obtenerUsuario()
                        } else {
                            UsuarioState()
                        }
                    )
                }

                var pantalla by remember {
                    mutableStateOf(
                        if (sesionManager.sesionIniciada()) {
                            if (usuarioLogueado.tipoCuenta == "Cliente") {
                                "pagprincipal_cli"
                            } else {
                                "pagprincipal_pres"
                            }
                        } else {
                            "inicio"
                        }
                    )
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    when (pantalla) {

                        "inicio" -> Inicio(
                            modifier = Modifier.padding(innerPadding),
                            login = { pantalla = "login" },
                            singup = { pantalla = "singup" }
                        )

                        "singup" -> SingUp(
                            modifier = Modifier.padding(innerPadding),
                            onCrearCuenta = { datosUsuario ->
                                usuarioLogueado = datosUsuario
                                sesionManager.guardarSesion(datosUsuario)

                                pantalla = if (datosUsuario.tipoCuenta == "Cliente") {
                                    "pagprincipal_cli"
                                } else {
                                    "pagprincipal_pres"
                                }
                            }
                        )

                        "login" -> LogIn(
                            modifier = Modifier.padding(innerPadding),
                            onContinuar = { datosUsuario ->
                                usuarioLogueado = datosUsuario
                                sesionManager.guardarSesion(datosUsuario)

                                pantalla = if (datosUsuario.tipoCuenta == "Cliente") {
                                    "pagprincipal_cli"
                                } else {
                                    "pagprincipal_pres"
                                }
                            }
                        )

                        "pagprincipal_cli" -> PagPrincipal_Cli(
                            modifier = Modifier.padding(innerPadding),
                            usuarioData = usuarioLogueado,
                            onPerfilClick = { pantalla = "perfil" },
                            onAgregarSolicitudClick = { pantalla = "crear_solicitud" }
                        )

                        "pagprincipal_pres" -> PagPrincipal_Pres(
                            modifier = Modifier.padding(innerPadding),
                            usuarioData = usuarioLogueado,
                            onPerfilClick = { pantalla = "perfil" },
                            onAgregarSolicitudClick = { pantalla = "crear_solicitud" }
                        )

                        "crear_solicitud" -> CrearSolicitud(
                            modifier = Modifier.padding(innerPadding),
                            usuarioData = usuarioLogueado,
                            onVolverClick = {
                                pantalla = if (usuarioLogueado.tipoCuenta == "Cliente") {
                                    "pagprincipal_cli"
                                } else {
                                    "pagprincipal_pres"
                                }
                            },
                            onGuardarSolicitud = { tipoCuenta, nombre, ubicacion, hectareas, monto ->
                                val esPrestador = ValidacionesFumigapp.esPrestador(tipoCuenta)

                                scope.launch {
                                    if (esPrestador) {
                                        xanoRepository.crearOferta(
                                            NuevaOfertaRequest(
                                                prestador = nombre,
                                                ubicacion = ubicacion,
                                                distanciaKm = 0,
                                                precioPorHectarea = monto.toIntOrNull() ?: 0
                                            )
                                        ).onSuccess {
                                            pantalla = "pagprincipal_pres"
                                        }.onFailure { error ->
                                            android.util.Log.e("XANO_POST", "Error al crear oferta: ${error.message}", error)
                                        }
                                    } else {
                                        xanoRepository.crearSolicitud(
                                            NuevaSolicitudRequest(
                                                cliente = nombre,
                                                ubicacion = ubicacion,
                                                distanciaKm = 0,
                                                hectareas = hectareas.toIntOrNull() ?: 0,
                                                presupuestoTotal = monto
                                            )
                                        ).onSuccess {
                                            pantalla = "pagprincipal_cli"
                                        }.onFailure { error ->
                                            android.util.Log.e("XANO_POST", "Error al crear solicitud: ${error.message}", error)
                                        }
                                    }
                                }
                            }
                        )

                        "perfil" -> Perfil(
                            modifier = Modifier.padding(innerPadding),
                            usuarioData = usuarioLogueado,
                            onEditarClick = { pantalla = "editar_perfil" },
                            onVolver = {
                                pantalla = if (usuarioLogueado.tipoCuenta == "Cliente") {
                                    "pagprincipal_cli"
                                } else {
                                    "pagprincipal_pres"
                                }
                            },
                            onCerrarSesion = {
                                sesionManager.cerrarSesion()
                                usuarioLogueado = UsuarioState()
                                pantalla = "inicio"
                            }
                        )

                        "editar_perfil" -> EditarPerfil(
                            modifier = Modifier.padding(innerPadding),
                            usuarioActual = usuarioLogueado,
                            onGuardarCambios = { usuarioEditado ->
                                usuarioLogueado = usuarioEditado
                                sesionManager.guardarSesion(usuarioEditado)
                                pantalla = "perfil"
                            },
                            onCancelar = { pantalla = "perfil" }
                        )
                    }
                }
            }
        }
    }
}