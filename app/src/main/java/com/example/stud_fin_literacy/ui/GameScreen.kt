package com.example.stud_fin_literacy.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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
    val feedback = vm.lastFeedback

    var showHelp by remember { mutableStateOf(false) }

    LaunchedEffect(vm.finished, vm.win) {
        if (vm.finished) {
            onFinish(vm.win)
        }
    }

    if (event != null) {
        AlertDialog(
            onDismissRequest = {},
            title = {
                Text("Случайное событие")
            },
            text = {
                Column {
                    Text(event.text)

                    Spacer(Modifier.height(12.dp))

                    Text(
                        text = "Краткая справка:",
                        style = MaterialTheme.typography.titleSmall
                    )

                    Text(event.theory)
                }
            },
            confirmButton = {
                Column {
                    event.options.forEach { option ->
                        TextButton(
                            onClick = {
                                vm.chooseEventOption(option, scenario)
                            }
                        ) {
                            Text(option.title)
                        }
                    }
                }
            }
        )
    }

    if (showHelp) {
        AlertDialog(
            onDismissRequest = {
                showHelp = false
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showHelp = false
                    }
                ) {
                    Text("Понятно")
                }
            },
            title = {
                Text("Правила игры")
            },
            text = {
                Column {
                    Text("Цель игры — достичь цели выбранного сценария.")

                    Spacer(Modifier.height(10.dp))

                    Text("Деньги тратятся на действия и обязательные расходы. Если баланс станет нулевым или отрицательным — сценарий будет провален.")

                    Spacer(Modifier.height(10.dp))

                    Text("Знания помогают принимать более безопасные и грамотные финансовые решения.")

                    Spacer(Modifier.height(10.dp))

                    Text("Стресс повышается от нагрузки. Если стресс станет слишком высоким — сценарий будет провален.")

                    Spacer(Modifier.height(10.dp))

                    Text("Случайные события появляются не всегда, а с некоторым шансом. После выбора варианта событие закрывается.")

                    Spacer(Modifier.height(10.dp))

                    Text("Прогресс показывает, насколько вы близки к достижению цели сценария.")
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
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
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text("Цель: ${scenario.goal}")

                Spacer(Modifier.height(12.dp))

                LinearProgressIndicator(
                    progress = { vm.progress },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(12.dp))

                Text("День: ${state.day}")
                Text("Баланс: ${state.money} ₽")
                Text("Знания: ${state.knowledge}")
                Text("Стресс: ${state.stress}")

                if (state.money < 500) {
                    Text(
                        text = "⚠ Денег почти нет",
                        color = Color.Red
                    )
                }

                if (state.stress > 7) {
                    Text(
                        text = "⚠ Высокий стресс",
                        color = Color.Red
                    )
                }
            }
        }

        if (feedback != null) {
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = feedback.title,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(feedback.message)
                }
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Персональный совет",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(Modifier.height(8.dp))

                Text(vm.advice)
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

        MainButton("Оплатить транспорт (-120 ₽)") {
            vm.doAction(
                moneyDelta = -120,
                knowledgeDelta = 0,
                stressDelta = 0,
                scenario = scenario
            )
        }

        MainButton("Купить учебные материалы (-500 ₽, +1 знание)") {
            vm.doAction(
                moneyDelta = -500,
                knowledgeDelta = 1,
                stressDelta = 0,
                scenario = scenario
            )
        }

        MainButton("Отдохнуть (-200 ₽, -2 стресс)") {
            vm.doAction(
                moneyDelta = -200,
                knowledgeDelta = 0,
                stressDelta = -2,
                scenario = scenario
            )
        }

        MainButton("Справка") {
            showHelp = true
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