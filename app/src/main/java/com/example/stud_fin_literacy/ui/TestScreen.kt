package com.example.stud_fin_literacy.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.stud_fin_literacy.ui.components.MainButton
import com.example.stud_fin_literacy.ui.components.ScreenContainer
import com.example.stud_fin_literacy.viewmodel.TestViewModel

@Composable
fun TestScreen(
    onBack: () -> Unit,
    onFinish: (Int) -> Unit,
    vm: TestViewModel = viewModel()
) {
    val question = vm.currentQuestion

    LaunchedEffect(vm.finished) {
        if (vm.finished) {
            onFinish(vm.score)
        }
    }

    ScreenContainer {
        Text(
            text = "Тест по финансовой грамотности",
            style = MaterialTheme.typography.headlineSmall
        )

        Text(
            text = "Вопрос ${vm.currentIndex + 1} из ${vm.questions.size}",
            style = MaterialTheme.typography.titleMedium
        )

        if (question != null) {
            Text(
                text = question.question,
                style = MaterialTheme.typography.bodyLarge
            )

            question.answers.forEachIndexed { index, answer ->
                MainButton(answer) {
                    vm.answer(index)
                }
            }
        } else if (!vm.finished) {
            Text("Вопросы не загружены")
        }

        MainButton("Назад", true) {
            vm.reset()
            onBack()
        }
    }
}