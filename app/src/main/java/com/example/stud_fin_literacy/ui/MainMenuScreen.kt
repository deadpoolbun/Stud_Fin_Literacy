package com.example.stud_fin_literacy.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.stud_fin_literacy.ui.components.MainButton
import com.example.stud_fin_literacy.ui.components.ScreenContainer

@Composable
fun MainMenuScreen(
    userName: String,
    onScenario: () -> Unit,
    onTest: () -> Unit,
    onChangeName: () -> Unit,
    onExit: () -> Unit
) {

    ScreenContainer {

        Text(
            text = "Привет, $userName",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(Modifier.height(16.dp))

        MainButton("Сценарии обучения", onScenario)

        MainButton("Пройти тест", onTest)

        MainButton("Изменить имя", onChangeName)

        MainButton("Выход", onExit)
    }
}