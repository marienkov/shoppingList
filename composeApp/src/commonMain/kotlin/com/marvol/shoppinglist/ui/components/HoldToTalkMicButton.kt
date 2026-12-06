package com.marvol.shoppinglist.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.marvol.shoppinglist.ui.theme.AppTheme
import com.marvol.shoppinglist.ui.theme.ShoppingListTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun HoldToTalkMicButton(
    isListening: Boolean,
    onPressStart: () -> Unit,
    onPressEnd: () -> Unit,
    modifier: Modifier = Modifier,
    idleSize: Dp = 64.dp,
    activeSize: Dp = 72.dp,
    enabled: Boolean = true
) {
    var isPressed by remember { mutableStateOf(false) }
    val isActive = isListening || isPressed

    val animatedSize by animateDpAsState(
        targetValue = if (isActive) activeSize else idleSize,
        animationSpec = tween(durationMillis = 200, easing = FastOutSlowInEasing),
        label = "MicButtonSize"
    )

    val buttonColor by animateColorAsState(
        targetValue = when {
            !enabled -> AppTheme.colors.textMuted.copy(alpha = 0.4f)
            isActive -> AppTheme.colors.danger
            else -> AppTheme.colors.accent
        },
        animationSpec = tween(durationMillis = 200),
        label = "MicButtonColor"
    )

    val iconColor = AppTheme.colors.onAccent

    val infiniteTransition = rememberInfiniteTransition(label = "PulseTransition")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1.0f,
        targetValue = 1.45f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "PulseScale"
    )

    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.45f,
        targetValue = 0.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "PulseAlpha"
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier.size(activeSize * 1.5f)
    ) {
        // Active Pulsing Ring
        if (isActive && enabled) {
            Box(
                modifier = Modifier
                    .size(animatedSize)
                    .scale(pulseScale)
                    .clip(CircleShape)
                    .background(buttonColor.copy(alpha = pulseAlpha))
            )
        }

        // Main Mic Button Container
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(animatedSize)
                .clip(CircleShape)
                .background(buttonColor)
                .pointerInput(enabled) {
                    if (enabled) {
                        detectTapGestures(
                            onPress = {
                                isPressed = true
                                onPressStart()
                                tryAwaitRelease()
                                isPressed = false
                                onPressEnd()
                            }
                        )
                    }
                }
        ) {
            // Draw Microphone Icon
            Canvas(modifier = Modifier.size(28.dp)) {
                // Mic capsule body
                val capsuleWidth = size.width * 0.36f
                val capsuleHeight = size.height * 0.52f
                val capsuleLeft = (size.width - capsuleWidth) / 2f
                val capsuleTop = size.height * 0.12f

                drawRoundRect(
                    color = iconColor,
                    topLeft = androidx.compose.ui.geometry.Offset(capsuleLeft, capsuleTop),
                    size = androidx.compose.ui.geometry.Size(capsuleWidth, capsuleHeight),
                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(capsuleWidth / 2f)
                )

                // Mic stand arc (u-shape)
                val arcPath = Path().apply {
                    val arcLeft = size.width * 0.22f
                    val arcTop = size.height * 0.32f
                    val arcWidth = size.width * 0.56f
                    val arcHeight = size.height * 0.44f

                    arcTo(
                        rect = androidx.compose.ui.geometry.Rect(
                            arcLeft, arcTop, arcLeft + arcWidth, arcTop + arcHeight
                        ),
                        startAngleDegrees = 0f,
                        sweepAngleDegrees = 180f,
                        forceMoveTo = false
                    )
                }
                drawPath(
                    path = arcPath,
                    color = iconColor,
                    style = Stroke(width = 3.dp.toPx())
                )

                // Stand vertical line and base bar
                val stemTop = size.height * 0.76f
                val stemBottom = size.height * 0.90f
                val centerX = size.width / 2f

                drawLine(
                    color = iconColor,
                    start = androidx.compose.ui.geometry.Offset(centerX, stemTop),
                    end = androidx.compose.ui.geometry.Offset(centerX, stemBottom),
                    strokeWidth = 3.dp.toPx()
                )

                val baseWidth = size.width * 0.36f
                drawLine(
                    color = iconColor,
                    start = androidx.compose.ui.geometry.Offset(centerX - baseWidth / 2f, stemBottom),
                    end = androidx.compose.ui.geometry.Offset(centerX + baseWidth / 2f, stemBottom),
                    strokeWidth = 3.dp.toPx()
                )
            }
        }
    }
}

@Preview
@Composable
fun HoldToTalkMicButtonIdlePreview() {
    ShoppingListTheme(darkTheme = false) {
        HoldToTalkMicButton(
            isListening = false,
            onPressStart = {},
            onPressEnd = {}
        )
    }
}

@Preview
@Composable
fun HoldToTalkMicButtonActivePreview() {
    ShoppingListTheme(darkTheme = false) {
        Row {
            HoldToTalkMicButton(
                isListening = true,
                onPressStart = {},
                onPressEnd = {}
            )
        }
    }
}
