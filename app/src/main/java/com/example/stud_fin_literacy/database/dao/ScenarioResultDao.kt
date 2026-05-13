package com.example.stud_fin_literacy.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.stud_fin_literacy.database.entities.ScenarioResultEntity

@Dao
interface ScenarioResultDao {

    @Insert
    suspend fun insert(result: ScenarioResultEntity)

    @Query(
        """
        SELECT * FROM scenario_results 
        WHERE userLogin = :userLogin 
        ORDER BY completedAt DESC 
        LIMIT 1
        """
    )
    suspend fun getLast(userLogin: String): ScenarioResultEntity?

    @Query(
        """
        SELECT COUNT(*) FROM scenario_results 
        WHERE userLogin = :userLogin
        """
    )
    suspend fun countCompleted(userLogin: String): Int
}