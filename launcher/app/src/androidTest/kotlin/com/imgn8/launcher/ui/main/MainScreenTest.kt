package com.imgn8.launcher.ui.main

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import com.imgn8.launcher.MainActivity
import org.junit.Rule
import org.junit.Test

class MainScreenTest {
  @get:Rule val composeTestRule = createAndroidComposeRule<MainActivity>()

  @Test
  fun homeShowsAppSearchAction() {
    composeTestRule.onNodeWithText("Search apps").assertExists()
  }

  @Test
  fun cubeAssistantOpensAppSearch() {
    composeTestRule.onNodeWithTag("cube-assistant").performClick()
    composeTestRule.onNodeWithTag("app-search").assertExists()
    composeTestRule.onNodeWithText("Done").performClick()
    composeTestRule.onNodeWithTag("cube-assistant").assertExists()
  }

  @Test
  fun appSearchFindsAndroidSettings() {
    composeTestRule.onNodeWithText("Search apps").performClick()
    composeTestRule.onNodeWithTag("app-search").performTextInput("Settings")

    composeTestRule.onNodeWithTag("app-row-Settings").assertExists()
    composeTestRule.onNodeWithTag("app-row-Calendar").assertDoesNotExist()
  }
}
