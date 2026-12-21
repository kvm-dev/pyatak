package ru.mykvm.pyatak.base.engine.utils

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.material.ripple.RippleAlpha
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.RippleConfiguration
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.PopupPositionProvider

inline fun Modifier.noRippleClickable(crossinline onClick: () -> Unit): Modifier = composed {
    clickable(
        indication = null,
        interactionSource = remember { MutableInteractionSource() }
    ) {
        onClick()
    }
}

fun Int.coerceInBox(min: Int, max: Int): Int =
    if (this < min) min else if (this > max) max else this

@OptIn(ExperimentalMaterial3Api::class)
val NoRippleConfiguration = RippleConfiguration(
    color = Color.Unspecified,
    rippleAlpha = RippleAlpha(0.0f,0.0f,0.0f,0.0f)
)

@Composable
fun rememberSafeTooltipPositionProvider(
    spacingBetweenTooltipAndAnchor: Dp = 8.dp,
    bottomMargin: Dp = 20.dp,
    screenEdgeMargin: Dp = 12.dp
): PopupPositionProvider {
    val density = LocalDensity.current
    return remember(density, spacingBetweenTooltipAndAnchor, bottomMargin, screenEdgeMargin) {
        val spacingPx = with(density) { spacingBetweenTooltipAndAnchor.roundToPx() }
        val bottomMarginPx = with(density) { bottomMargin.roundToPx() }
        val edgeMarginPx = with(density) { screenEdgeMargin.roundToPx() }

        object : PopupPositionProvider {
            override fun calculatePosition(
                anchorBounds: IntRect,
                windowSize: IntSize,
                layoutDirection: LayoutDirection,
                popupContentSize: IntSize
            ): IntOffset {
                // По горизонтали: центрируем по ячейке, но не даём вылезти за левый/правый край экрана
                val centeredX = anchorBounds.left + (anchorBounds.width - popupContentSize.width) / 2
                val maxX = (windowSize.width - popupContentSize.width - edgeMarginPx).coerceAtLeast(edgeMarginPx)
                val x = centeredX.coerceIn(edgeMarginPx, maxX)

                // По вертикали: сначала пробуем разместить НАД ячейкой
                val aboveY = anchorBounds.top - popupContentSize.height - spacingPx
                val belowY = anchorBounds.bottom + spacingPx

                val rawY = if (aboveY >= edgeMarginPx) {
                    aboveY
                } else {
                    belowY
                }

                // Жёстко ограничиваем снизу с учётом обязательного bottomMargin
                val maxY = (windowSize.height - popupContentSize.height - bottomMarginPx)
                    .coerceAtLeast(edgeMarginPx)
                val y = rawY.coerceIn(edgeMarginPx, maxY)

                return IntOffset(x, y)
            }
        }
    }
}