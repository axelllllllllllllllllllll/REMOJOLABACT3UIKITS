package com.example.remojolabact3uikits.ui.components

import androidx.compose.ui.tooling.preview.Preview
import android.content.res.Configuration
import androidx.compose.runtime.Composable
import com.example.remojolabact3uikits.ui.theme.AppTheme
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Surface
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.ui.Modifier
import androidx.compose.material3.Text


@Preview(name = "Light", showBackground = true)
@Preview(name = "Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground =
    true)
annotation class ThemePreviews
@ThemePreviews
@Composable
private fun KitButtonPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(
                Modifier.padding(16.dp), horizontalArrangement =
                Arrangement.spacedBy(8.dp)) {
                KitButton("Filled", onClick = {})
                KitButton("Tonal", onClick = {}, style = KitButtonStyle.Tonal)
                KitButton("Outlined", onClick = {}, style = KitButtonStyle.Outlined)
            }
        }
    }
}



@ThemePreviews
@Composable
private fun KitTextFieldPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(
                Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                KitTextField(value = "", onValueChange = {}, label = "Empty")
                KitTextField(value = "Axel", onValueChange = {}, label = "Filled")
                KitTextField(
                    value = "axel@email.com",
                    onValueChange = {},
                    label = "With icon",
                    leadingIcon = Icons.Default.Email
                )
                KitTextField(
                    value = "bad@",
                    onValueChange = {},
                    label = "Email",
                    errorMessage = "Invalid email address"
                )
            }
        }
    }
}

@ThemePreviews
@Composable
private fun StatusChipPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(
                Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Status.entries.forEach { status ->
                    StatusChip(status = status)
                }
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitCardPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(
                Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Collapsed
                KitCard(
                    title = "Login page bug",
                    subtitle = "Ticket #102",
                    expanded = false,
                    onExpandedChange = {},
                    trailing = { StatusChip(Status.Pending) }
                ) {
                    Text("Details are hidden while collapsed.")
                }

                // Expanded
                KitCard(
                    title = "Update profile screen",
                    subtitle = "Ticket #103",
                    expanded = true,
                    onExpandedChange = {},
                    trailing = { StatusChip(Status.Active) }
                ) {
                    Text("Assigned to: Axel")
                    Text("Due: Dec 15")
                }
            }
        }
    }
}