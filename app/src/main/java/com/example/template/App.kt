package com.example.template

import androidx.activity.compose.ReportDrawn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.template.ui.screens.AboutScreen
import com.example.template.ui.screens.TodosScreen
import com.example.template.viewmodel.TodosViewModel
import kotlinx.serialization.Serializable

@Serializable internal data object Todos : NavKey

@Serializable internal data object About : NavKey

@Composable
internal fun App() {
    ReportDrawn()
    val backStack = rememberNavBackStack(Todos)
    val model: TodosViewModel = viewModel()
    val onBack: () -> Unit = { if (backStack.size > 1) backStack.removeLast() }

    NavDisplay(
        backStack = backStack,
        onBack = onBack,
        entryProvider =
            entryProvider {
                entry<Todos> {
                    val todos by model.todos.collectAsStateWithLifecycle()
                    TodosScreen(
                        todos = todos,
                        onAdd = model::add,
                        onToggle = model::toggle,
                        onRemove = model::remove,
                        onAbout = {
                            if (backStack.last() == Todos) backStack.add(About)
                        },
                    )
                }
                entry<About> { AboutScreen(onBack = onBack) }
            },
    )
}
