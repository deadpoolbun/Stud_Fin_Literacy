package com.example.stud_fin_literacy.data

object UserPreferences {

    private var userName: String? = null

    fun saveName(name: String) {
        userName = name
    }

    fun getName(): String? {
        return userName
    }
}