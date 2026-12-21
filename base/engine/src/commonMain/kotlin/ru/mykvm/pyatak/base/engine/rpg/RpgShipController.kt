package ru.mykvm.pyatak.base.engine.rpg

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize

enum class ShipPhase {
    LANDING,
    PARKED,
    TAKEOFF
}

data class RpgStarShipState(
    val left: Float,
    val hoverTop: Float,
    val width: Float,
    val height: Float,
    val phase: ShipPhase = ShipPhase.LANDING,
    val offsetY: Float = 0f,
    val delayTimer: Float = 0.65f,
    val currentFrame: Int = 0
) {
    val cols: Int = 5
    val rows: Int = 5
    val totalFrames: Int = 25

    val exitPosition: Offset
        get() = Offset(
            x = left + width * 0.72f,
            y = hoverTop + height * 0.68f
        )

    val collisionRect: Rect
        get() = Rect(
            left = left + width * 0.16f,
            top = hoverTop + height * 0.22f,
            right = left + width * 0.80f,
            bottom = hoverTop + height * 0.76f
        )

    val focusCenter: Offset
        get() = Offset(left + width / 2f, hoverTop + height / 2f)
}

fun createInitialStarShipState(tileSizePx: Float): RpgStarShipState {
    return RpgStarShipState(
        left = 13.5f * tileSizePx,
        hoverTop = 1.8f * tileSizePx,
        width = 4.6f * tileSizePx,
        height = 4.6f * tileSizePx,
        phase = ShipPhase.LANDING,
        offsetY = -6.5f * tileSizePx,
        delayTimer = 0.65f
    )
}

fun updateStarShipState(
    state: RpgStarShipState,
    tileSizePx: Float,
    dt: Float,
    advanceFrame: Boolean,
    onLanded: () -> Unit,
    onDeparted: () -> Unit
): RpgStarShipState {
    val nextFrame = if (advanceFrame) (state.currentFrame + 1) % state.totalFrames else state.currentFrame

    return when (state.phase) {
        ShipPhase.LANDING -> {
            if (state.offsetY < 0f) {
                val descendSpeed = tileSizePx * 2.8f
                state.copy(
                    offsetY = (state.offsetY + descendSpeed * dt).coerceAtMost(0f),
                    currentFrame = nextFrame
                )
            } else if (state.delayTimer > 0f) {
                state.copy(
                    delayTimer = state.delayTimer - dt,
                    currentFrame = nextFrame
                )
            } else {
                onLanded()
                state.copy(
                    phase = ShipPhase.PARKED,
                    currentFrame = nextFrame
                )
            }
        }

        ShipPhase.PARKED -> state.copy(currentFrame = nextFrame)

        ShipPhase.TAKEOFF -> {
            if (state.delayTimer > 0f) {
                state.copy(
                    delayTimer = state.delayTimer - dt,
                    currentFrame = nextFrame
                )
            } else {
                val ascendSpeed = tileSizePx * 3.4f
                val nextOffsetY = state.offsetY - ascendSpeed * dt
                if (nextOffsetY <= -7f * tileSizePx) {
                    onDeparted()
                }
                state.copy(
                    offsetY = nextOffsetY,
                    currentFrame = nextFrame
                )
            }
        }
    }
}

fun DrawScope.drawStarShipShadow(
    state: RpgStarShipState,
    tileSizePx: Float
) {
    val altitudeProgress = (1f - (-state.offsetY / (6.5f * tileSizePx))).coerceIn(0f, 1f)
    if (altitudeProgress > 0.05f) {
        drawOval(
            color = Color.Black.copy(alpha = 0.28f * altitudeProgress),
            topLeft = Offset(
                state.left + state.width * 0.16f,
                state.hoverTop + state.height * 0.66f
            ),
            size = Size(
                state.width * 0.68f * (1.15f - 0.15f * altitudeProgress),
                state.height * 0.22f * (1.15f - 0.15f * altitudeProgress)
            )
        )
    }
}

fun DrawScope.drawStarShipBody(
    bitmap: ImageBitmap,
    state: RpgStarShipState
) {
    val currentTop = state.hoverTop + state.offsetY
    val frameW = bitmap.width / state.cols
    val frameH = bitmap.height / state.rows
    val fCol = state.currentFrame % state.cols
    val fRow = state.currentFrame / state.cols

    drawImage(
        image = bitmap,
        srcOffset = IntOffset(fCol * frameW, fRow * frameH),
        srcSize = IntSize(frameW, frameH),
        dstOffset = IntOffset(state.left.toInt(), currentTop.toInt()),
        dstSize = IntSize(state.width.toInt(), state.height.toInt()),
        filterQuality = FilterQuality.None
    )
}