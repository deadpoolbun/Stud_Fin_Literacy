package com.example.stud_fin_literacy.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import com.example.stud_fin_literacy.ui.components.MainButton
import com.example.stud_fin_literacy.ui.components.ScreenContainer

@Composable
fun RegisterScreen(
    onRegister: (String, String, String) -> Unit,
    onBack: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var login by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var errorText by remember { mutableStateOf("") }

    ScreenContainer {
        Text(
            text = "Регистрация",
            style = MaterialTheme.typography.headlineSmall
        )

        OutlinedTextField(
            value = name,
            onValueChange = {
                name = it
                errorText = ""
            },
            label = { Text("Имя") },
            singleLine = true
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

        MainButton("Создать аккаунт") {
            if (name.isBlank() || login.isBlank() || password.isBlank()) {
                errorText = "Заполните все поля"
            } else {
                onRegister(name, login, password)
            }
        }

        MainButton("Назад") {
            onBack()
        }
    }
}