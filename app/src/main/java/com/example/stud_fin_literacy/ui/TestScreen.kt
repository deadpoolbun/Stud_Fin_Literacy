package com.example.stud_fin_literacy.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun TestScreen(
    onBack: () -> Unit,
    onFinish: (Int) -> Unit
) {

    var score by remember { mutableStateOf(0) }

    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {

        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            Text("Тест финансовой грамотности")

            Button(onClick = { score += 10 }) {
                Text("Правильный ответ")
            }

            Button(onClick = { onFinish(score) }) {
                Text("Завершить тест")
            }

            Button(onClick = onBack) {
                Text("Назад")
            }
        }
    }
}