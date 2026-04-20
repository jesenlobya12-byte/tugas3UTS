package com.example.tugas3UTS

import android.content.Context
import android.content.SharedPreferences

class SessionManager(private val context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("user_session", Context.MODE_PRIVATE)

    fun saveUser(username: String, password: String) {
        prefs.edit().apply {
            putString("username", username)
            putString("password", password)
            apply()
        }
    }

    fun login(username: String, password: String): Boolean {
        val savedUser = prefs.getString("username", null)
        val savedPass = prefs.getString("password", null)
        return username == savedUser && password == savedPass
    }

    fun updatePassword(newPassword: String) {
        prefs.edit().putString("password", newPassword).apply()
    }
}