package com.imgn8.launcher.data

import org.junit.Assert.assertEquals
import org.junit.Test

class LauncherPreferencesTest {
  @Test
  fun defaultThemeModeIsSystem() {
    val prefs = LauncherPreferences()
    assertEquals(ThemeMode.SYSTEM, prefs.themeMode)
  }

  @Test
  fun launcherPreferencesCanBeCreatedWithCustomThemeMode() {
    val prefs = LauncherPreferences(themeMode = ThemeMode.DARK)
    assertEquals(ThemeMode.DARK, prefs.themeMode)
  }
}
