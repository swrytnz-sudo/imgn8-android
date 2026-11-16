package com.imgn8.launcher.ui.main

import com.imgn8.launcher.LaunchableApp
import org.junit.Assert.assertEquals
import org.junit.Test

class AppSearchTest {
  private val apps =
    listOf(
      LaunchableApp("Camera", "com.example.camera", "CameraActivity"),
      LaunchableApp("Calendar", "com.example.calendar", "CalendarActivity"),
      LaunchableApp("Settings", "com.example.settings", "SettingsActivity"),
    )

  @Test
  fun emptyQueryReturnsAllApps() {
    assertEquals(apps, filterApps(apps, "  "))
  }

  @Test
  fun queryIsTrimmedAndCaseInsensitive() {
    assertEquals(listOf(apps[0]), filterApps(apps, "  cAm  "))
  }
}
