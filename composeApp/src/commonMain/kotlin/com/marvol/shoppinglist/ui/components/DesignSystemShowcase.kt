package com.marvol.shoppinglist.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.marvol.shoppinglist.ui.theme.AppTheme
import com.marvol.shoppinglist.ui.theme.ShoppingListTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun DesignSystemShowcaseContent() {
    var isMicListening by remember { mutableStateOf(false) }
    var showDialog by remember { mutableStateOf(false) }
    val undoState = rememberUndoSnackbarState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppTheme.colors.bg)
            .padding(AppTheme.spacing.medium)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.medium)
    ) {
        Text(text = "Design System Showcase", style = AppTheme.typography.display, color = AppTheme.colors.text)

        HorizontalDivider(color = AppTheme.colors.line)

        Text(text = "Typography Scale", style = AppTheme.typography.title, color = AppTheme.colors.accent)
        Text(text = "Display 28 Bold", style = AppTheme.typography.display, color = AppTheme.colors.text)
        Text(text = "Title 22 Bold", style = AppTheme.typography.title, color = AppTheme.colors.text)
        Text(text = "Subtitle 20 SemiBold", style = AppTheme.typography.subtitle, color = AppTheme.colors.text)
        Text(text = "Card Title 18 SemiBold", style = AppTheme.typography.cardTitle, color = AppTheme.colors.text)
        Text(text = "Body 17 Normal", style = AppTheme.typography.body, color = AppTheme.colors.text)
        Text(text = "Secondary 14 Normal", style = AppTheme.typography.secondary, color = AppTheme.colors.textMuted)
        Text(text = "Overline 13 SemiBold", style = AppTheme.typography.overline, color = AppTheme.colors.accent)
        Text(text = "Caption 12 Normal", style = AppTheme.typography.caption, color = AppTheme.colors.textMuted)

        HorizontalDivider(color = AppTheme.colors.line)

        Text(text = "Category Header Pill", style = AppTheme.typography.title, color = AppTheme.colors.accent)
        Row(horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.small)) {
            CategoryHeaderPill(title = "Fruit & Vegetables", itemCount = 5)
            CategoryHeaderPill(title = "Dairy", itemCount = 2)
        }

        HorizontalDivider(color = AppTheme.colors.line)

        Text(text = "Touch Target Row", style = AppTheme.typography.title, color = AppTheme.colors.accent)
        TouchTargetRow(
            onClick = { undoState.showUndo("Item 'Organic Milk' deleted") {} }
        ) {
            Text(text = "Organic Milk (1L)", style = AppTheme.typography.body, color = AppTheme.colors.text)
            Text(text = "Tap to delete", style = AppTheme.typography.caption, color = AppTheme.colors.danger)
        }

        HorizontalDivider(color = AppTheme.colors.line)

        Text(text = "Hold-To-Talk Mic Button", style = AppTheme.typography.title, color = AppTheme.colors.accent)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.medium)
        ) {
            HoldToTalkMicButton(
                isListening = isMicListening,
                onPressStart = { isMicListening = true },
                onPressEnd = { isMicListening = false }
            )
            Text(
                text = if (isMicListening) "Listening..." else "Hold mic to record",
                style = AppTheme.typography.body,
                color = if (isMicListening) AppTheme.colors.danger else AppTheme.colors.textMuted
            )
        }

        UndoSnackbarHost(hostState = undoState)

        if (showDialog) {
            ShoppingListDialog(
                onDismissRequest = { showDialog = false },
                title = "Reset Learned Categories?",
                message = "This will restore all default stem matching dictionaries.",
                confirmText = "Reset",
                dismissText = "Cancel",
                onConfirm = { showDialog = false },
                onDismiss = { showDialog = false }
            )
        }
    }
}

@Preview
@Composable
fun DesignSystemShowcaseLightPreview() {
    ShoppingListTheme(darkTheme = false) {
        Surface {
            DesignSystemShowcaseContent()
        }
    }
}

@Preview
@Composable
fun DesignSystemShowcaseDarkPreview() {
    ShoppingListTheme(darkTheme = true) {
        Surface {
            DesignSystemShowcaseContent()
        }
    }
}
