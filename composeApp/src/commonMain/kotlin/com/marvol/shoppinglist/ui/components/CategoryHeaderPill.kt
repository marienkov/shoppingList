package com.marvol.shoppinglist.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.marvol.shoppinglist.ui.theme.AppTheme
import com.marvol.shoppinglist.ui.theme.ShoppingListTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun CategoryHeaderPill(
    title: String,
    modifier: Modifier = Modifier,
    itemCount: Int? = null
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(AppTheme.corners.pill))
            .background(AppTheme.colors.surfaceAlt)
            .padding(
                horizontal = AppTheme.spacing.mediumSmall,
                vertical = AppTheme.spacing.extraSmall
            ),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title.uppercase(),
                style = AppTheme.typography.overline,
                color = AppTheme.colors.accent
            )
            if (itemCount != null) {
                Text(
                    text = " ($itemCount)",
                    style = AppTheme.typography.caption,
                    color = AppTheme.colors.textMuted,
                    modifier = Modifier.padding(start = AppTheme.spacing.tiny)
                )
            }
        }
    }
}

@Preview
@Composable
fun CategoryHeaderPillLightPreview() {
    ShoppingListTheme(darkTheme = false) {
        CategoryHeaderPill(title = "Fruit & Vegetables", itemCount = 5)
    }
}

@Preview
@Composable
fun CategoryHeaderPillDarkPreview() {
    ShoppingListTheme(darkTheme = true) {
        CategoryHeaderPill(title = "Fruit & Vegetables", itemCount = 5)
    }
}
