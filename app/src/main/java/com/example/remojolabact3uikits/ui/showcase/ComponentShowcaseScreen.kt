package com.example.remojolabact3uikits.ui.showcase

import android.os.Build
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.example.remojolabact3uikits.ui.components.KitButton
import com.example.remojolabact3uikits.ui.components.KitButtonStyle
import com.example.remojolabact3uikits.ui.components.KitCard
import com.example.remojolabact3uikits.ui.components.KitTextField
import com.example.remojolabact3uikits.ui.components.Status
import com.example.remojolabact3uikits.ui.components.StatusChip
import com.example.remojolabact3uikits.ui.components.KitBadgedAvatar


@Composable
fun ComponentShowcaseScreen(
    useDynamic: Boolean,
    onDynamicChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    var name by rememberSaveable { mutableStateOf("") }
    var expanded by rememberSaveable { mutableStateOf(false) }
    var status by rememberSaveable { mutableStateOf(Status.Pending) }
    val dynamicSupported = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
    Scaffold(modifier = modifier) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Component Kit", style = MaterialTheme.typography.headlineMedium)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Dynamic color", Modifier.weight(1f))
                Switch(
                    checked = useDynamic && dynamicSupported,
                    onCheckedChange = onDynamicChange,
                    enabled = dynamicSupported

                )
            }
            KitTextField(
                value = name,
                onValueChange = { name = it },
                label = "Your name",
                errorMessage = if (name.length > 20) "Maximum 20 characters" else
                    null
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                KitButton("Next status", onClick = {
                    status = Status.entries[(status.ordinal + 1) %
                            Status.entries.size]
                })
                KitButton("Reset", onClick = { status = Status.Pending }, style =
                    KitButtonStyle.Outlined)
            }
            KitCard(
                title = "Lab 2-D",
                subtitle = "Tap to see details",
                expanded = expanded,
                onExpandedChange = { expanded = it },
                trailing = { StatusChip(status) }
            ) {
                Text("Hello, ${name.ifBlank { "student" }}! This card reads only from MaterialTheme.")
            }

            var online by rememberSaveable { mutableStateOf(true) }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                KitBadgedAvatar(initials = "AR", online = online)
                Text(if (online) "Online" else "Offline")
                Switch(checked = online, onCheckedChange = { online = it })
            }
        }
    }
}