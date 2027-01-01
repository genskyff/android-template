package com.example.template.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.composables.icons.lucide.R as Lucide
import com.example.template.BuildConfig
import com.example.template.R
import com.example.template.ui.Screen

@Composable
internal fun AboutScreen(onBack: () -> Unit) {
    Screen {
        item {
            TextButton(onClick = onBack) {
                Icon(
                    painterResource(Lucide.drawable.lucide_ic_arrow_left),
                    null,
                    Modifier.size(18.dp),
                )
                Text(stringResource(R.string.back), Modifier.padding(start = 6.dp))
            }
            Column(
                modifier = Modifier.fillMaxWidth().padding(vertical = 26.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                AppMark(60.dp)
                Text(
                    stringResource(R.string.app_name),
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    BuildConfig.DISPLAY_VERSION,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                )
                Text(
                    stringResource(R.string.about_intro),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Text(
                stringResource(R.string.stack),
                Modifier.padding(bottom = 10.dp),
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Surface(shape = RoundedCornerShape(18.dp)) {
                Column(
                    Modifier.fillMaxWidth().padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(18.dp),
                ) {
                    StackRow(
                        Lucide.drawable.lucide_ic_layers,
                        "Compose + Material\u00a03",
                        R.string.ui,
                    )
                    StackRow(Lucide.drawable.lucide_ic_route, "Navigation 3", R.string.navigation)
                    StackRow(
                        Lucide.drawable.lucide_ic_activity,
                        "ViewModel + StateFlow",
                        R.string.state,
                    )
                    StackRow(Lucide.drawable.lucide_ic_shapes, "Lucide", R.string.icons)
                    StackRow(Lucide.drawable.lucide_ic_box, "Gradle + AGP", R.string.build)
                }
            }
        }
    }
}

@Composable
private fun StackRow(icon: Int, name: String, role: Int) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Icon(
            painterResource(icon),
            null,
            Modifier.size(20.dp),
            tint = MaterialTheme.colorScheme.primary,
        )
        Text(name, Modifier.weight(1f), style = MaterialTheme.typography.titleSmall)
        Text(
            stringResource(role),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
