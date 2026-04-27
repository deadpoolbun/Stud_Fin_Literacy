package com.example.stud_fin_literacy.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import com.example.stud_fin_literacy.data.UserProgressSummary
import com.example.stud_fin_literacy.data.UserResultStorage
import com.example.stud_fin_literacy.ui.components.MainButton
import com.example.stud_fin_literacy.ui.components.ScreenContainer
import kotlinx.coroutines.launch

@Composable
fun ProgressScreen(
    userName: String,
    storage: UserResultStorage,
    onBack: () -> Unit
) {
    val scope = rememberCoroutineScope()

    var summary by remember {
        mutableStateOf<UserProgressSummary?>(null)
    }

    LaunchedEffect(Unit) {
        summary = storage.loadSummary()
    }

    ScreenContainer {
        Text(
            text = "Мой прогресс",
            style = MaterialTheme.typography.headlineSmall
        )

        Text("Пользователь: $userName")

        val data = summary

        if (data == null) {
            Text("Загрузка данных...")
        } else {
            Text("Последний тест: ${data.lastTestLevel}")

            if (data.lastTestScore != null) {
                Text("Баллы за тест: ${data.lastTestScore}")
            }

            Text("Последний сценарий: ${data.lastScenario}")

            val resultText = when (data.lastScenarioWin) {
                true -> "Сценарий завершён успешно"
                false -> "Сценарий провален"
                null -> "Нет результата сценария"
            }

            Text("Результат сценария: $resultText")
            Text("Всего сценариев пройдено: ${data.totalScenarioCount}")

            val advice = when {
                data.lastTestScore == null ->
                    "Рекомендация: пройдите тест для первичной оценки знаний."

                data.lastTestScore <= 1 ->
                    "Рекомендация: начните со сценария «Личный бюджет» и повторите базовые понятия."

                data.lastScenarioWin == false ->
                    "Рекомендация: повторите сценарий и обращайте внимание на пояснения после решений."

                else ->
                    "Рекомендация: продолжайте проходить сценарии для закрепления навыков."
            }

            Text("Персональная рекомендация:")
            Text(advice)
        }

        MainButton("Очистить результаты", highlighted = true) {
            scope.launch {
                storage.clear()
                summary = storage.loadSummary()
            }
        }

        MainButton("Назад") {
            onBack()
        }
    }
}