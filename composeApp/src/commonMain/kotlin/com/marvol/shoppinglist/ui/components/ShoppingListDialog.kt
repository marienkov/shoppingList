package com.marvol.shoppinglist.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.marvol.shoppinglist.ui.theme.AppTheme
import com.marvol.shoppinglist.ui.theme.ShoppingListTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShoppingListDialog(
    onDismissRequest: () -> Unit,
    title: String,
    modifier: Modifier = Modifier,
    message: String? = null,
    confirmText: String = "OK",
    onConfirm: () -> Unit = onDismissRequest,
    dismissText: String? = null,
    onDismiss: (() -> Unit)? = null
) {
    BasicAlertDialog(
        onDismissRequest = onDismissRequest,
        modifier = modifier
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(AppTheme.corners.dialog))
                .background(AppTheme.colors.surface)
                .padding(AppTheme.spacing.large)
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.medium)
            ) {
                Text(
                    text = title,
                    style = AppTheme.typography.title,
                    color = AppTheme.colors.text
                )

                if (message != null) {
                    Text(
                        text = message,
                        style = AppTheme.typography.body,
                        color = AppTheme.colors.textMuted
                    )
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = AppTheme.spacing.small),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (dismissText != null && onDismiss != null) {
                        Text(
                            text = dismissText,
                            style = AppTheme.typography.cardTitle,
                            color = AppTheme.colors.textMuted,
                            modifier = Modifier
                                .clickable(onClick = onDismiss)
                                .padding(
                                    horizontal = AppTheme.spacing.mediumSmall,
                                    vertical = AppTheme.spacing.small
                                )
                        )
                    }

                    Text(
                        text = confirmText,
                        style = AppTheme.typography.cardTitle,
                        color = AppTheme.colors.accent,
                        modifier = Modifier
                            .padding(start = AppTheme.spacing.small)
                            .clickable(onClick = onConfirm)
                            .padding(
                                horizontal = AppTheme.spacing.mediumSmall,
                                vertical = AppTheme.spacing.small
                            )
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun ShoppingListDialogLightPreview() {
    ShoppingListTheme(darkTheme = false) {
        ShoppingListDialog(
            onDismissRequest = {},
            title = "Reset Learned Categories?",
            message = "This will restore all default stem matching dictionaries.",
            confirmText = "Reset",
            dismissText = "Cancel"
        )
    }
}

@Preview
@Composable
fun ShoppingListDialogDarkPreview() {
    ShoppingListTheme(darkTheme = true) {
        ShoppingListDialog(
            onDismissRequest = {},
            title = "Reset Learned Categories?",
            message = "This will restore all default stem matching dictionaries.",
            confirmText = "Reset",
            dismissText = "Cancel"
        )
    }
}
