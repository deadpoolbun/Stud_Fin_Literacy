package com.example.stud_fin_literacy.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.stud_fin_literacy.data.TestRepository
import com.example.stud_fin_literacy.model.TestQuestion

class TestViewModel : ViewModel() {

    val questions: List<TestQuestion> = TestRepository.questions()

    var currentIndex by mutableIntStateOf(0)
        private set

    var score by mutableIntStateOf(0)
        private set

    var finished by mutableStateOf(false)
        private set

    val currentQuestion: TestQuestion?
        get() = if (currentIndex in questions.indices) questions[currentIndex] else null

    fun answer(answerIndex: Int) {
        val question = currentQuestion ?: return

        if (answerIndex == question.correctIndex) {
            score += 1
        }

        if (currentIndex < questions.lastIndex) {
            currentIndex++
        } else {
            finished = true
        }
    }

    fun reset() {
        currentIndex = 0
        score = 0
        finished = false
    }
}