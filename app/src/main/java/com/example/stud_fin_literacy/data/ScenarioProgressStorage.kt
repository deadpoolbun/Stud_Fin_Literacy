package com.example.stud_fin_literacy.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.stud_fin_literacy.model.ScenarioType
import com.example.stud_fin_literacy.model.StudentState
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

private val Context.dataStore by preferencesDataStore(name = "scenario_progress")

@Serializable
data class SavedScenarioProgress(
    val user: String,
    val scenario: String,
    val money: Int,
    val knowledge: Int,
    val stress: Int,
    val day: Int,
    val actionsDone: Int,
    val finished: Boolean,
    val win: Boolean,
    val progress: Float
)

class ScenarioProgressStorage(private val context: Context) {

    private val saveKey = stringPreferencesKey("saved_scenario_progress")

    suspend fun save(
        user: String,
        scenario: ScenarioType,
        state: StudentState,
        finished: Boolean,
        win: Boolean,
        progress: Float
    ) {
        val payload = SavedScenarioProgress(
            user = user,
            scenario = scenario.name,
            money = state.money,
            knowledge = state.knowledge,
            stress = state.stress,
            day = state.day,
            actionsDone = state.actionsDone,
            finished = finished,
            win = win,
            progress = progress
        )

        context.dataStore.edit { prefs ->
            prefs[saveKey] = Json.encodeToString(payload)
        }
    }

    suspend fun load(): SavedScenarioProgress? {
        val raw = context.dataStore.data
            .map { it[saveKey] }
            .first()

        return raw?.let {
            Json.decodeFromString<SavedScenarioProgress>(it)
        }
    }

    suspend fun clear() {
        context.dataStore.edit { prefs ->
            prefs.remove(saveKey)
        }
    }
}