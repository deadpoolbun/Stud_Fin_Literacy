package com.example.stud_fin_literacy.data

import com.example.stud_fin_literacy.model.Lesson
import com.example.stud_fin_literacy.model.ScenarioType

object LessonProvider {

    fun getLessons(scenario: ScenarioType): List<Lesson> {
        return when (scenario) {

            ScenarioType.BUDGET -> listOf(
                Lesson(
                    "Что такое бюджет",
                    "Бюджет — это план доходов и расходов. Важно учитывать все траты."
                ),
                Lesson(
                    "Контроль расходов",
                    "Фиксируйте расходы, чтобы понимать, куда уходят деньги."
                ),
                Lesson(
                    "Финансовая подушка",
                    "Рекомендуется иметь запас средств на 3–6 месяцев жизни."
                )
            )

            ScenarioType.SECURITY -> listOf(
                Lesson(
                    "Мошенники",
                    "Банк никогда не просит код из SMS или пароль."
                ),
                Lesson(
                    "Фишинг",
                    "Не переходите по подозрительным ссылкам."
                ),
                Lesson(
                    "Защита данных",
                    "Используйте сложные пароли и не передавайте их."
                )
            )

            ScenarioType.SAVINGS -> listOf(
                Lesson(
                    "Накопления",
                    "Откладывайте минимум 10% дохода."
                ),
                Lesson(
                    "Цели",
                    "Ставьте конкретные финансовые цели."
                ),
                Lesson(
                    "Инфляция",
                    "Деньги со временем теряют ценность."
                )
            )
        }
    }
}