package com.example.franciscabenitez_tm.viewmodel

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.Landscape
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.franciscabenitez_tm.R
import com.example.franciscabenitez_tm.model.*

@Composable
fun CrearSolicitud(
    modifier: Modifier = Modifier,
    usuarioData: UsuarioState,
    onVolverClick: () -> Unit,
    onGuardarSolicitud: (
        tipoCuenta: String,
        nombre: String,
        ubicacion: String,
        hectareas: String,
        monto: String
    ) -> Unit = { _, _, _, _, _ -> }
) {
    val esPrestador = usuarioData.tipoCuenta.equals("prestador", ignoreCase = true)

    var nombre by remember { mutableStateOf(usuarioData.nombre) }
    var ubicacion by remember { mutableStateOf(usuarioData.direccion) }
    var hectareas by remember { mutableStateOf("") }
    var monto by remember { mutableStateOf("") }
    var mensajeError by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 16.dp)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onVolverClick) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Volver",
                        tint = Color(0xFF2E7D32)
                    )
                }
                Image(
                    painter = painterResource(id = R.drawable.icono),
                    contentDescription = "Logo Fumigapp",
                    modifier = Modifier.size(36.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Fumigapp",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2E7D32)
                )
            }

            Text(
                text = if (esPrestador) "Ofrecer servicio" else "Nueva solicitud",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1B5E20)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = if (esPrestador) {
                    "Aquí podrás ofrecer tu servicio de fumigación, ingresando tu nombre, ubicación y precio por hectárea para que los clientes puedan ver tu oferta."
                } else {
                    "Aquí podrás crear una nueva solicitud de fumigación, ingresando tu nombre, ubicación, hectáreas y presupuesto estimado."
                },
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        tint = Color(0xFF2E7D32)
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(18.dp))

            OutlinedTextField(
                value = ubicacion,
                onValueChange = { ubicacion = it },
                label = { Text("Ubicación") },
                placeholder = { Text("Ej: Rancagua, Región de O'Higgins") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Place,
                        contentDescription = null,
                        tint = Color(0xFF2E7D32)
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(18.dp))

            if (esPrestador) {
                OutlinedTextField(
                    value = monto,
                    onValueChange = { monto = it },
                    label = { Text("Precio por hectárea ($)") },
                    placeholder = { Text("Ej: 45000") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.AttachMoney,
                            contentDescription = null,
                            tint = Color(0xFF2E7D32)
                        )
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )
            } else {
                OutlinedTextField(
                    value = hectareas,
                    onValueChange = { hectareas = it },
                    label = { Text("Cantidad de hectáreas") },
                    placeholder = { Text("Ej: 12") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Landscape,
                            contentDescription = null,
                            tint = Color(0xFF2E7D32)
                        )
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(18.dp))

                OutlinedTextField(
                    value = monto,
                    onValueChange = { monto = it },
                    label = { Text("Presupuesto estimado ($)") },
                    placeholder = { Text("Ej: 500000") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.AttachMoney,
                            contentDescription = null,
                            tint = Color(0xFF2E7D32)
                        )
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            if (mensajeError != null) {
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = mensajeError!!,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                val camposValidos = if (esPrestador) {
                    nombre.isNotBlank() && ubicacion.isNotBlank() && monto.isNotBlank()
                } else {
                    nombre.isNotBlank() && ubicacion.isNotBlank() && hectareas.isNotBlank() && monto.isNotBlank()
                }

                if (!camposValidos) {
                    mensajeError = "Por favor completa todos los campos obligatorios."
                } else {
                    mensajeError = null
                    val montoLimpio = monto.filter { it.isDigit() }.ifEmpty { monto.trim() }
                    val hectareasLimpias = if (esPrestador) {
                        "0"
                    } else {
                        hectareas.filter { it.isDigit() }.ifEmpty { hectareas.trim() }
                    }
                    onGuardarSolicitud(
                        usuarioData.tipoCuenta,
                        nombre.trim(),
                        ubicacion.trim(),
                        hectareasLimpias,
                        montoLimpio
                    )
                }
            },
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF2E7D32)
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text(
                text = if (esPrestador) "Ofrecer servicio" else "Crear solicitud",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}