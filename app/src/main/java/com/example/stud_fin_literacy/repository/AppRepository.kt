package com.example.stud_fin_literacy.repository

import com.example.stud_fin_literacy.database.AppDatabase
import com.example.stud_fin_literacy.database.entities.ScenarioProgressEntity
import com.example.stud_fin_literacy.database.entities.ScenarioResultEntity
import com.example.stud_fin_literacy.database.entities.TestResultEntity
import com.example.stud_fin_literacy.database.entities.UserEntity
import com.example.stud_fin_literacy.model.ScenarioType
import com.example.stud_fin_literacy.model.StudentState

class AppRepository(
    private val db: AppDatabase
) {

    suspend fun register(
        name: String,
        login: String,
        password: String
    ): Boolean {
        val existing = db.userDao().findByLogin(login)

        if (existing != null) return false

        db.userDao().register(
            UserEntity(
                login = login,
                name = name,
                password = password
            )
        )

        return true
    }

    suspend fun login(
        login: String,
        password: String
    ): UserEntity? {
        return db.userDao().login(login, password)
    }

    suspend fun saveScenarioProgress(
        userLogin: String,
        scenario: ScenarioType,
        state: StudentState,
        progress: Float,
        finished: Boolean,
        win: Boolean
    ) {
        db.scenarioProgressDao().save(
            ScenarioProgressEntity(
                userLogin = userLogin,
                scenarioName = scenario.name,
                money = state.money,
                knowledge = state.knowledge,
                stress = state.stress,
                day = state.day,
                actionsDone = state.actionsDone,
                progress = progress,
                finished = finished,
                win = win
            )
        )
    }

    suspend fun loadScenarioProgress(
        userLogin: String,
        scenario: ScenarioType
    ): ScenarioProgressEntity? {
        return db.scenarioProgressDao().load(
            userLogin = userLogin,
            scenarioName = scenario.name
        )
    }

    suspend fun clearScenarioProgress(
        userLogin: String,
        scenario: ScenarioType
    ) {
        db.scenarioProgressDao().clear(
            userLogin = userLogin,
            scenarioName = scenario.name
        )
    }

    suspend fun saveScenarioResult(
        userLogin: String,
        scenarioTitle: String,
        win: Boolean,
        score: Int,
        quality: String
    ) {
        db.scenarioResultDao().insert(
            ScenarioResultEntity(
                userLogin = userLogin,
                scenarioTitle = scenarioTitle,
                win = win,
                score = score,
                quality = quality
            )
        )
    }

    suspend fun saveTestResult(
        userLogin: String,
        score: Int,
        level: String
    ) {
        db.testResultDao().insert(
            TestResultEntity(
                userLogin = userLogin,
                score = score,
                level = level
            )
        )
    }

    suspend fun loadProgressSummary(
        userLogin: String
    ): ProgressSummary {
        val lastTest = db.testResultDao().getLast(userLogin)
        val lastScenario = db.scenarioResultDao().getLast(userLogin)
        val totalScenarios = db.scenarioResultDao().countCompleted(userLogin)

        return ProgressSummary(
            lastTestScore = lastTest?.score,
            lastTestLevel = lastTest?.level ?: "Тест ещё не пройден",
            lastScenarioTitle = lastScenario?.scenarioTitle ?: "Сценарий ещё не проходился",
            lastScenarioWin = lastScenario?.win,
            lastScenarioScore = lastScenario?.score,
            lastScenarioQuality = lastScenario?.quality,
            totalScenarioCount = totalScenarios
        )
    }
}

data class ProgressSummary(
    val lastTestScore: Int?,
    val lastTestLevel: String,
    val lastScenarioTitle: String,
    val lastScenarioWin: Boolean?,
    val lastScenarioScore: Int?,
    val lastScenarioQuality: String?,
    val totalScenarioCount: Int
)