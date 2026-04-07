package com.example.stud_fin_literacy.data

import com.example.stud_fin_literacy.model.TestQuestion

object TestRepository {

    fun questions(): List<TestQuestion> {
        return listOf(
            TestQuestion(
                question = "Что такое финансовая подушка?",
                answers = listOf(
                    "Резерв денег на непредвиденные расходы",
                    "Любая зарплатная карта",
                    "Потребительский кредит"
                ),
                correctIndex = 0
            ),
            TestQuestion(
                question = "Что нельзя сообщать по телефону неизвестным лицам?",
                answers = listOf(
                    "Имя",
                    "Код из SMS от банка",
                    "Номер группы"
                ),
                correctIndex = 1
            ),
            TestQuestion(
                question = "Что полезнее для управления личным бюджетом?",
                answers = listOf(
                    "Записывать доходы и расходы",
                    "Покупать всё по акции",
                    "Тратить всё сразу после получения"
                ),
                correctIndex = 0
            )
        )
    }
}