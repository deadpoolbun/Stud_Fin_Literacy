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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import com.example.stud_fin_literacy.data.LessonProvider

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
    var showHelp by remember { mutableStateOf(false) }
    val lesson = vm.currentLesson

    LaunchedEffect(vm.finished, vm.win) {
        if (vm.finished) {
            onFinish(vm.win)
        }
    }

    if (event != null) {
        AlertDialog(
            onDismissRequest = {},
            title = { Text("Случайное событие") },
            text = {
                Column {
                    Text(event.text)
                    Spacer(Modifier.height(12.dp))
                    Text("Справка: ${event.theory}")
                }
            },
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
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Цель: ${scenario.goal}")

                Spacer(modifier = Modifier.height(12.dp))

                LinearProgressIndicator(
                    progress = { vm.progress },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text("📅 День: ${vm.state.day}")
                        Text("💰 Деньги: ${vm.state.money}")
                        Text("📚 Знания: ${vm.state.knowledge}")
                        Text("😰 Стресс: ${vm.state.stress}")
                        if (state.money < 500) {
                            Text(
                                text = "⚠️ Денег почти нет",
                                color = Color.Red
                            )
                        }

                        if (state.stress > 7) {
                            Text(
                                text = "⚠️ Высокий стресс",
                                color = Color.Red
                            )
                        }
                    }
                }
            }
        }

        vm.lastFeedback?.let { feedback ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text(feedback.title, style = MaterialTheme.typography.titleMedium)
                    Text(feedback.message)
                }
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Text("Персональный совет")
                Text(vm.advice)
            }
        }

        MainButton("Подработать (+500, стресс +2, -200 расходы)") {
            vm.doAction(500, 0, 2, scenario)
        }

        MainButton("Учёба (+2 знания, -200 расходы)") {
            vm.doAction(0, 2, 0, scenario)
        }

        MainButton("Покупка (-300, удовольствие)") {
            vm.doAction(-300, 0, -1, scenario)
        }

        MainButton("Отдых (-150, стресс -3)") {
            vm.doAction(-150, 0, -3, scenario)
        }

        MainButton("📚 Обучение") {
            val lessons = LessonProvider.getLessons(scenario)
            vm.currentLesson = lessons.random()
        }

        MainButton(
            text = "💾 Сохранить прогресс",
            highlighted = true
        ) {
            onSave()
        }

        MainButton("Справка") {
            showHelp = true
        }

        MainButton("Начать заново") {
            onRestart()
        }

        MainButton("Назад") {
            onBack()
        }

        if (showHelp) {
            AlertDialog(
                onDismissRequest = { showHelp = false },
                confirmButton = {
                    TextButton(onClick = { showHelp = false }) {
                        Text("Понятно")
                    }
                },
                title = {
                    Text("📘 Правила игры")
                },
                text = {
                    Column {

                        Text("🎯 Цель:")
                        Text("Достигнуть цели сценария (накопить деньги / повысить знания и т.д.)")

                        Spacer(Modifier.height(10.dp))

                        Text("💰 Деньги:")
                        Text("Тратятся на действия. Если деньги закончатся — поражение.")

                        Spacer(Modifier.height(10.dp))

                        Text("📚 Знания:")
                        Text("Помогают проходить сценарии и избегать ошибок.")

                        Spacer(Modifier.height(10.dp))

                        Text("😰 Стресс:")
                        Text("Если станет слишком высоким — вы проиграете.")

                        Spacer(Modifier.height(10.dp))

                        Text("⚡ Действия:")
                        Text("Каждое действие тратит ресурсы. Нужно планировать.")

                        Spacer(Modifier.height(10.dp))

                        Text("🎲 События:")
                        Text("Случайные ситуации могут повлиять на ваш бюджет.")

                        Spacer(Modifier.height(10.dp))

                        Text("💡 Совет:")
                        Text("Следите за балансом, не перегружайтесь и развивайте знания.")
                    }
                }
            )
        }

        if (lesson != null) {
            AlertDialog(
                onDismissRequest = { vm.currentLesson = null },
                confirmButton = {
                    TextButton(onClick = { vm.currentLesson = null }) {
                        Text("Понятно")
                    }
                },
                title = { Text("📚 ${lesson.title}") },
                text = {
                    Text(lesson.content)
                }
            )
        }
    }
}