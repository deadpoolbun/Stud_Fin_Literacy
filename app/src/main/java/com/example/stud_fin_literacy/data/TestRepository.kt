package com.example.stud_fin_literacy.data

import com.example.stud_fin_literacy.model.TestQuestion

object TestRepository {

    fun questions() = listOf(

        TestQuestion(
            "Что такое финансовая подушка?",
            listOf(
                "Резерв денег",
                "Кредит",
                "Инвестиция"
            ),
            0
        ),

        TestQuestion(
            "Можно ли сообщать CVV код?",
            listOf("Да", "Нет"),
            1
        )
    )
}