package com.example.stud_fin_literacy.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.example.stud_fin_literacy.data.EventProvider
import com.example.stud_fin_literacy.game.AdviceGenerator
import com.example.stud_fin_literacy.model.*
import kotlin.random.Random
import com.example.stud_fin_literacy.data.LessonProvider
import com.example.stud_fin_literacy.model.Lesson

class GameViewModel : ViewModel() {

    private val advisor = AdviceGenerator()

    var state by mutableStateOf(StudentState())
        private set

    var currentLesson by mutableStateOf<Lesson?>(null)

    private var lessonIndex = 0

    var currentEvent by mutableStateOf<GameEvent?>(null)
        private set

    var lastFeedback by mutableStateOf<ActionFeedback?>(null)
        private set

    var advice by mutableStateOf("Начните сценарий и принимайте финансовые решения.")
        private set

    var progress by mutableFloatStateOf(0f)
        private set

    var finished by mutableStateOf(false)
        private set

    var win by mutableStateOf(false)
        private set

    fun doAction(
        moneyDelta: Int,
        knowledgeDelta: Int,
        stressDelta: Int,
        scenario: ScenarioType
    ) {

        if (finished) return

        // 💰 базовые расходы за день
        val dailyExpense = 200

        val newMoney = state.money + moneyDelta - dailyExpense

        // ❌ если не хватает денег — действие запрещаем
        if (newMoney < 0) {
            lastFeedback = ActionFeedback(
                title = "Недостаточно средств",
                message = "У вас не хватает денег на это действие. Попробуйте заработать или сократить расходы.",
                isGoodDecision = false
            )
            return
        }

        state = state.copy(
            money = newMoney,
            knowledge = state.knowledge + knowledgeDelta,
            stress = (state.stress + stressDelta).coerceAtLeast(0),
            day = state.day + 1,
            actionsDone = state.actionsDone + 1
        )

        advice = advisor.generate(state)
        checkGoal(scenario)

        if (!finished && (0..100).random() < 20) {
            currentEvent = EventProvider.randomEvent()
        }
        val lessons = LessonProvider.getLessons(scenario)

        // каждые 3 действия показываем лекцию
        if (state.actionsDone % 3 == 0 && lessonIndex < lessons.size) {
            currentLesson = lessons[lessonIndex]
            lessonIndex++
        }
    }

    fun chooseEventOption(option: GameOption, scenario: ScenarioType) {
        if (finished) return

        state = state.copy(
            money = state.money + option.moneyChange,
            knowledge = state.knowledge + option.knowledgeChange,
            stress = (state.stress + option.stressChange).coerceAtLeast(0),
            day = state.day + 1,
            actionsDone = state.actionsDone + 1
        )

        lastFeedback = option.feedback
        currentEvent = null
        advice = advisor.generate(state)

        checkGoal(scenario)

        if (!finished && Random.nextInt(100) < 20) {
            currentEvent = EventProvider.randomEvent()
        }
    }

    private fun checkGoal(scenario: ScenarioType) {

        // ❌ 1. Банкротство
        if (state.money <= 0) {
            finished = true
            win = false
            progress = 1f

            lastFeedback = ActionFeedback(
                title = "Банкротство",
                message = "Вы потратили все деньги. Следите за расходами и планируйте бюджет.",
                isGoodDecision = false
            )
            return
        }

        // ❌ 2. Перегрузка
        if (state.stress >= 10) {
            finished = true
            win = false
            progress = 1f

            lastFeedback = ActionFeedback(
                title = "Выгорание",
                message = "Вы слишком перегружены. Нужно было отдыхать и балансировать нагрузку.",
                isGoodDecision = false
            )
            return
        }

        when (scenario) {

            // 💰 Сценарий бюджета
            ScenarioType.BUDGET -> {

                progress = (state.day / 15f).coerceIn(0f, 1f)

                // ❌ 3. Не успел
                if (state.day >= 15 && state.money < 2000) {
                    finished = true
                    win = false

                    lastFeedback = ActionFeedback(
                        title = "Цель не достигнута",
                        message = "Вы не смогли накопить нужную сумму за отведённое время.",
                        isGoodDecision = false
                    )
                }

                // ✅ Победа
                if (state.day >= 15 && state.money >= 2000) {
                    finished = true
                    win = true
                }
            }

            // 🔐 Безопасность
            ScenarioType.SECURITY -> {

                progress = (state.knowledge / 10f).coerceIn(0f, 1f)

                // ❌ 4. Низкие знания
                if (state.day >= 10 && state.knowledge < 5) {
                    finished = true
                    win = false

                    lastFeedback = ActionFeedback(
                        title = "Недостаточные знания",
                        message = "Вы не освоили основы финансовой безопасности.",
                        isGoodDecision = false
                    )
                }

                if (state.knowledge >= 10) {
                    finished = true
                    win = true
                }
            }

            // 💰 Накопления
            ScenarioType.SAVINGS -> {

                progress = (state.money / 10000f).coerceIn(0f, 1f)

                // ❌ провал по времени
                if (state.day >= 20 && state.money < 10000) {
                    finished = true
                    win = false

                    lastFeedback = ActionFeedback(
                        title = "Не удалось накопить",
                        message = "Вы не достигли цели накоплений.",
                        isGoodDecision = false
                    )
                }

                if (state.money >= 10000) {
                    finished = true
                    win = true
                }
            }
        }
    }

    fun reset() {
        state = StudentState()
        currentEvent = null
        lastFeedback = null
        advice = "Начните сценарий и принимайте финансовые решения."
        progress = 0f
        finished = false
        win = false
    }

    fun restoreScenario(
        restoredState: StudentState,
        restoredFinished: Boolean,
        restoredWin: Boolean,
        restoredProgress: Float
    ) {
        state = restoredState
        finished = restoredFinished
        win = restoredWin
        progress = restoredProgress
        currentEvent = null
    }

    fun calculateScore(): Int {
        return state.money / 100 + state.knowledge * 10 - state.stress * 5
    }

    fun getQuality(score: Int): String {
        return when {
            score < 50 -> "Низкий уровень"
            score < 100 -> "Средний уровень"
            else -> "Высокий уровень"
        }
    }
}