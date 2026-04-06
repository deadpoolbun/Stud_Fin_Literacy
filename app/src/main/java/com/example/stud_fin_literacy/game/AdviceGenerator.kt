package com.example.stud_fin_literacy.game

import com.example.stud_fin_literacy.model.StudentState

class AdviceGenerator {

    fun generate(state: StudentState): String {

        return when {

            state.money < 1000 ->
                "Ваш баланс низкий. Постарайтесь сократить расходы."

            state.stress > 5 ->
                "Вы слишком перегружены. Попробуйте снизить нагрузку."

            state.knowledge < 3 ->
                "Рекомендуется больше изучать финансовую грамотность."

            else ->
                "Ваше финансовое состояние стабильно."
        }
    }
}