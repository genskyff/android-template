package com.example.template.viewmodel

import androidx.lifecycle.ViewModel
import java.util.UUID
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

internal data class Todo(
    val text: String,
    val done: Boolean = false,
    val id: String = UUID.randomUUID().toString(),
)

internal class TodosViewModel : ViewModel() {
    private val items =
        MutableStateFlow(
            listOf(
                Todo("Explore the About screen"),
                Todo("Add your first task"),
                Todo("Set up Android Studio", done = true),
            ),
        )
    val todos = items.asStateFlow()

    fun add(text: String) {
        if (text.isBlank()) return
        val todo = Todo(text.trim())
        items.update { it + todo }
    }

    fun toggle(id: String) {
        items.update { todos ->
            todos.map { if (it.id == id) it.copy(done = !it.done) else it }
        }
    }

    fun remove(id: String) {
        items.update { todos -> todos.filterNot { it.id == id } }
    }
}
