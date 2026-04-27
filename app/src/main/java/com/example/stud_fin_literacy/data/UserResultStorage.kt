package com.example.stud_fin_literacy.data

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first

private val Context.resultDataStore by preferencesDataStore("user_results")

class UserResultStorage(private val context: Context) {

    private val lastTestScoreKey = intPreferencesKey("last_test_score")
    private val lastTestLevelKey = stringPreferencesKey("last_test_level")
    private val lastScenarioKey = stringPreferencesKey("last_scenario")
    private val lastScenarioWinKey = booleanPreferencesKey("last_scenario_win")
    private val totalScenarioCountKey = intPreferencesKey("total_scenario_count")

    suspend fun saveTestResult(score: Int) {
        val level = when {
            score <= 1 -> "Начальный уровень"
            score == 2 -> "Средний уровень"
            else -> "Хороший уровень"
        }

        context.resultDataStore.edit { prefs ->
            prefs[lastTestScoreKey] = score
            prefs[lastTestLevelKey] = level
        }
    }

    suspend fun saveScenarioResult(
        scenarioTitle: String,
        win: Boolean
    ) {
        context.resultDataStore.edit { prefs ->
            prefs[lastScenarioKey] = scenarioTitle
            prefs[lastScenarioWinKey] = win
            prefs[totalScenarioCountKey] =
                (prefs[totalScenarioCountKey] ?: 0) + 1
        }
    }

    suspend fun loadSummary(): UserProgressSummary {
        val prefs = context.resultDataStore.data.first()

        return UserProgressSummary(
            lastTestScore = prefs[lastTestScoreKey],
            lastTestLevel = prefs[lastTestLevelKey] ?: "Тест ещё не пройден",
            lastScenario = prefs[lastScenarioKey] ?: "Сценарий ещё не проходился",
            lastScenarioWin = prefs[lastScenarioWinKey],
            totalScenarioCount = prefs[totalScenarioCountKey] ?: 0
        )
    }

    suspend fun clear() {
        context.resultDataStore.edit { it.clear() }
    }
}

data class UserProgressSummary(
    val lastTestScore: Int?,
    val lastTestLevel: String,
    val lastScenario: String,
    val lastScenarioWin: Boolean?,
    val totalScenarioCount: Int
)