package com.imgn8.launcher.ui.main

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.imgn8.launcher.LaunchableApp
import com.imgn8.launcher.R
import com.imgn8.launcher.data.ThemeMode

@Composable
fun LauncherScreen(
  apps: List<LaunchableApp>,
  onLaunchApp: (LaunchableApp) -> Unit,
  themeMode: ThemeMode = ThemeMode.SYSTEM,
  onThemeModeChange: (ThemeMode) -> Unit = {},
  modifier: Modifier = Modifier,
) {
  var appDrawerOpen by rememberSaveable { mutableStateOf(false) }
  BackHandler(enabled = appDrawerOpen) { appDrawerOpen = false }

  Surface(
    modifier = modifier.fillMaxSize(),
    color = MaterialTheme.colorScheme.background,
  ) {
    if (appDrawerOpen) {
      AppDrawer(
        apps = apps,
        onClose = { appDrawerOpen = false },
        onLaunchApp = { app ->
          appDrawerOpen = false
          onLaunchApp(app)
        },
      )
    } else {
      HomeCanvas(
        themeMode = themeMode,
        onThemeModeChange = onThemeModeChange,
        onOpenApps = { appDrawerOpen = true },
      )
    }
  }
}

@Composable
private fun HomeCanvas(
  themeMode: ThemeMode = ThemeMode.SYSTEM,
  onThemeModeChange: (ThemeMode) -> Unit = {},
  onOpenApps: () -> Unit,
) {
  Box(
    modifier = Modifier.fillMaxSize().safeDrawingPadding().padding(24.dp),
  ) {
    Column(
      modifier = Modifier.fillMaxWidth(),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Text(
        text = stringResource(R.string.app_name),
        modifier = Modifier.padding(top = 24.dp),
        style = MaterialTheme.typography.headlineSmall,
      )

      Spacer(modifier = Modifier.height(16.dp))

      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = "Theme: ${themeMode.name}",
          style = MaterialTheme.typography.labelSmall,
        )
        Spacer(modifier = Modifier.weight(1f))
        TextButton(
          onClick = {
            val nextMode =
              when (themeMode) {
                ThemeMode.LIGHT -> ThemeMode.DARK
                ThemeMode.DARK -> ThemeMode.SYSTEM
                ThemeMode.SYSTEM -> ThemeMode.LIGHT
              }
            onThemeModeChange(nextMode)
          },
        ) {
          Text("Change")
        }
      }
    }

    val assistantDescription = stringResource(R.string.assistant_find_apps)
    Surface(
      onClick = onOpenApps,
      modifier =
        Modifier.align(Alignment.Center)
          .testTag("cube-assistant")
          .semantics {
            contentDescription = assistantDescription
            role = Role.Button
          },
      shape = MaterialTheme.shapes.large,
      color = MaterialTheme.colorScheme.surfaceVariant,
    ) {
      Column(
        modifier = Modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        AssistantCube()
        Spacer(modifier = Modifier.height(8.dp))
        Text(stringResource(R.string.assistant_find_apps))
      }
    }

    Button(
      onClick = onOpenApps,
      modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth(),
    ) {
      Text(stringResource(R.string.search_apps))
    }
  }
}

@Composable
private fun AssistantCube() {
  val topColor = MaterialTheme.colorScheme.primary
  val leftColor = MaterialTheme.colorScheme.secondary
  val rightColor = MaterialTheme.colorScheme.tertiary
  val lineColor = MaterialTheme.colorScheme.surface
  Canvas(modifier = Modifier.size(120.dp)) {
    val unit = size.width

    fun face(origin: Offset, u: Offset, v: Offset, color: Color) {
      val path = Path().apply {
        moveTo(origin.x, origin.y)
        lineTo((origin + u).x, (origin + u).y)
        lineTo((origin + u + v).x, (origin + u + v).y)
        lineTo((origin + v).x, (origin + v).y)
        close()
      }
      drawPath(path, color)
      for (i in 1..2) {
        val fraction = i / 3f
        drawLine(lineColor, origin + u * fraction, origin + u * fraction + v, 2.dp.toPx())
        drawLine(lineColor, origin + v * fraction, origin + v * fraction + u, 2.dp.toPx())
      }
    }

    val top = Offset(unit * 0.5f, unit * 0.08f)
    val left = Offset(-unit * 0.38f, unit * 0.20f)
    val right = Offset(unit * 0.38f, unit * 0.20f)
    val down = Offset(0f, unit * 0.44f)
    face(top, left, right, topColor)
    face(top + left, right, down, leftColor)
    face(top + right, left, down, rightColor)
  }
}

@Composable
private fun AppDrawer(
  apps: List<LaunchableApp>,
  onClose: () -> Unit,
  onLaunchApp: (LaunchableApp) -> Unit,
) {
  var query by rememberSaveable { mutableStateOf("") }
  val matchingApps = remember(apps, query) { filterApps(apps, query) }

  Column(
    modifier =
      Modifier.fillMaxSize()
        .safeDrawingPadding()
        .padding(horizontal = 16.dp, vertical = 12.dp),
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Text(
        text = stringResource(R.string.app_drawer_title),
        style = MaterialTheme.typography.titleLarge,
      )
      Spacer(modifier = Modifier.weight(1f))
      TextButton(onClick = onClose) {
        Text(stringResource(R.string.close))
      }
    }

    OutlinedTextField(
      value = query,
      onValueChange = { query = it },
      label = { Text(stringResource(R.string.search_apps)) },
      singleLine = true,
      keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
      modifier = Modifier.fillMaxWidth().testTag("app-search"),
    )
    Spacer(modifier = Modifier.height(8.dp))

    if (matchingApps.isEmpty()) {
      Box(
        modifier = Modifier.weight(1f).fillMaxWidth(),
        contentAlignment = Alignment.Center,
      ) {
        Text(
          text =
            stringResource(
              if (apps.isEmpty()) R.string.no_apps_available else R.string.no_apps_match,
            ),
        )
      }
    } else {
      LazyColumn(modifier = Modifier.weight(1f)) {
        items(matchingApps, key = { "${it.packageName}/${it.activityName}" }) { app ->
          ListItem(
            headlineContent = { Text(app.label) },
            modifier = Modifier.clickable { onLaunchApp(app) }.testTag("app-row-${app.label}"),
          )
          HorizontalDivider()
        }
      }
    }
  }
}

internal fun filterApps(apps: List<LaunchableApp>, query: String): List<LaunchableApp> {
  val searchTerm = query.trim()
  return if (searchTerm.isEmpty()) {
    apps
  } else {
    apps.filter { it.label.contains(searchTerm, ignoreCase = true) }
  }
}
