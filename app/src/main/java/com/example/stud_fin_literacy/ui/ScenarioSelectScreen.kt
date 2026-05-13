package com.example.stud_fin_literacy.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.stud_fin_literacy.model.ScenarioType
import com.example.stud_fin_literacy.ui.components.MainButton
import com.example.stud_fin_literacy.ui.components.ScenarioCard
import com.example.stud_fin_literacy.ui.components.ScreenContainer

@Composable
fun ScenarioSelectScreen(
    onSelect: (ScenarioType) -> Unit,
    onBack: () -> Unit
) {
    ScreenContainer {
        Text(
            text = "Выбор сценария",
            style = MaterialTheme.typography.headlineSmall
        )

        ScenarioType.values().forEach { scenario ->
            ScenarioCard(
                title = scenario.title,
                goal = scenario.goal,
                onStart = {
                    onSelect(scenario)
                }
            )
        }

        MainButton("Назад") {
            onBack()
        }
    }
}