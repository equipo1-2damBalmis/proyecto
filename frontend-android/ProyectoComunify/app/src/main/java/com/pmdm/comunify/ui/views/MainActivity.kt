package com.pmdm.comunify.ui.views

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.pmdm.comunify.R
import com.pmdm.comunify.ui.features.bienvenida.BienvenidaScreen
import com.pmdm.comunify.ui.features.chats.ChatsScreen
import com.pmdm.comunify.ui.features.principal.PrincipalScreen
//import com.pmdm.comunify.ui.features.principal.PrincipalScreen
import com.pmdm.comunify.ui.features.registro.LoginScreen
import com.pmdm.comunify.ui.features.registro.RegistroScreen
import com.pmdm.comunify.ui.theme.ComunifyTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComunifyTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        // Aqui iran las pantallas de ui/features (registro, principal, chats, historial)
                        PantallasPrueba()
                        Text(text = stringResource(R.string.app_name))
                    }
                }
            }
        }
    }
}


@Composable
fun PantallasPrueba() {

    var pantallaSeleccionada by remember {
        mutableStateOf("Bienvenida")
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        // Botones para seleccionar las pantallas
        Column(
            modifier = Modifier.padding(8.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Button(onClick = { pantallaSeleccionada = "Bienvenida" }) {
                    Text("Bienvenida")
                }

                Button(onClick = { pantallaSeleccionada = "Chats" }) {
                    Text("Chats")
                }

                Button(onClick = { pantallaSeleccionada = "Login" }) {
                    Text("Login")
                }
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Button(onClick = { pantallaSeleccionada = "Principal" }) {
                    Text("Principal")
                }

                Button(onClick = { pantallaSeleccionada = "Registro" }) {
                    Text("Registro")
                }
            }
        }

        // Pantalla seleccionada
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
        ) {
            when (pantallaSeleccionada) {

                "Bienvenida" -> BienvenidaScreen()

                "Chats" -> ChatsScreen()

                "Login" -> LoginScreen()

                "Principal" -> PrincipalScreen()

                "Registro" -> RegistroScreen()
            }
        }
    }
}
