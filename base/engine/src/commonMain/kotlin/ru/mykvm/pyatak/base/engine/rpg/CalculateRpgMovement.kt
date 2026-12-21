package ru.mykvm.pyatak.base.engine.rpg

import androidx.compose.ui.geometry.Offset
import ru.mykvm.pyatak.base.engine.model.RpgDirection
import kotlin.math.PI
import kotlin.math.atan2
import kotlin.math.hypot

fun calculateRpgMovement(
    inputVector: Offset,
    speed: Float,
    deltaTimeSeconds: Float
): Pair<Offset, RpgDirection?> {
    if (inputVector == Offset.Zero) return Pair(Offset.Zero, null)

    val length = hypot(inputVector.x, inputVector.y)
    val normalized = Offset(inputVector.x / length, inputVector.y / length)
    val deltaMove = Offset(
        x = normalized.x * speed * deltaTimeSeconds,
        y = normalized.y * speed * deltaTimeSeconds
    )

    val angle = atan2(normalized.y, normalized.x) * (180.0 / PI)

    val direction = when {
        angle >= -22.5 && angle < 22.5 -> RpgDirection.E
        angle in 22.5..<67.5 -> RpgDirection.SE
        angle in 67.5..<112.5 -> RpgDirection.S
        angle in 112.5..<157.5 -> RpgDirection.SW
        angle >= 157.5 || angle < -157.5 -> RpgDirection.W
        angle >= -157.5 && angle < -112.5 -> RpgDirection.NW
        angle >= -112.5 && angle < -67.5 -> RpgDirection.N
        else -> RpgDirection.NE
    }

    return Pair(deltaMove, direction)
}