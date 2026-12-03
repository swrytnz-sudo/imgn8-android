package com.imgn8.launcher.data

enum class ThemeMode {
  LIGHT,
  DARK,
  SYSTEM,
}

data class LauncherPreferences(
  val themeMode: ThemeMode = ThemeMode.SYSTEM,
)
