package com.example.stud_fin_literacy.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.stud_fin_literacy.data.EventProvider
import com.example.stud_fin_literacy.model.GameEvent
import com.example.stud_fin_literacy.model.GameOption
import com.example.stud_fin_literacy.model.ScenarioType
import com.example.stud_fin_literacy.model.StudentState
import kotlin.random.Random

class GameViewModel : ViewModel() {

    var state by mutableStateOf(StudentState())
        private set

    var currentEvent by mutableStateOf<GameEvent?>(null)
        private set

    var finished by mutableStateOf(false)
        private set

    var win by mutableStateOf(false)
        private set

    var progress by mutableFloatStateOf(0f)
        private set

    fun doAction(
        moneyDelta: Int,
        knowledgeDelta: Int,
        stressDelta: Int,
        scenario: ScenarioType
    ) {
        if (finished) return

        state = state.copy(
            money = state.money + moneyDelta,
            knowledge = state.knowledge + knowledgeDelta,
            stress = (state.stress + stressDelta).coerceAtLeast(0),
            day = state.day + 1,
            actionsDone = state.actionsDone + 1
        )

        checkGoal(scenario)

        if (!finished) {
            maybeShowEvent()
        }
    }

    fun chooseEventOption(option: GameOption, scenario: ScenarioType) {
        if (finished) return

        state = state.copy(
            money = state.money + option.moneyChange,
            knowledge = state.knowledge + option.knowledgeChange,
            stress = (state.stress + option.stressChange).coerceAtLeast(0),
            day = state.day + 1
        )

        currentEvent = null

        checkGoal(scenario)

        if (!finished) {
            maybeShowEvent()
        }
    }

    fun dismissEvent() {
        currentEvent = null
    }

    private fun maybeShowEvent() {
        val chance = 10
        val roll = Random.nextInt(100)
        currentEvent = if (roll < chance) {
            EventProvider.randomEvent()
        } else {
            null
        }
    }

    private fun checkGoal(scenario: ScenarioType) {
        when (scenario) {
            ScenarioType.BUDGET -> {
                progress = (state.day / 15f).coerceIn(0f, 1f)
                if (state.day >= 15) {
                    finished = true
                    win = state.money >= 2000
                }
            }

            ScenarioType.SECURITY -> {
                progress = (state.knowledge / 10f).coerceIn(0f, 1f)
                if (state.knowledge >= 10) {
                    finished = true
                    win = true
                }
            }

            ScenarioType.SAVINGS -> {
                progress = (state.money / 10000f).coerceIn(0f, 1f)
                if (state.money >= 10000) {
                    finished = true
                    win = true
                }
            }
        }

        if (state.money <= 0) {
            finished = true
            win = false
            progress = 1f
        }
    }

    fun reset() {
        state = StudentState()
        currentEvent = null
        finished = false
        win = false
        progress = 0f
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
}