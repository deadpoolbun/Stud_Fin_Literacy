package com.example.stud_fin_literacy.game

import com.example.stud_fin_literacy.model.StudentState

class AdviceGenerator {

    fun generate(state: StudentState): String {
        return when {
            state.money < 500 ->
                "⚠️ Осторожно: деньги заканчиваются. Лучше выбрать подработку или отказаться от трат."

            state.money < 1000 ->
                "Совет: баланс низкий. Сократите необязательные расходы и избегайте крупных покупок."

            state.stress >= 6 ->
                "Совет: стресс высокий. Чередуйте подработку с отдыхом, иначе решения станут рискованнее."

            state.knowledge < 4 ->
                "Совет: пройдите тест или выбирайте действия, связанные с обучением финансовой грамотности."

            else ->
                "Совет: стратегия стабильная. Продолжайте контролировать расходы и повышать знания."
        }
    }
}