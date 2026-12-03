package com.imgn8.launcher

import android.content.ActivityNotFoundException
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.lifecycleScope
import com.imgn8.launcher.data.LauncherPreferences
import com.imgn8.launcher.data.PreferencesRepository
import com.imgn8.launcher.ui.main.LauncherScreen
import com.imgn8.launcher.ui.theme.IMGN8Theme
import java.util.Locale
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
  private var apps by mutableStateOf(emptyList<LaunchableApp>())
  private var preferences by mutableStateOf(LauncherPreferences())
  private lateinit var preferencesRepository: PreferencesRepository

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    preferencesRepository = PreferencesRepository(this)

    enableEdgeToEdge()
    setContent {
      IMGN8Theme(
        darkTheme = preferences.themeMode.asDarkTheme(),
        dynamicColor = true,
      ) {
        LauncherScreen(
          apps = apps,
          onLaunchApp = ::launchApp,
          themeMode = preferences.themeMode,
          onThemeModeChange = ::updateThemeMode,
        )
      }
    }

    lifecycleScope.launch {
      preferencesRepository.launcherPreferences.collect { prefs ->
        preferences = prefs
      }
    }
  }

  override fun onResume() {
    super.onResume()
    apps = loadLauncherApps()
  }

  @Suppress("DEPRECATION")
  private fun loadLauncherApps(): List<LaunchableApp> {
    val intent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
    val activities =
      if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        packageManager.queryIntentActivities(
          intent,
          PackageManager.ResolveInfoFlags.of(0L),
        )
      } else {
        packageManager.queryIntentActivities(intent, 0)
      }

    return activities
      .mapNotNull { resolveInfo ->
        val activityInfo = resolveInfo.activityInfo ?: return@mapNotNull null
        val label =
          resolveInfo.loadLabel(packageManager).toString().takeIf(String::isNotBlank)
            ?: return@mapNotNull null
        LaunchableApp(label, activityInfo.packageName, activityInfo.name)
      }
      .distinctBy { it.packageName to it.activityName }
      .sortedBy { it.label.lowercase(Locale.ROOT) }
  }

  private fun launchApp(app: LaunchableApp) {
    val intent =
      Intent(Intent.ACTION_MAIN)
        .addCategory(Intent.CATEGORY_LAUNCHER)
        .setClassName(app.packageName, app.activityName)

    try {
      startActivity(intent)
    } catch (_: ActivityNotFoundException) {
      Toast.makeText(this, getString(R.string.app_launch_unavailable, app.label), Toast.LENGTH_SHORT)
        .show()
    } catch (_: SecurityException) {
      Toast.makeText(this, getString(R.string.app_launch_blocked, app.label), Toast.LENGTH_SHORT)
        .show()
    }
  }

  private fun updateThemeMode(mode: com.imgn8.launcher.data.ThemeMode) {
    lifecycleScope.launch {
      preferencesRepository.updateThemeMode(mode)
    }
  }
}

private fun com.imgn8.launcher.data.ThemeMode.asDarkTheme(): Boolean =
  when (this) {
    com.imgn8.launcher.data.ThemeMode.LIGHT -> false
    com.imgn8.launcher.data.ThemeMode.DARK -> true
    com.imgn8.launcher.data.ThemeMode.SYSTEM ->
      androidx.compose.foundation.isSystemInDarkTheme()
  }

