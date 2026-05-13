package com.example.stud_fin_literacy.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.stud_fin_literacy.database.entities.ScenarioProgressEntity

@Dao
interface ScenarioProgressDao {

    @Upsert
    suspend fun save(progress: ScenarioProgressEntity)

    @Query(
        """
        SELECT * FROM scenario_progress 
        WHERE userLogin = :userLogin AND scenarioName = :scenarioName 
        LIMIT 1
        """
    )
    suspend fun load(
        userLogin: String,
        scenarioName: String
    ): ScenarioProgressEntity?

    @Query(
        """
        DELETE FROM scenario_progress 
        WHERE userLogin = :userLogin AND scenarioName = :scenarioName
        """
    )
    suspend fun clear(
        userLogin: String,
        scenarioName: String
    )
}