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
import com.imgn8.launcher.ui.main.LauncherScreen
import com.imgn8.launcher.ui.theme.IMGN8Theme
import java.util.Locale

class MainActivity : ComponentActivity() {
  private var apps by mutableStateOf(emptyList<LaunchableApp>())

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    enableEdgeToEdge()
    setContent {
      IMGN8Theme {
        LauncherScreen(
          apps = apps,
          onLaunchApp = ::launchApp,
        )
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
}
