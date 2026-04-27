package com.example.stud_fin_literacy.ui.navigation

import com.example.stud_fin_literacy.model.ScenarioType

sealed class GameScreenState {

    object Start : GameScreenState()

    object Login : GameScreenState()

    object Register : GameScreenState()

    data class Menu(
        val user: String,
        val isGuest: Boolean = false
    ) : GameScreenState()

    data class Scenario(
        val user: String,
        val isGuest: Boolean = false
    ) : GameScreenState()

    data class Game(
        val user: String,
        val scenario: ScenarioType,
        val isGuest: Boolean = false
    ) : GameScreenState()

    object Test : GameScreenState()

    data class TestResult(
        val user: String,
        val score: Int,
        val isGuest: Boolean = false
    ) : GameScreenState()

    data class ScenarioResult(
        val user: String,
        val scenarioTitle: String,
        val win: Boolean,
        val score: Int,
        val isGuest: Boolean = false
    ) : GameScreenState()

    data class Progress(
        val user: String,
        val isGuest: Boolean = false
    ) : GameScreenState()
}