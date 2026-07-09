package com.epn.expensetracker.alarm

import android.content.Context
import android.content.SharedPreferences

object ReminderPreferences {

    private const val PREFS_NAME = "medication_prefs"
    private const val KEY_FIRST_TIME = "first_time_setup_done"

    private fun getPrefs(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    fun isFirstTimeSetupDone(context: Context): Boolean {
        return getPrefs(context).getBoolean(KEY_FIRST_TIME, false)
    }

    fun setFirstTimeSetupDone(context: Context) {
        getPrefs(context).edit().putBoolean(KEY_FIRST_TIME, true).apply()
    }
}
