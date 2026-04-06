package com.example.stud_fin_literacy.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.stud_fin_literacy.game.LiteracyEvaluator
import com.example.stud_fin_literacy.ui.components.MainButton

@Composable
fun ResultScreen(
    win: Boolean,
    onMenu: () -> Unit
) {

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            if (win)
                "🎉 Сценарий успешно завершён!"
            else
                "❌ Вы не достигли цели"
        )

        Spacer(Modifier.height(20.dp))

        MainButton(
            text = "Вернуться в меню",
            onClick = onMenu
        )
    }
}