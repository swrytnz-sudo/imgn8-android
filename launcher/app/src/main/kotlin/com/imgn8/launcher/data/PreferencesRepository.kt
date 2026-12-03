package com.imgn8.launcher.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.launcherDataStore by preferencesDataStore(name = "launcher_prefs")

private val THEME_MODE_KEY = stringPreferencesKey("theme_mode")

class PreferencesRepository(private val context: Context) {
  val launcherPreferences: Flow<LauncherPreferences> =
    context.launcherDataStore.data.map { preferences ->
      LauncherPreferences(
        themeMode =
          try {
            ThemeMode.valueOf(preferences[THEME_MODE_KEY] ?: ThemeMode.SYSTEM.name)
          } catch (_: IllegalArgumentException) {
            ThemeMode.SYSTEM
          },
      )
    }

  suspend fun updateThemeMode(mode: ThemeMode) {
    context.launcherDataStore.edit { preferences ->
      preferences[THEME_MODE_KEY] = mode.name
    }
  }
}
