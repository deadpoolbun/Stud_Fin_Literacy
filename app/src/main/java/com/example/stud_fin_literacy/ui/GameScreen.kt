package com.example.stud_fin_literacy.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.stud_fin_literacy.model.ScenarioType
import com.example.stud_fin_literacy.ui.components.MainButton
import com.example.stud_fin_literacy.viewmodel.GameViewModel

@Composable
fun GameScreen(
    vm: GameViewModel,
    userName: String,
    scenario: ScenarioType,
    onBack: () -> Unit,
    onSave: () -> Unit,
    onRestart: () -> Unit,
    onFinish: (Boolean) -> Unit
) {
    val state = vm.state
    val event = vm.currentEvent

    LaunchedEffect(vm.finished, vm.win) {
        if (vm.finished) {
            onFinish(vm.win)
        }
    }

    if (event != null) {
        AlertDialog(
            onDismissRequest = {},
            title = { Text("Случайное событие") },
            text = { Text(event.text) },
            confirmButton = {
                Column {
                    event.options.forEach { option ->
                        TextButton(
                            onClick = { vm.chooseEventOption(option, scenario) }
                        ) {
                            Text(option.title)
                        }
                    }
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = "Игрок: $userName",
            style = MaterialTheme.typography.headlineSmall
        )

        Text(
            text = "Сценарий: ${scenario.title}",
            style = MaterialTheme.typography.titleMedium
        )

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Цель: ${scenario.goal}")

                Spacer(modifier = Modifier.height(12.dp))

                LinearProgressIndicator(
                    progress = { vm.progress },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text("День: ${state.day}")
                Text("Баланс: ${state.money} ₽")
                Text("Знания: ${state.knowledge}")
                Text("Стресс: ${state.stress}")
            }
        }

        MainButton("Подработка (+800 ₽, +1 стресс)") {
            vm.doAction(
                moneyDelta = 800,
                knowledgeDelta = 0,
                stressDelta = 1,
                scenario = scenario
            )
        }

        MainButton("Изучать финансы (+2 знания)") {
            vm.doAction(
                moneyDelta = 0,
                knowledgeDelta = 2,
                stressDelta = 0,
                scenario = scenario
            )
        }

        MainButton("Купить еду (-350 ₽, -1 стресс)") {
            vm.doAction(
                moneyDelta = -350,
                knowledgeDelta = 0,
                stressDelta = -1,
                scenario = scenario
            )
        }

        MainButton(
            text = "💾 Сохранить прогресс",
            highlighted = true
        ) {
            onSave()
        }

        MainButton("Начать заново") {
            onRestart()
        }

        MainButton("Назад") {
            onBack()
        }
    }
}