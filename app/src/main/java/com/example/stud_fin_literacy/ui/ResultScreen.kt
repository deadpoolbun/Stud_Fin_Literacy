package com.example.stud_fin_literacy.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.stud_fin_literacy.ui.components.MainButton

@Composable
fun ResultScreen(
    win: Boolean,
    score: Int,
    quality: String,
    onMenu: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = if (win)
                "🎉 Сценарий успешно завершён!"
            else
                "❌ Вы не достигли цели",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("Баллы: $score")
                Text("Качество прохождения: $quality")
            }
        }

        Spacer(Modifier.height(20.dp))

        MainButton(
            text = "Вернуться в меню",
            onClick = onMenu
        )
    }
}