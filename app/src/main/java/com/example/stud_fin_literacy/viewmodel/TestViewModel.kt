package com.example.stud_fin_literacy.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.example.stud_fin_literacy.data.TestRepository

class TestViewModel : ViewModel() {

    val questions = TestRepository.questions()

    var index by mutableStateOf(0)
    var score by mutableStateOf(0)

    fun answer(i: Int) {

        if (questions[index].correctIndex == i)
            score += 50

        index++
    }
}