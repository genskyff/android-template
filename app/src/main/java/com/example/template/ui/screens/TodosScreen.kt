package com.example.template.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.composables.icons.lucide.R as Lucide
import com.example.template.R
import com.example.template.ui.Screen
import com.example.template.viewmodel.Todo

@Composable
internal fun TodosScreen(
    todos: List<Todo>,
    onAdd: (String) -> Unit,
    onToggle: (String) -> Unit,
    onRemove: (String) -> Unit,
    onAbout: () -> Unit,
) {
    val (done, active) = todos.partition { it.done }
    Screen {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                AppMark(32.dp)
                Text(
                    stringResource(R.string.app_name),
                    Modifier.weight(1f).padding(start = 10.dp),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                )
                TextButton(onClick = onAbout) {
                    Icon(
                        painterResource(Lucide.drawable.lucide_ic_info),
                        null,
                        Modifier.size(18.dp),
                    )
                    Text(stringResource(R.string.about), Modifier.padding(start = 6.dp))
                }
            }
            Row(
                Modifier.padding(top = 26.dp, bottom = 18.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    stringResource(R.string.todos),
                    Modifier.weight(1f),
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold,
                )
                Surface(shape = CircleShape, color = MaterialTheme.colorScheme.primaryContainer) {
                    Text(
                        pluralStringResource(R.plurals.remaining, active.size, active.size),
                        Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        style = MaterialTheme.typography.labelLarge,
                    )
                }
            }
            AddTodo(onAdd)
        }
        if (todos.isEmpty()) {
            item {
                Text(
                    stringResource(R.string.empty),
                    Modifier.padding(top = 24.dp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        todoGroup(R.string.active, active, onToggle, onRemove)
        todoGroup(R.string.completed, done, onToggle, onRemove)
    }
}

@Composable
private fun AddTodo(onAdd: (String) -> Unit) {
    var draft by rememberSaveable { mutableStateOf("") }
    val focusManager = LocalFocusManager.current
    val submit = {
        if (draft.isNotBlank()) {
            onAdd(draft)
            draft = ""
            focusManager.clearFocus()
        }
    }

    OutlinedTextField(
        value = draft,
        onValueChange = { draft = it },
        modifier = Modifier.fillMaxWidth(),
        placeholder = { Text(stringResource(R.string.new_todo)) },
        singleLine = true,
        shape = RoundedCornerShape(16.dp),
        colors =
            OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
            ),
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
        keyboardActions = KeyboardActions(onDone = { submit() }),
        trailingIcon = {
            FilledIconButton(
                onClick = submit,
                enabled = draft.isNotBlank(),
                modifier = Modifier.padding(end = 4.dp),
                shape = RoundedCornerShape(12.dp),
            ) {
                Icon(
                    painterResource(Lucide.drawable.lucide_ic_plus),
                    stringResource(R.string.add_todo),
                )
            }
        },
    )
}

private fun LazyListScope.todoGroup(
    title: Int,
    todos: List<Todo>,
    onToggle: (String) -> Unit,
    onRemove: (String) -> Unit,
) {
    if (todos.isEmpty()) return
    item {
        Text(
            stringResource(title),
            Modifier.padding(top = 24.dp, bottom = 10.dp),
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
    items(todos, key = { it.id }) { todo ->
        Surface(
            modifier = Modifier.animateItem().padding(bottom = 8.dp),
            shape = RoundedCornerShape(16.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Row(
                    modifier =
                        Modifier.weight(1f)
                            .toggleable(todo.done, role = Role.Checkbox) { onToggle(todo.id) }
                            .padding(horizontal = 16.dp, vertical = 18.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        painterResource(
                            if (todo.done) Lucide.drawable.lucide_ic_circle_check
                            else Lucide.drawable.lucide_ic_circle,
                        ),
                        contentDescription = null,
                        tint =
                            if (todo.done) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.outline,
                    )
                    Text(
                        todo.text,
                        color =
                            if (todo.done) MaterialTheme.colorScheme.onSurfaceVariant
                            else MaterialTheme.colorScheme.onSurface,
                        textDecoration = if (todo.done) TextDecoration.LineThrough else null,
                    )
                }
                IconButton(
                    onClick = { onRemove(todo.id) },
                    modifier = Modifier.padding(end = 4.dp),
                ) {
                    Icon(
                        painterResource(Lucide.drawable.lucide_ic_trash_2),
                        stringResource(R.string.remove_todo, todo.text),
                        modifier = Modifier.size(18.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}
