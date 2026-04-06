package com.example.stud_fin_literacy.data

import com.example.stud_fin_literacy.model.GameEvent
import com.example.stud_fin_literacy.model.GameOption

object EventProvider {

    fun randomEvent(): GameEvent {

        val events = listOf(

            GameEvent(
                text = "Друг предлагает вложиться в криптовалюту",
                options = listOf(
                    GameOption(
                        title = "Инвестировать 500₽",
                        moneyChange = -500,
                        knowledgeChange = 1
                    ),
                    GameOption(
                        title = "Отказаться",
                        knowledgeChange = 1
                    )
                )
            ),

            GameEvent(
                text = "В магазине скидка 70% на наушники",
                options = listOf(
                    GameOption(
                        title = "Купить",
                        moneyChange = -1500
                    ),
                    GameOption(
                        title = "Не покупать",
                        knowledgeChange = 1
                    )
                )
            ),

            GameEvent(
                text = "Вам предлагают подработку",
                options = listOf(
                    GameOption(
                        title = "Согласиться",
                        moneyChange = 1000,
                        stressChange = 1
                    ),
                    GameOption(
                        title = "Отказаться"
                    )
                )
            )
        )

        return events.random()
    }
}