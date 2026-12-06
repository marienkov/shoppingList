package com.marvol.shoppinglist.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.marvol.shoppinglist.ui.theme.AppTheme
import com.marvol.shoppinglist.ui.theme.ShoppingListTheme
import kotlinx.coroutines.delay
import org.jetbrains.compose.ui.tooling.preview.Preview

class UndoSnackbarState {
    var currentMessage by mutableStateOf<String?>(null)
        private set
    private var onUndoCallback: (() -> Unit)? = null

    fun showUndo(message: String, onUndo: () -> Unit) {
        currentMessage = message
        onUndoCallback = onUndo
    }

    fun dismiss() {
        currentMessage = null
        onUndoCallback = null
    }

    fun performUndo() {
        onUndoCallback?.invoke()
        dismiss()
    }
}

@Composable
fun rememberUndoSnackbarState(): UndoSnackbarState {
    return remember { UndoSnackbarState() }
}

@Composable
fun UndoSnackbarHost(
    hostState: UndoSnackbarState,
    modifier: Modifier = Modifier,
    undoText: String = "Undo",
    autoDismissMs: Long = 5000L
) {
    val message = hostState.currentMessage

    LaunchedEffect(message) {
        if (message != null) {
            delay(autoDismissMs)
            hostState.dismiss()
        }
    }

    AnimatedVisibility(
        visible = message != null,
        enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
        exit = slideOutVertically(targetOffsetY = { it }) + fadeOut(),
        modifier = modifier
    ) {
        if (message != null) {
            UndoSnackbarBanner(
                message = message,
                undoText = undoText,
                onUndo = { hostState.performUndo() }
            )
        }
    }
}

@Composable
fun UndoSnackbarBanner(
    message: String,
    modifier: Modifier = Modifier,
    undoText: String = "Undo",
    onUndo: () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = AppTheme.spacing.medium, vertical = AppTheme.spacing.small)
            .clip(RoundedCornerShape(AppTheme.corners.card))
            .background(AppTheme.colors.text)
            .padding(horizontal = AppTheme.spacing.medium, vertical = AppTheme.spacing.mediumSmall)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = message,
                style = AppTheme.typography.secondary,
                color = AppTheme.colors.bg,
                modifier = Modifier.weight(1f, fill = false)
            )

            Text(
                text = undoText.uppercase(),
                style = AppTheme.typography.overline,
                color = AppTheme.colors.accent,
                modifier = Modifier
                    .padding(start = AppTheme.spacing.medium)
                    .clickable(onClick = onUndo)
                    .padding(horizontal = AppTheme.spacing.small, vertical = AppTheme.spacing.extraSmall)
            )
        }
    }
}

@Preview
@Composable
fun UndoSnackbarBannerLightPreview() {
    ShoppingListTheme(darkTheme = false) {
        UndoSnackbarBanner(
            message = "Item 'Organic Milk' deleted",
            onUndo = {}
        )
    }
}

@Preview
@Composable
fun UndoSnackbarBannerDarkPreview() {
    ShoppingListTheme(darkTheme = true) {
        UndoSnackbarBanner(
            message = "Item 'Organic Milk' deleted",
            onUndo = {}
        )
    }
}
