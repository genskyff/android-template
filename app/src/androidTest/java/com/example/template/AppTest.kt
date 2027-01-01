package com.example.template

import android.accessibilityservice.AccessibilityService.GLOBAL_ACTION_DISMISS_NOTIFICATION_SHADE
import android.view.inspector.WindowInspector
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performImeAction
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performSemanticsAction
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.text.AnnotatedString
import androidx.test.espresso.Espresso
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class AppTest {
    @get:Rule val compose = createAndroidComposeRule<MainActivity>()

    @Before
    fun awaitInputFocus() {
        fun focused() = WindowInspector.getGlobalWindowViews().any { it.hasWindowFocus() }
        if (compose.runOnIdle(::focused)) return

        // Compose can be idle while the notification shade still owns input focus
        InstrumentationRegistry.getInstrumentation()
            .uiAutomation
            .performGlobalAction(GLOBAL_ACTION_DISMISS_NOTIFICATION_SHADE)
        compose.waitUntil("an app window has input focus", 5000) {
            compose.runOnUiThread(::focused)
        }
    }

    private fun text(id: Int) = compose.onNodeWithText(compose.activity.getString(id))

    @Test
    fun addCompleteAndRemoveTask() {
        val input = compose.onNode(hasSetTextAction())
        val add =
            compose.onNodeWithContentDescription(compose.activity.getString(R.string.add_todo))
        add.assertIsNotEnabled()
        input.performTextInput("Ship it")
        add.performClick()
        input.assert(
            SemanticsMatcher.expectValue(SemanticsProperties.EditableText, AnnotatedString("")),
        )

        val task = compose.onNodeWithText("Ship it")
        task.performScrollTo().assertIsOff().performClick()
        task.performScrollTo().assertIsOn()
        compose
            .onNodeWithContentDescription(
                compose.activity.getString(R.string.remove_todo, "Ship it"),
            )
            .performClick()
        task.assertDoesNotExist()
    }

    @Test
    fun navigationSurvivesRecreationAndKeepsTasksAndDraft() {
        val input = compose.onNode(hasSetTextAction())
        input.performTextInput("Keep this task")
        input.performImeAction()
        input.performTextInput("Unfinished draft")
        text(R.string.about).performClick()
        compose.onNodeWithText(BuildConfig.DISPLAY_VERSION).assertIsDisplayed()
        compose.onNodeWithText("Navigation 3").performScrollTo().assertIsDisplayed()

        compose.activityRule.scenario.recreate()
        text(R.string.stack).performScrollTo().assertIsDisplayed()
        text(R.string.back).performScrollTo().performClick()
        input.assertTextEquals("Unfinished draft")
        compose.onNodeWithText("Keep this task").performScrollTo().assertIsOff()
    }

    @Test
    fun repeatedClicksOnlyNavigateOnce() {
        fun clickTwice(label: Int) {
            text(label).performSemanticsAction(SemanticsActions.OnClick) { click ->
                assertTrue(click())
                assertTrue(click())
            }
        }

        text(R.string.about).performClick()
        clickTwice(R.string.back)
        text(R.string.todos).assertIsDisplayed()

        clickTwice(R.string.about)
        text(R.string.back).performClick()
        text(R.string.todos).assertIsDisplayed()
    }

    @Test
    fun systemBackReturnsToTodos() {
        text(R.string.about).performClick()
        text(R.string.stack).performScrollTo().assertIsDisplayed()
        Espresso.pressBack()
        text(R.string.todos).assertIsDisplayed()
    }
}
