package com.pmdm.comunify.ui.features.registro

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pmdm.comunify.ui.theme.*

@Composable
fun LoginScreen(
    onVolverClick: () -> Unit = {},
    onRegistroClick: () -> Unit = {}
) {
    var correo by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    var recordarSesion by remember { mutableStateOf(false) }

    Scaffold(containerColor = ComunifyCream) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding)
                .verticalScroll(rememberScrollState()).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onVolverClick) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Volver", tint = ComunifyNavy)
                }
                Text("Volver", color = ComunifyNavy, style = MaterialTheme.typography.bodyMedium)
            }
            Spacer(Modifier.height(28.dp))
            Text("¡Qué alegría verte!", style = MaterialTheme.typography.headlineMedium, color = ComunifyNavy)
            Spacer(Modifier.height(8.dp))
            Text("Accede a tu comunidad", color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.height(30.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = ComunifyCard),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    OutlinedTextField(
                        value = correo, onValueChange = { correo = it },
                        modifier = Modifier.fillMaxWidth(), label = { Text("Correo electrónico") },
                        leadingIcon = { Icon(Icons.Default.Mail, contentDescription = null) },
                        singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                        shape = RoundedCornerShape(12.dp)
                    )
                    OutlinedTextField(
                        value = contrasena, onValueChange = { contrasena = it },
                        modifier = Modifier.fillMaxWidth(), label = { Text("Contraseña") },
                        leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) },
                        visualTransformation = PasswordVisualTransformation(), singleLine = true,
                        shape = RoundedCornerShape(12.dp)
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = recordarSesion, onCheckedChange = { recordarSesion = it })
                        Text("Recordar sesión", color = ComunifyTextSecondary)
                        Spacer(Modifier.weight(1f))
                        TextButton(onClick = {}) { Text("¿Olvidaste tu contraseña?") }
                    }
                    Button(
                        onClick = {}, modifier = Modifier.fillMaxWidth().height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = ComunifyTeal)
                    ) { Text("Iniciar sesión") }
                }
            }
            Spacer(Modifier.height(22.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("¿Todavía no tienes cuenta?", color = ComunifyTextSecondary)
                TextButton(onClick = onRegistroClick) { Text("Regístrate") }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LoginScreenPreview() { ComunifyTheme { LoginScreen() } }