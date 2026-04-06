package com.example.stud_fin_literacy.ui

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.stud_fin_literacy.ui.components.MainButton
import com.example.stud_fin_literacy.ui.components.ScreenContainer

@Composable
fun LoginScreen(
    onLogin: (String, String) -> Unit,
    onBack: () -> Unit
) {
    var login by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    ScreenContainer {
        Text("Вход", style = MaterialTheme.typography.headlineSmall)

        OutlinedTextField(
            value = login,
            onValueChange = { login = it },
            label = { Text("Логин") },
            singleLine = true
        )

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Пароль") },
            singleLine = true
        )

        MainButton("Войти") {
            if (login.isNotBlank() && password.isNotBlank()) {
                onLogin(login, password)
            }
        }

        MainButton("Назад", onBack)
    }
}