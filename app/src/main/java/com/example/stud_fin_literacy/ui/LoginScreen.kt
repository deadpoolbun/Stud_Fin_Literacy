package com.example.stud_fin_literacy.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import com.example.stud_fin_literacy.ui.components.MainButton
import com.example.stud_fin_literacy.ui.components.ScreenContainer

@Composable
fun LoginScreen(
    onLogin: (String, String) -> Unit,
    onBack: () -> Unit
) {
    var login by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var errorText by remember { mutableStateOf("") }

    ScreenContainer {
        Text(
            text = "Вход",
            style = MaterialTheme.typography.headlineSmall
        )

        OutlinedTextField(
            value = login,
            onValueChange = {
                login = it
                errorText = ""
            },
            label = { Text("Логин") },
            singleLine = true
        )

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
                errorText = ""
            },
            label = { Text("Пароль") },
            singleLine = true
        )

        if (errorText.isNotBlank()) {
            Text(
                text = errorText,
                color = MaterialTheme.colorScheme.error
            )
        }

        MainButton("Войти") {
            if (login.isBlank() || password.isBlank()) {
                errorText = "Введите логин и пароль"
            } else {
                onLogin(login, password)
            }
        }

        MainButton("Назад") {
            onBack()
        }
    }
}