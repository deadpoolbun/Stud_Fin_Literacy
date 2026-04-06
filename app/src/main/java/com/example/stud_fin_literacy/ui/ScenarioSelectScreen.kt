package com.example.stud_fin_literacy.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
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
            "Выбор сценария",
            style = MaterialTheme.typography.headlineSmall
        )

        ScenarioType.values().forEach { scenario ->

            ScenarioCard(
                title = scenario.title,
                goal = scenario.goal,
                onStart = { onSelect(scenario) }
            )
        }

        MainButton("Назад", onBack)
    }
}