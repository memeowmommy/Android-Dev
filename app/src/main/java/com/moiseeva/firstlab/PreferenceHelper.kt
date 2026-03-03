package com.moiseeva.firstlab

import android.content.Context

object PreferenceHelper {
    private const val PREFS_NAME = "user_data"
    private const val KEY_LOGIN = "login"
    private const val KEY_PASS = "password"
    private const val KEY_AUTO_LOGIN = "auto_login"

    private fun getPrefs(context: Context) =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun saveUser(context: Context, login: String, pass: String, autoLogin: Boolean) {
        getPrefs(context).edit().apply {
            putString(KEY_LOGIN, login)
            putString(KEY_PASS, pass)
            putBoolean(KEY_AUTO_LOGIN, autoLogin)
            apply()
        }
    }

    fun getUser(context: Context): Triple<String?, String?, Boolean> {
        val prefs = getPrefs(context)
        return Triple(
            prefs.getString(KEY_LOGIN, null),
            prefs.getString(KEY_PASS, null),
            prefs.getBoolean(KEY_AUTO_LOGIN, false)
        )
    }

    fun updateAutoLogin(context: Context, autoLogin: Boolean) {
        getPrefs(context).edit().putBoolean(KEY_AUTO_LOGIN, autoLogin).apply()
    }
}