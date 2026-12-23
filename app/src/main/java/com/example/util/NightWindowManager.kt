package com.example.util

import android.content.Context
import java.util.Calendar

/**
 * Allows YouTube and Telegram only from 10 PM to midnight, every day.
 * Independent of study sessions, nuclear lock and study-to-unlock rules.
 */
object NightWindowManager {
    const val START_HOUR = 22
    const val END_HOUR = 24

    private const val PREFS_NAME = "night_window_prefs"
    private const val KEY_ENABLED = "enabled"

    val PACKAGES = setOf(
        "com.google.android.youtube",
        "org.telegram.messenger",
        "org.telegram.messenger.web", // APK from telegram.org
        "org.thunderdog.challegram" // Telegram X
    )

    fun isOpenAt(hourOfDay: Int): Boolean = hourOfDay in START_HOUR until END_HOUR

    fun isBlockedAt(packageName: String, hourOfDay: Int, enabled: Boolean): Boolean =
        enabled && packageName in PACKAGES && !isOpenAt(hourOfDay)

    fun isOpenNow(): Boolean = isOpenAt(currentHour())

    fun isBlockedNow(context: Context, packageName: String): Boolean =
        isBlockedAt(packageName, currentHour(), isEnabled(context))

    fun isEnabled(context: Context): Boolean =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).getBoolean(KEY_ENABLED, true)

    /** Turning the limit off is only accepted while the window is open. Returns whether it was applied. */
    fun setEnabled(context: Context, enabled: Boolean): Boolean {
        if (!enabled && !isOpenNow()) return false
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit().putBoolean(KEY_ENABLED, enabled).apply()
        return true
    }

    private fun currentHour(): Int = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
}