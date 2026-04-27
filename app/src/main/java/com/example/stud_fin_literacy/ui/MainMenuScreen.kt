package com.example.stud_fin_literacy.ui.screens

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
fun MainMenuScreen(
    userName: String,
    onScenario: () -> Unit,
    onTest: () -> Unit,
    onChangeName: () -> Unit,
    onProgress: () -> Unit,
    onExit: () -> Unit,
) {

    ScreenContainer {

        Text(
            text = "Привет, $userName",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(Modifier.height(16.dp))

        MainButton("Сценарии обучения",false, onScenario)

        MainButton("Пройти тест",false, onTest)

        MainButton("Изменить имя",false, onChangeName)

        MainButton("Мой прогресс",false,onProgress)

        MainButton("Выход",false, onExit)
    }
}