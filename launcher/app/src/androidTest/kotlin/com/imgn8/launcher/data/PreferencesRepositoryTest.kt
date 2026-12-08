package com.imgn8.launcher.data

import android.content.Context
import android.content.ContextWrapper
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import java.io.File
import java.util.UUID
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class PreferencesRepositoryTest {
  @Test
  fun themeModePersistsAcrossRepositoryInstances() = runBlocking {
    // The production DataStore delegate is process-wide, so run this class on its own.
    assumeTrue(
      InstrumentationRegistry.getArguments().getString("class") ==
        PreferencesRepositoryTest::class.java.name,
    )

    val context = InstrumentationRegistry.getInstrumentation().targetContext
    val directory = File(context.cacheDir, "preferences-test-${UUID.randomUUID()}")
    val isolatedContext = IsolatedContext(context, directory)
    try {
      val repository = PreferencesRepository(isolatedContext)
      val initial = repository.launcherPreferences.first()
      assertTrue("DataStore was already initialized outside the test", isolatedContext.used)
      assertEquals(ThemeMode.SYSTEM, initial.themeMode)

      repository.updateThemeMode(ThemeMode.DARK)
      assertTrue(File(directory, "datastore/launcher_prefs.preferences_pb").isFile)
      val freshRepository = PreferencesRepository(isolatedContext)
      assertEquals(ThemeMode.DARK, freshRepository.launcherPreferences.first().themeMode)
    } finally {
      directory.deleteRecursively()
    }
  }

  private class IsolatedContext(base: Context, private val directory: File) :
    ContextWrapper(base) {
    var used = false
      private set

    override fun getApplicationContext(): Context = this

    override fun getFilesDir(): File {
      used = true
      return directory
    }
  }
}
