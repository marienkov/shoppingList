package com.marvol.shoppinglist.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.marvol.shoppinglist.ui.theme.AppTheme
import com.marvol.shoppinglist.ui.theme.ShoppingListTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun TouchTargetRow(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    minHeight: Dp = 48.dp,
    backgroundColor: Color = AppTheme.colors.surface,
    cornerRadius: Dp = AppTheme.corners.card,
    content: @Composable RowScope.() -> Unit
) {
    val shape = RoundedCornerShape(cornerRadius)
    val rowModifier = modifier
        .fillMaxWidth()
        .defaultMinSize(minHeight = minHeight)
        .clip(shape)
        .background(backgroundColor)
        .then(
            if (onClick != null) {
                Modifier.clickable(onClick = onClick)
            } else {
                Modifier
            }
        )
        .padding(horizontal = AppTheme.spacing.medium, vertical = AppTheme.spacing.small)

    Row(
        modifier = rowModifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        content = content
    )
}

@Preview
@Composable
fun TouchTargetRowLightPreview() {
    ShoppingListTheme(darkTheme = false) {
        TouchTargetRow(onClick = {}) {
            Text(text = "Organic Milk (1L)", style = AppTheme.typography.body, color = AppTheme.colors.text)
            Text(text = "2 pcs", style = AppTheme.typography.secondary, color = AppTheme.colors.textMuted)
        }
    }
}

@Preview
@Composable
fun TouchTargetRowDarkPreview() {
    ShoppingListTheme(darkTheme = true) {
        TouchTargetRow(onClick = {}) {
            Text(text = "Organic Milk (1L)", style = AppTheme.typography.body, color = AppTheme.colors.text)
            Text(text = "2 pcs", style = AppTheme.typography.secondary, color = AppTheme.colors.textMuted)
        }
    }
}
