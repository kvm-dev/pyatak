package ru.mykvm.pyatak.base.engine.rpg

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import ru.mykvm.pyatak.base.engine.model.RpgNpcState

data class RpgWorldDecorBounds(
    val oasisLeft: Float,
    val oasisTop: Float,
    val oasisWidth: Float,
    val oasisHeight: Float,
    val oasisCollisionRect: Rect,
    val mineLeft: Float,
    val mineTop: Float,
    val mineWidth: Float,
    val mineHeight: Float,
    val mineCollisionRect: Rect
)

fun createWorldDecorBounds(tileSizePx: Float): RpgWorldDecorBounds {
    val oasisLeft = 31f * tileSizePx
    val oasisTop = 1.5f * tileSizePx
    val oasisWidth = 5f * tileSizePx
    val oasisHeight = 3.75f * tileSizePx

    val mineLeft = 1.2f * tileSizePx
    val mineTop = 19.5f * tileSizePx
    val mineWidth = 4f * tileSizePx
    val mineHeight = 3f * tileSizePx

    return RpgWorldDecorBounds(
        oasisLeft = oasisLeft,
        oasisTop = oasisTop,
        oasisWidth = oasisWidth,
        oasisHeight = oasisHeight,
        oasisCollisionRect = Rect(
            left = oasisLeft + oasisWidth * 0.28f,
            top = oasisTop + oasisHeight * 0.30f,
            right = oasisLeft + oasisWidth * 0.72f,
            bottom = oasisTop + oasisHeight * 0.72f
        ),
        mineLeft = mineLeft,
        mineTop = mineTop,
        mineWidth = mineWidth,
        mineHeight = mineHeight,
        mineCollisionRect = Rect(
            left = mineLeft + mineWidth * 0.12f,
            top = mineTop + mineHeight * 0.25f,
            right = mineLeft + mineWidth * 0.75f,
            bottom = mineTop + mineHeight * 0.75f
        )
    )
}

fun isCollidingWithStaticOrMovingNpc(
    currentPos: Offset,
    candidatePos: Offset,
    charWidthPx: Float,
    charHeightPx: Float,
    npcs: List<RpgNpcState>
): Boolean {
    fun footRect(pos: Offset) = Rect(
        left = pos.x + charWidthPx * 0.25f,
        top = pos.y + charHeightPx * 0.65f,
        right = pos.x + charWidthPx * 0.75f,
        bottom = pos.y + charHeightPx * 0.95f
    )

    val currentRect = footRect(currentPos)
    val nextRect = footRect(candidatePos)

    return npcs.any { npc ->
        val npcRect = footRect(npc.position)
        val overlapsNext = nextRect.overlaps(npcRect)
        val alreadyOverlapping = currentRect.overlaps(npcRect)
        overlapsNext && !alreadyOverlapping
    }
}

fun DrawScope.drawNpcSpeechBubble(
    textMeasurer: TextMeasurer,
    text: String,
    anchorCenterX: Float,
    anchorTopY: Float,
    tileSizePx: Float
) {
    val style = TextStyle(
        color = Color(0xFF2B2118),
        fontSize = 11.sp,
        fontWeight = FontWeight.Medium
    )
    val layoutResult = textMeasurer.measure(text, style = style)
    val padH = tileSizePx * 0.28f
    val padV = tileSizePx * 0.16f
    val radius = tileSizePx * 0.24f
    val bubbleW = layoutResult.size.width + padH * 2
    val bubbleH = layoutResult.size.height + padV * 2
    val left = anchorCenterX - bubbleW / 2f
    val top = anchorTopY - bubbleH

    drawRoundRect(
        color = Color(0xFFFFFBF2),
        topLeft = Offset(left, top),
        size = Size(bubbleW, bubbleH),
        cornerRadius = CornerRadius(radius, radius)
    )
    drawRoundRect(
        color = Color(0xFF8C6D46),
        topLeft = Offset(left, top),
        size = Size(bubbleW, bubbleH),
        cornerRadius = CornerRadius(radius, radius),
        style = Stroke(width = (tileSizePx * 0.04f).coerceAtLeast(1.5f))
    )
    drawText(
        textLayoutResult = layoutResult,
        topLeft = Offset(left + padH, top + padV)
    )
}

fun DrawScope.drawMiniRacetrack(
    topLeft: Offset,
    widthPx: Float,
    heightPx: Float,
    charWidthPx: Float,
    charHeightPx: Float,
    tileSizePx: Float
) {
    val trackLeft = topLeft.x + charWidthPx * 0.5f
    val trackTop = topLeft.y + charHeightPx * 0.85f
    val trackW = widthPx
    val trackH = heightPx
    val roadWidth = tileSizePx * 0.72f
    val cornerRadius = CornerRadius(tileSizePx * 0.45f, tileSizePx * 0.45f)

    drawRoundRect(
        color = Color(0xFFD9534F),
        topLeft = Offset(trackLeft - roadWidth * 0.62f, trackTop - roadWidth * 0.62f),
        size = Size(trackW + roadWidth * 1.24f, trackH + roadWidth * 1.24f),
        cornerRadius = cornerRadius
    )
    drawRoundRect(
        color = Color(0xFFF7F7F7),
        topLeft = Offset(trackLeft - roadWidth * 0.62f, trackTop - roadWidth * 0.62f),
        size = Size(trackW + roadWidth * 1.24f, trackH + roadWidth * 1.24f),
        cornerRadius = cornerRadius,
        style = Stroke(
            width = 4f,
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 12f), 0f)
        )
    )

    drawRoundRect(
        color = Color(0xFF454952),
        topLeft = Offset(trackLeft - roadWidth * 0.5f, trackTop - roadWidth * 0.5f),
        size = Size(trackW + roadWidth, trackH + roadWidth),
        cornerRadius = cornerRadius
    )

    drawRoundRect(
        color = Color(0xFFEAECEF).copy(alpha = 0.75f),
        topLeft = Offset(trackLeft, trackTop),
        size = Size(trackW, trackH),
        cornerRadius = CornerRadius(tileSizePx * 0.25f, tileSizePx * 0.25f),
        style = Stroke(
            width = 2.5f,
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
        )
    )

    val innerLeft = trackLeft + roadWidth * 0.5f
    val innerTop = trackTop + roadWidth * 0.5f
    val innerW = (trackW - roadWidth).coerceAtLeast(8f)
    val innerH = (trackH - roadWidth).coerceAtLeast(8f)
    drawRoundRect(
        color = Color(0xFFC29B61),
        topLeft = Offset(innerLeft, innerTop),
        size = Size(innerW, innerH),
        cornerRadius = CornerRadius(tileSizePx * 0.2f, tileSizePx * 0.2f)
    )

    val startX = trackLeft + trackW * 0.35f
    val startTopY = trackTop - roadWidth * 0.5f
    val cellSize = roadWidth / 4f
    for (row in 0 until 4) {
        for (col in 0 until 2) {
            val isWhite = (row + col) % 2 == 0
            drawRect(
                color = if (isWhite) Color.White else Color(0xFF1E1E1E),
                topLeft = Offset(startX + col * cellSize, startTopY + row * cellSize),
                size = Size(cellSize, cellSize)
            )
        }
    }
}