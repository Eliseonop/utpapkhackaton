package com.utp.hackaton.core.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.utp.hackaton.core.AppRoute
import com.utp.hackaton.ui.theme.AppColors


@Composable
fun LoginScreen(navController: NavController) {
    var usuario by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    val viewModel: LoginViewModel = hiltViewModel()
    val usuarioState by viewModel.usuario.collectAsState()
    val errorState by viewModel.error.collectAsState()
    LaunchedEffect(usuarioState) {
        if (usuarioState != null) {
            navController.navigate(AppRoute.HomeMainRoute.route) {
//                popUpTo(AppRoute.LoginRoute) { inclusive = true }
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.atmosphericGradient)
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            // 🔸 Espaciador superior
            Spacer(modifier = Modifier.height(40.dp))

            // 🔸 Imagen superior (descomenta cuando tengas la imagen)
//            Image(
//                painter = painterResource(id = R.drawable.ic_login),
//                contentDescription = "Logo",
//                modifier = Modifier
//                    .size(100.dp)
//                    .padding(bottom = 16.dp)
//            )

            // 🔸 Texto principal
            Text(
                text = "Bienvenido",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontSize = 32.sp,
                    color = AppColors.textPrimary
                ),
                textAlign = TextAlign.Center
            )

            Text(
                text = "Inicia sesión para continuar",
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontSize = 14.sp,
                    color = AppColors.textTertiary
                ),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))
            if (errorState != null) {
                Text(
                    text = errorState ?: "",
                    color = Color.Red,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

            // 🔸 Campo de usuario
            OutlinedTextField(
                value = usuario,
                onValueChange = { usuario = it },
                label = { Text("Usuario", color = AppColors.textTertiary) },
                singleLine = true,
                leadingIcon = {
                    Icon(
                        Icons.Default.Person,
                        contentDescription = null,
                        tint = AppColors.iconSecondary
                    )
                },
                modifier = Modifier
                    .fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = AppColors.surface,
                    unfocusedContainerColor = AppColors.surface,
                    focusedBorderColor = AppColors.surfaceVariant,
                    unfocusedBorderColor = AppColors.surfaceVariant,
                    focusedTextColor = AppColors.textPrimary,
                    unfocusedTextColor = AppColors.textPrimary,
                    focusedLabelColor = AppColors.primary,
                    unfocusedLabelColor = AppColors.textTertiary,
                    cursorColor = AppColors.primary,
                    focusedLeadingIconColor = AppColors.primary,
                    unfocusedLeadingIconColor = AppColors.iconSecondary
                )
            )

            // 🔸 Campo de contraseña
            OutlinedTextField(
                value = contrasena,
                onValueChange = { contrasena = it },
                label = { Text("Contraseña", color = AppColors.textTertiary) },
                singleLine = true,
                leadingIcon = {
                    Icon(
                        Icons.Default.Lock,
                        contentDescription = null,
                        tint = AppColors.iconSecondary
                    )
                },
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                modifier = Modifier
                    .fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = AppColors.surface,
                    unfocusedContainerColor = AppColors.surface,
                    focusedBorderColor = AppColors.surfaceVariant,
                    unfocusedBorderColor = AppColors.surfaceVariant,
                    focusedTextColor = AppColors.textPrimary,
                    unfocusedTextColor = AppColors.textPrimary,
                    focusedLabelColor = AppColors.primary,
                    unfocusedLabelColor = AppColors.textTertiary,
                    cursorColor = AppColors.primary,
                    focusedLeadingIconColor = AppColors.primary,
                    unfocusedLeadingIconColor = AppColors.iconSecondary
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            // 🔸 Botón de Login
            Button(
                onClick = {
                    if (usuario.isNotBlank() && contrasena.isNotBlank()) {
                        viewModel.login(usuario, contrasena)
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppColors.primary,
                    contentColor = AppColors.onPrimary
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 4.dp,
                    pressedElevation = 8.dp
                )
            ) {
                Text(
                    "Iniciar Sesión",
                    color = Color.Black,
                    fontSize = 16.sp,
                    style = MaterialTheme.typography.labelLarge
                )
            }

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}