package com.example.stud_fin_literacy.data

import com.example.stud_fin_literacy.model.TestQuestion

object TestRepository {

    fun questions(): List<TestQuestion> = listOf(
        TestQuestion(
            question = "Что такое финансовая подушка?",
            answers = listOf(
                "Резерв денег на непредвиденные расходы",
                "Кредит на покупку техники",
                "Остаток денег после развлечений"
            ),
            correctIndex = 0,
            explanation = "Финансовая подушка — это резерв, который помогает покрыть непредвиденные расходы."
        ),
        TestQuestion(
            question = "Что нельзя сообщать по телефону неизвестным лицам?",
            answers = listOf(
                "Имя",
                "Код из SMS от банка",
                "Город проживания"
            ),
            correctIndex = 1,
            explanation = "Код из SMS подтверждает операции. Его нельзя передавать никому."
        ),
        TestQuestion(
            question = "Что помогает управлять личным бюджетом?",
            answers = listOf(
                "Учёт доходов и расходов",
                "Покупка всех товаров со скидкой",
                "Отказ от любых расходов"
            ),
            correctIndex = 0,
            explanation = "Учёт доходов и расходов помогает понимать, куда уходят деньги."
        )
    )
}