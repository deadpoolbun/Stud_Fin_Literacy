package com.example.stud_fin_literacy.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.stud_fin_literacy.database.dao.ScenarioProgressDao
import com.example.stud_fin_literacy.database.dao.ScenarioResultDao
import com.example.stud_fin_literacy.database.dao.TestResultDao
import com.example.stud_fin_literacy.database.dao.UserDao
import com.example.stud_fin_literacy.database.entities.ScenarioProgressEntity
import com.example.stud_fin_literacy.database.entities.ScenarioResultEntity
import com.example.stud_fin_literacy.database.entities.TestResultEntity
import com.example.stud_fin_literacy.database.entities.UserEntity

@Database(
    entities = [
        UserEntity::class,
        ScenarioProgressEntity::class,
        ScenarioResultEntity::class,
        TestResultEntity::class
    ],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun scenarioProgressDao(): ScenarioProgressDao
    abstract fun scenarioResultDao(): ScenarioResultDao
    abstract fun testResultDao(): TestResultDao

    companion object {

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val db = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "student_finance_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = db
                db
            }
        }
    }
}