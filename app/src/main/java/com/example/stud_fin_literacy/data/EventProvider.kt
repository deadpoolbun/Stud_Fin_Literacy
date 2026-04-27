package com.example.stud_fin_literacy.data

import com.example.stud_fin_literacy.model.*

object EventProvider {

    fun randomEvent(): GameEvent {
        return events.random()
    }

    private val events = listOf(

        GameEvent(
            text = "Вам звонят якобы из банка и просят назвать код из SMS.",
            theory = "Банк никогда не просит код из SMS, CVV и пароль от приложения.",
            options = listOf(
                GameOption(
                    title = "Назвать код",
                    moneyChange = -2500,
                    knowledgeChange = 0,
                    stressChange = 2,
                    feedback = ActionFeedback(
                        title = "Ошибка безопасности",
                        message = "Нельзя сообщать код из SMS. Это типичный признак мошенничества.",
                        isGoodDecision = false
                    )
                ),
                GameOption(
                    title = "Положить трубку и проверить номер банка",
                    moneyChange = 0,
                    knowledgeChange = 2,
                    stressChange = 0,
                    feedback = ActionFeedback(
                        title = "Верное решение",
                        message = "Вы защитили деньги и повысили финансовую безопасность.",
                        isGoodDecision = true
                    )
                )
            )
        ),

        GameEvent(
            text = "В магазине скидка 70% на новый гаджет.",
            theory = "Перед покупкой стоит проверить, входит ли она в бюджет и действительно ли нужна.",
            options = listOf(
                GameOption(
                    title = "Купить сразу",
                    moneyChange = -1800,
                    stressChange = 1,
                    feedback = ActionFeedback(
                        title = "Импульсивная покупка",
                        message = "Покупка без анализа бюджета ухудшает финансовое состояние.",
                        isGoodDecision = false
                    )
                ),
                GameOption(
                    title = "Отложить покупку и проверить бюджет",
                    knowledgeChange = 1,
                    feedback = ActionFeedback(
                        title = "Рациональное решение",
                        message = "Планирование расходов помогает сохранять контроль над бюджетом.",
                        isGoodDecision = true
                    )
                )
            )
        )
    )
}