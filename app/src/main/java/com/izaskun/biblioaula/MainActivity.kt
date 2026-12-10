package com.izaskun.biblioaula

import android.os.Bundle
import android.util.Patterns
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BiblioAula()
        }
    }
}

private val coloresBiblioteca = lightColorScheme(
    primary = Color(0xFF24483C),
    background = Color(0xFFF9F5EC),
    surface = Color(0xFFFFFCF6),
    onSurface = Color(0xFF202D27)
)

private data class Cuenta(val nombre: String, val correo: String, val contrasena: String)

@Composable
private fun BiblioAula() {
    var mostrarRegistro by remember { mutableStateOf(false) }
    var cuenta by remember { mutableStateOf<Cuenta?>(null) }
    var aviso by remember { mutableStateOf("") }

    MaterialTheme(colorScheme = coloresBiblioteca) {
        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            if (mostrarRegistro) {
                PantallaRegistro(
                    alRegistrar = { nuevaCuenta ->
                        cuenta = nuevaCuenta
                        aviso = "Cuenta de prueba creada. Ya puedes iniciar sesión."
                        mostrarRegistro = false
                    },
                    alVolver = { mostrarRegistro = false }
                )
            } else {
                PantallaLogin(cuenta, aviso) {
                    aviso = ""
                    mostrarRegistro = true
                }
            }
        }
    }
}

@Composable
private fun Cabecera() {
    Image(
        painter = painterResource(id = R.drawable.logo_biblioaula),
        contentDescription = "Logo de BiblioAula",
        modifier = Modifier.size(72.dp)
    )
    Text("BiblioAula", style = MaterialTheme.typography.titleLarge)
    Spacer(modifier = Modifier.height(12.dp))
}

@Composable
private fun PantallaLogin(cuenta: Cuenta?, aviso: String, alAbrirRegistro: () -> Unit) {
    var correo by remember { mutableStateOf(cuenta?.correo ?: "") }
    var contrasena by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf(aviso) }

    Column(
        modifier = Modifier.fillMaxSize()
            .safeDrawingPadding()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Cabecera()
        Text("Iniciar sesión", style = MaterialTheme.typography.headlineSmall)
        Text("Accede a la biblioteca de tu instituto.")
        OutlinedTextField(
            value = correo,
            onValueChange = { correo = it },
            label = { Text("Correo electrónico") },
            singleLine = true,
            modifier = Modifier.widthIn(max = 360.dp).fillMaxWidth()
        )
        OutlinedTextField(
            value = contrasena,
            onValueChange = { contrasena = it },
            label = { Text("Contraseña") },
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true,
            modifier = Modifier.widthIn(max = 360.dp).fillMaxWidth()
        )
        Button(
            onClick = {
                if (correo.isBlank() || contrasena.isBlank()) {
                    mensaje = "Rellena el correo y la contraseña."
                } else if (cuenta == null) {
                    mensaje = "Crea una cuenta de prueba primero."
                } else if (cuenta.correo.equals(correo.trim(), ignoreCase = true) &&
                    cuenta.contrasena == contrasena
                ) {
                    mensaje = "¡Hola, ${cuenta.nombre}! Has iniciado sesión."
                    contrasena = ""
                } else {
                    mensaje = "El correo o la contraseña no coinciden."
                }
            },
            modifier = Modifier.widthIn(max = 360.dp).fillMaxWidth()
        ) {
            Text("Entrar")
        }
        if (mensaje.isNotEmpty()) {
            Text(mensaje)
        }
        TextButton(onClick = alAbrirRegistro) {
            Text("Crear una cuenta")
        }
    }
}

@Composable
private fun PantallaRegistro(alRegistrar: (Cuenta) -> Unit, alVolver: () -> Unit) {
    var nombre by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    var repetirContrasena by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize()
            .safeDrawingPadding()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Cabecera()
        Text("Crea tu cuenta", style = MaterialTheme.typography.headlineSmall)
        Text("Rellena tus datos para acceder a la biblioteca.")
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            singleLine = true,
            modifier = Modifier.widthIn(max = 360.dp).fillMaxWidth()
        )
        OutlinedTextField(
            value = correo,
            onValueChange = { correo = it },
            label = { Text("Correo electrónico") },
            singleLine = true,
            modifier = Modifier.widthIn(max = 360.dp).fillMaxWidth()
        )
        OutlinedTextField(
            value = contrasena,
            onValueChange = { contrasena = it },
            label = { Text("Contraseña") },
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true,
            modifier = Modifier.widthIn(max = 360.dp).fillMaxWidth()
        )
        OutlinedTextField(
            value = repetirContrasena,
            onValueChange = { repetirContrasena = it },
            label = { Text("Repite la contraseña") },
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true,
            modifier = Modifier.widthIn(max = 360.dp).fillMaxWidth()
        )
        Button(
            onClick = {
                if (nombre.isBlank()) {
                    mensaje = "Escribe tu nombre."
                } else if (!Patterns.EMAIL_ADDRESS.matcher(correo.trim()).matches()) {
                    mensaje = "Escribe un correo válido."
                } else if (contrasena.length < 6) {
                    mensaje = "La contraseña debe tener al menos 6 caracteres."
                } else if (contrasena != repetirContrasena) {
                    mensaje = "Las contraseñas no coinciden."
                } else {
                    alRegistrar(Cuenta(nombre.trim(), correo.trim(), contrasena))
                }
            },
            modifier = Modifier.widthIn(max = 360.dp).fillMaxWidth()
        ) {
            Text("Registrarme")
        }
        if (mensaje.isNotEmpty()) {
            Text(mensaje)
        }
        TextButton(onClick = alVolver) {
            Text("Ya tengo cuenta")
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 780)
@Composable
private fun VistaLogin() {
    BiblioAula()
}

@Preview(showBackground = true, widthDp = 390, heightDp = 780)
@Composable
private fun VistaRegistro() {
    MaterialTheme(colorScheme = coloresBiblioteca) {
        Surface(color = MaterialTheme.colorScheme.background) {
            PantallaRegistro(alRegistrar = {}, alVolver = {})
        }
    }
}

