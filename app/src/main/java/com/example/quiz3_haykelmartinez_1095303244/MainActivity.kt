package com.example.quiz3_haykelmartinez_1095303244

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quiz3_haykelmartinez_1095303244.ui.theme.Quiz3_HaykelMartinez_1095303244Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Quiz3_HaykelMartinez_1095303244Theme {
                AppNavigation()
            }
        }
    }
}

// ─── Navegación entre pantallas ───────────────────────────────────────────────
@Composable
fun AppNavigation() {
    var currentScreen by remember { mutableStateOf("login") }

    when (currentScreen) {
        "login"   -> LoginScreen(onLoginSuccess = { currentScreen = "welcome" })
        "welcome" -> WelcomeScreen(onLogout = { currentScreen = "login" })
    }
}

// ─── Pantalla de Login ─────────────────────────────────────────────────────────
@Composable
fun LoginScreen(onLoginSuccess: () -> Unit) {
    // Credenciales fijas (sin base de datos)
    val validUser     = "haykel"
    val validPassword = "1234"

    var username     by remember { mutableStateOf("") }
    var password     by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    val gradientBg = Brush.verticalGradient(
        colors = listOf(Color(0xFF0F2027), Color(0xFF203A43), Color(0xFF2C5364))
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(gradientBg),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1A2A3A).copy(alpha = 0.95f)),
            elevation = CardDefaults.cardElevation(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(32.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // Ícono superior
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(Brush.radialGradient(listOf(Color(0xFF00C9FF), Color(0xFF92FE9D)))),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Usuario",
                        tint = Color.White,
                        modifier = Modifier.size(44.dp)
                    )
                }

                Text(
                    text = "Iniciar Sesión",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Text(
                    text = "Datos Personales App",
                    fontSize = 14.sp,
                    color = Color(0xFF92FE9D),
                    fontWeight = FontWeight.Medium
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Campo usuario
                OutlinedTextField(
                    value = username,
                    onValueChange = { username = it; errorMessage = "" },
                    label = { Text("Usuario", color = Color(0xFFB0BEC5)) },
                    leadingIcon = {
                        Icon(Icons.Default.AccountCircle, contentDescription = null, tint = Color(0xFF00C9FF))
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor   = Color(0xFF00C9FF),
                        unfocusedBorderColor = Color(0xFF546E7A),
                        focusedTextColor     = Color.White,
                        unfocusedTextColor   = Color.White,
                        cursorColor          = Color(0xFF00C9FF)
                    ),
                    shape = RoundedCornerShape(12.dp)
                )

                // Campo contraseña
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it; errorMessage = "" },
                    label = { Text("Contraseña", color = Color(0xFFB0BEC5)) },
                    leadingIcon = {
                        Icon(Icons.Default.Lock, contentDescription = null, tint = Color(0xFF00C9FF))
                    },
                    trailingIcon = {
                        IconButton(onClick = { showPassword = !showPassword }) {
                            Icon(
                                imageVector = if (showPassword) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                contentDescription = null,
                                tint = Color(0xFF546E7A)
                            )
                        }
                    },
                    visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor   = Color(0xFF00C9FF),
                        unfocusedBorderColor = Color(0xFF546E7A),
                        focusedTextColor     = Color.White,
                        unfocusedTextColor   = Color.White,
                        cursorColor          = Color(0xFF00C9FF)
                    ),
                    shape = RoundedCornerShape(12.dp)
                )

                // Error
                if (errorMessage.isNotEmpty()) {
                    Text(
                        text = errorMessage,
                        color = Color(0xFFFF5252),
                        fontSize = 13.sp,
                        textAlign = TextAlign.Center
                    )
                }

                // Botón login
                Button(
                    onClick = {
                        when {
                            username.isBlank() || password.isBlank() ->
                                errorMessage = "Por favor completa todos los campos."
                            username == validUser && password == validPassword ->
                                onLoginSuccess()
                            else ->
                                errorMessage = "Usuario o contraseña incorrectos."
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF00C9FF)
                    )
                ) {
                    Text("INGRESAR", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF0F2027))
                }

                // Hint de credenciales
                Text(
                    text = "Usuario: haykel  |  Contraseña: 1234",
                    fontSize = 11.sp,
                    color = Color(0xFF546E7A),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

// ─── Pantalla de Bienvenida ────────────────────────────────────────────────────
@Composable
fun WelcomeScreen(onLogout: () -> Unit) {
    val gradientBg = Brush.verticalGradient(
        colors = listOf(Color(0xFF0F2027), Color(0xFF203A43), Color(0xFF2C5364))
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(gradientBg)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        // Avatar
        Box(
            modifier = Modifier
                .size(100.dp)
                .clip(CircleShape)
                .background(Brush.radialGradient(listOf(Color(0xFF92FE9D), Color(0xFF00C9FF)))),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "HM",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0F2027)
            )
        }

        Text(
            text = "¡Bienvenido!",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Text(
            text = "Haykel Steller Martinez Carvajal",
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF92FE9D),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(4.dp))

        // Tarjeta de datos personales
        InfoCard(title = "Datos Personales") {
            InfoRow(icon = Icons.Default.Badge,       label = "Nombre",     value = "Haykel Steller Martinez Carvajal")
            InfoRow(icon = Icons.Default.CreditCard,  label = "Cédula",     value = "1.095.303.244")
            InfoRow(icon = Icons.Default.School,      label = "Carrera",    value = "Ingeniería de Sistemas")
            InfoRow(icon = Icons.Default.Business,    label = "Universidad",value = "UDI - Bucaramanga")
            InfoRow(icon = Icons.Default.LocationOn,  label = "Ciudad",     value = "Bucaramanga, Santander")
            InfoRow(icon = Icons.Default.Email,       label = "Semestre",   value = "6to Semestre")
        }

        // Tarjeta de fases de desarrollo con IA
        InfoCard(title = "Fases de Desarrollo con IA (Géminis)") {
            PhaseItem(number = "1", phase = "Diseño de UI",
                desc  = "Se le indicó a Géminis el esquema de colores, estructura de pantallas (Login + Welcome) y los componentes Compose necesarios.")
            PhaseItem(number = "2", phase = "Generación del Login",
                desc  = "Géminis generó el Composable LoginScreen con validación local, campos de texto, manejo de errores y toggle de contraseña.")
            PhaseItem(number = "3", phase = "Pantalla de Bienvenida",
                desc  = "Se solicitó a Géminis crear WelcomeScreen con avatar, tarjetas de información y datos personales del estudiante.")
            PhaseItem(number = "4", phase = "Tema y Estilos",
                desc  = "Géminis propuso el sistema de colores oscuro con gradientes azul-verde, definido en Theme.kt y Color.kt.")
            PhaseItem(number = "5", phase = "Navegación",
                desc  = "Se implementó AppNavigation() con estado mutableStateOf para cambiar entre pantallas sin dependencia de NavController.")
            PhaseItem(number = "6", phase = "Revisión y Correcciones",
                desc  = "Se revisaron errores de compilación con Géminis, ajustando imports, versiones de dependencias y nombres de paquetes.")
        }

        // Botón logout
        OutlinedButton(
            onClick = onLogout,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFFF5252)),
            border = androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFFFF5252))
        ) {
            Icon(Icons.Default.Logout, contentDescription = null, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("CERRAR SESIÓN", fontWeight = FontWeight.Bold, fontSize = 15.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

// ─── Composables auxiliares ───────────────────────────────────────────────────
@Composable
fun InfoCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A2A3A).copy(alpha = 0.95f)),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF00C9FF)
            )
            HorizontalDivider(color = Color(0xFF203A43), thickness = 1.dp)
            content()
        }
    }
}

@Composable
fun InfoRow(icon: ImageVector, label: String, value: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(icon, contentDescription = null, tint = Color(0xFF92FE9D), modifier = Modifier.size(22.dp))
        Column {
            Text(text = label, fontSize = 11.sp, color = Color(0xFF78909C))
            Text(text = value, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = Color.White)
        }
    }
}

@Composable
fun PhaseItem(number: String, phase: String, desc: String) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .size(28.dp)
                .clip(CircleShape)
                .background(Color(0xFF00C9FF)),
            contentAlignment = Alignment.Center
        ) {
            Text(text = number, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0F2027))
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(text = phase, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF92FE9D))
            Text(text = desc, fontSize = 12.sp, color = Color(0xFFB0BEC5), lineHeight = 18.sp)
        }
    }
}