package com.example.stud_fin_literacy.ui

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.stud_fin_literacy.ui.components.MainButton
import com.example.stud_fin_literacy.ui.components.ScreenContainer

@Composable
fun StartScreen(
    onLogin: () -> Unit,
    onRegister: () -> Unit,
    onGuest: () -> Unit
) {
    ScreenContainer {
        Text(
            text = "Финансовая грамотность студента",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(8.dp))

        MainButton("Войти",false, onLogin)
        MainButton("Зарегистрироваться",false, onRegister)
        MainButton("Играть как гость",false, onGuest)
    }
}