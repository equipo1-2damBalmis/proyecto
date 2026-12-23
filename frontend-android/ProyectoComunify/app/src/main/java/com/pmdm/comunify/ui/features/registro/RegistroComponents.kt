package com.pmdm.comunify.ui.features.registro

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.Celebration
import androidx.compose.material.icons.outlined.Layers
import androidx.compose.material.icons.outlined.MeetingRoom
import androidx.compose.material.icons.outlined.PersonAdd
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.pmdm.comunify.ui.theme.ComunifyCard
import com.pmdm.comunify.ui.theme.ComunifyNavy

@Composable
fun EncabezadoRegistro() {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = "¡Bienvenido nuevo vecino!",
            style = MaterialTheme.typography.headlineLarge,
            color = ComunifyNavy
        )
        Text(
            text = "Gracias por unirte a nuestra comunidad",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

/*
 * Formulario únicamente visual.
 * Los campos guardan su propio texto para poder escribir, sin UiState,
 * ViewModel ni Events.
 */
@Composable
fun FormularioRegistro() {
    var usuario by remember { mutableStateOf("") }
    var piso by remember { mutableStateOf("") }
    var puerta by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = ComunifyCard),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = usuario,
                onValueChange = { usuario = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Identificación de vecino") },
                placeholder = { Text("Nombre completo, DNI o correo") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.Badge,
                        contentDescription = "Identificación"
                    )
                },
                singleLine = true
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = piso,
                    onValueChange = { piso = it },
                    modifier = Modifier.weight(1f),
                    label = { Text("Piso") },
                    placeholder = { Text("Ej: 3º") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Layers,
                            contentDescription = "Piso"
                        )
                    },
                    singleLine = true
                )

                OutlinedTextField(
                    value = puerta,
                    onValueChange = { puerta = it },
                    modifier = Modifier.weight(1f),
                    label = { Text("Puerta") },
                    placeholder = { Text("Ej: A") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.MeetingRoom,
                            contentDescription = "Puerta"
                        )
                    },
                    singleLine = true
                )
            }

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Contraseña") },
                placeholder = { Text("Mínimo 6 caracteres") },
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                singleLine = true
            )

            Spacer(Modifier.size(8.dp))

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = { /* Sin lógica: solo interfaz visual */ }
            ) {
                Icon(
                    imageVector = Icons.Outlined.PersonAdd,
                    contentDescription = null,
                    modifier = Modifier.size(ButtonDefaults.IconSize)
                )
                Spacer(Modifier.size(ButtonDefaults.IconSpacing))
                Text(text = "Completar Registro")
            }
        }
    }
}

@Composable
fun DialogoBienvenida(onConfirmar: () -> Unit) {
    AlertDialog(
        icon = {
            Icon(
                imageVector = Icons.Outlined.Celebration,
                contentDescription = "Registro completado"
            )
        },
        title = { Text(text = "¡Bienvenido a tu hogar!") },
        text = {
            Text(
                text = "Tus credenciales para el portal comunitario han sido creadas. " +
                        "Ya puedes consultar los avisos del edificio."
            )
        },
        onDismissRequest = onConfirmar,
        confirmButton = {
            TextButton(onClick = onConfirmar) {
                Text(text = "Acceder a la Comunidad")
            }
        }
    )
}