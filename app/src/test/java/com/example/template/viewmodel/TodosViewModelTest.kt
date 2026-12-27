package com.example.template.viewmodel

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TodosViewModelTest {
    private val model = TodosViewModel()

    @Test
    fun addIgnoresBlankInputAndTrimsNewTasks() {
        val initial = model.todos.value
        model.add("  \t  ")
        assertEquals(initial, model.todos.value)

        model.add("  Write a test  ")
        val updated = model.todos.value
        assertEquals(initial.size + 1, updated.size)
        assertEquals("Write a test", updated.last().text)
        assertFalse(updated.last().done)
    }

    @Test
    fun togglingOneOfTwoIdenticalTasksPreservesTheOtherAndPreviousState() {
        repeat(2) { model.add("Read docs") }
        val (first, second) = model.todos.value.takeLast(2)
        assertNotEquals(first.id, second.id)

        model.toggle(first.id)
        val current = model.todos.value
        assertTrue(current.single { it.id == first.id }.done)
        assertEquals(second, current.single { it.id == second.id })
        assertFalse(first.done)

        model.toggle(first.id)
        assertEquals(first, model.todos.value.single { it.id == first.id })
    }

    @Test
    fun removeOnlyDeletesTheSelectedTask() {
        model.add("Keep me")
        val before = model.todos.value
        model.add("Keep me")
        model.remove(model.todos.value.last().id)
        assertEquals(before, model.todos.value)
    }
}
