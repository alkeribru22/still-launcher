package com.focus.launcher.data

import org.json.JSONObject
import org.junit.Assert.*
import org.junit.Test

class CustomizeTest {
    @Test fun legacyPreferencesKeepDrawerAndCorners() {
        val s = Settings.fromJson(JSONObject().put("leftShortcut", "my.app"))
        assertTrue(s.swipeDrawer && s.drawerHint)
        assertFalse(s.swipeUnpin)
        assertEquals("my.app", s.leftShortcut)
        assertEquals("", s.centerShortcut)
    }

    @Test fun positionsAndGesturesPersist() {
        val s = Settings(swipeDrawer = false, drawerHint = false, swipeUnpin = true,
            leftShortcut = SHORTCUT_NOTE, centerShortcut = SHORTCUT_APPS,
            rightShortcut = "", hideStatusBar = true)
        assertEquals(s, Settings.fromJson(s.toJson()))
    }

    @Test fun drawerRemainsReachable() {
        val s = Settings(swipeDrawer = false, swipeUpSearch = false)
        assertTrue(s.needsDrawerButton())
        assertFalse(s.copy(leftShortcut = SHORTCUT_APPS).needsDrawerButton())
        assertFalse(s.copy(centerShortcut = SHORTCUT_APPS).needsDrawerButton())
        assertFalse(s.copy(rightShortcut = SHORTCUT_APPS).needsDrawerButton())
        assertTrue(s.copy(rightShortcut = SHORTCUT_APPS, showShortcuts = false).needsDrawerButton())
    }
}
