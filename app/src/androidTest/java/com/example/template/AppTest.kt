package com.example.template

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
import org.junit.Rule
import org.junit.Test

class AppTest {
    @get:Rule val compose = createAndroidComposeRule<MainActivity>()

    @Test
    fun addCompleteAndRemoveTask() {
        val input = compose.onNode(hasSetTextAction())
        val add = compose.onNodeWithContentDescription("Add task")
        add.assertIsNotEnabled()
        input.performTextInput("Ship it")
        add.performClick()
        input.assert(
            SemanticsMatcher.expectValue(SemanticsProperties.EditableText, AnnotatedString("")),
        )

        val task = compose.onNodeWithText("Ship it")
        task.performScrollTo().assertIsOff().performClick()
        task.performScrollTo().assertIsOn()
        compose.onNodeWithContentDescription("Delete Ship it").performClick()
        task.assertDoesNotExist()
    }

    @Test
    fun navigationSurvivesRecreationAndKeepsTasksAndDraft() {
        val input = compose.onNode(hasSetTextAction())
        input.performTextInput("Keep this task")
        input.performImeAction()
        input.performTextInput("Unfinished draft")
        compose.onNodeWithText("About").performClick()
        compose.onNodeWithText("Navigation 3").assertIsDisplayed()

        compose.activityRule.scenario.recreate()
        compose.onNodeWithText("Built with").assertIsDisplayed()
        compose.onNodeWithText("Back").performClick()
        input.assertTextEquals("Unfinished draft")
        compose.onNodeWithText("Keep this task").performScrollTo().assertIsOff()
    }

    @Test
    fun repeatedClicksOnlyNavigateOnce() {
        fun clickTwice(label: String) {
            val button = compose.onNodeWithText(label)
            button.performSemanticsAction(SemanticsActions.OnClick) { click ->
                click()
                click()
            }
        }

        compose.onNodeWithText("About").performClick()
        clickTwice("Back")
        compose.onNodeWithText("Todos").assertIsDisplayed()

        clickTwice("About")
        compose.onNodeWithText("Back").performClick()
        compose.onNodeWithText("Todos").assertIsDisplayed()
    }

    @Test
    fun systemBackReturnsToTodos() {
        compose.onNodeWithText("About").performClick()
        compose.onNodeWithText("Built with").assertIsDisplayed()
        Espresso.pressBack()
        compose.onNodeWithText("Todos").assertIsDisplayed()
    }
}
