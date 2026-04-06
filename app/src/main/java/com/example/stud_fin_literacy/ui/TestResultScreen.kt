package com.example.stud_fin_literacy.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.stud_fin_literacy.ui.components.MainButton

@Composable
fun TestResultScreen(
    score: Int,
    onMenu: () -> Unit
) {

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text("Ваш результат теста")

        Spacer(Modifier.height(12.dp))

        Text("Баллы: $score")

        Spacer(Modifier.height(20.dp))

        MainButton(
            text = "Вернуться в меню",
            onClick = onMenu
        )
    }
}