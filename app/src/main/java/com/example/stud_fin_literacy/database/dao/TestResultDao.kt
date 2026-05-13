package com.example.stud_fin_literacy.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.stud_fin_literacy.database.entities.TestResultEntity

@Dao
interface TestResultDao {

    @Insert
    suspend fun insert(result: TestResultEntity)

    @Query(
        """
        SELECT * FROM test_results 
        WHERE userLogin = :userLogin 
        ORDER BY completedAt DESC 
        LIMIT 1
        """
    )
    suspend fun getLast(userLogin: String): TestResultEntity?
}