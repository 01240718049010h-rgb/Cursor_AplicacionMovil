package com.example.focusflowproductivitybycareer.data.local

import android.content.Context
import java.time.LocalDate

class FocusFlowPreferences(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    var isOnboardingComplete: Boolean
        get() = prefs.getBoolean(KEY_ONBOARDING, false)
        set(value) = prefs.edit().putBoolean(KEY_ONBOARDING, value).apply()

    var selectedCareerId: String?
        get() = prefs.getString(KEY_CAREER, null)
        set(value) = prefs.edit().putString(KEY_CAREER, value).apply()

    var focusMinutesToday: Int
        get() {
            ensureToday()
            return prefs.getInt(KEY_FOCUS_MINUTES, 0)
        }
        private set(value) = prefs.edit().putInt(KEY_FOCUS_MINUTES, value).apply()

    var tasksCompletedToday: Int
        get() {
            ensureToday()
            return prefs.getInt(KEY_TASKS_COMPLETED, 0)
        }
        private set(value) = prefs.edit().putInt(KEY_TASKS_COMPLETED, value).apply()

    fun getWeeklyFocusMinutes(): List<Int> {
        ensureToday()
        return (0..6).map { dayIndex ->
            prefs.getInt("$KEY_WEEKLY_PREFIX$dayIndex", 0)
        }
    }

    fun addFocusMinutes(minutes: Int) {
        ensureToday()
        focusMinutesToday = focusMinutesToday + minutes
        val dayIndex = LocalDate.now().dayOfWeek.value % 7
        val current = prefs.getInt("$KEY_WEEKLY_PREFIX$dayIndex", 0)
        prefs.edit().putInt("$KEY_WEEKLY_PREFIX$dayIndex", current + minutes).apply()
    }

    fun incrementTasksCompletedToday() {
        ensureToday()
        tasksCompletedToday = tasksCompletedToday + 1
    }

    fun getProductivityScore(completedTasks: Int, totalTasks: Int): Int {
        val taskScore = if (totalTasks == 0) 0 else (completedTasks * 100) / totalTasks
        val focusScore = (focusMinutesToday.coerceAtMost(120) * 100) / 120
        return ((taskScore * 0.6) + (focusScore * 0.4)).toInt().coerceIn(0, 100)
    }

    private fun ensureToday() {
        val today = LocalDate.now().toString()
        val savedDate = prefs.getString(KEY_STATS_DATE, null)
        if (savedDate != today) {
            prefs.edit()
                .putString(KEY_STATS_DATE, today)
                .putInt(KEY_FOCUS_MINUTES, 0)
                .putInt(KEY_TASKS_COMPLETED, 0)
                .apply()
        }
    }

    companion object {
        private const val PREFS_NAME = "focusflow_prefs"
        private const val KEY_ONBOARDING = "onboarding_complete"
        private const val KEY_CAREER = "selected_career"
        private const val KEY_FOCUS_MINUTES = "focus_minutes_today"
        private const val KEY_TASKS_COMPLETED = "tasks_completed_today"
        private const val KEY_STATS_DATE = "stats_date"
        private const val KEY_WEEKLY_PREFIX = "weekly_focus_"
    }
}
