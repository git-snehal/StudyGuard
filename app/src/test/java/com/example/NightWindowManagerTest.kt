package com.example

import com.example.util.NightWindowManager
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class NightWindowManagerTest {
    private val youtube = "com.google.android.youtube"
    private val telegram = "org.telegram.messenger"

    @Test
    fun opensOnlyFromTenPmToMidnight() {
        assertEquals(listOf(22, 23), (0..23).filter { NightWindowManager.isOpenAt(it) })
    }

    @Test
    fun blocksYouTubeAndTelegramOutsideTheWindow() {
        for (hour in 0..23) {
            val blocked = hour < 22
            assertEquals(blocked, NightWindowManager.isBlockedAt(youtube, hour, enabled = true))
            assertEquals(blocked, NightWindowManager.isBlockedAt(telegram, hour, enabled = true))
        }
    }

    @Test
    fun leavesOtherAppsAndTheDisabledStateAlone() {
        assertFalse(NightWindowManager.isBlockedAt("com.whatsapp", 12, enabled = true))
        assertFalse(NightWindowManager.isBlockedAt(youtube, 12, enabled = false))
        assertTrue(NightWindowManager.isBlockedAt(youtube, 12, enabled = true))
    }
}