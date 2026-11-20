package ru.mykvm.pyatak.base.engine.shooter

import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize

fun DrawScope.shooterSpritePlayer(
    spriteSheet: ImageBitmap,
    frameIndex: Int,
    columns: Int,
    rows: Int,
    dstOffset: IntOffset,
    dstSize: IntSize
) {
    val frameWidth = spriteSheet.width / columns
    val frameHeight = spriteSheet.height / rows

    val column = frameIndex % columns
    val row = frameIndex / columns

    drawImage(
        image = spriteSheet,
        srcOffset = IntOffset(
            x = column * frameWidth,
            y = row * frameHeight
        ),
        srcSize = IntSize(width = frameWidth, height = frameHeight),
        dstOffset = dstOffset,
        dstSize = dstSize
    )
}