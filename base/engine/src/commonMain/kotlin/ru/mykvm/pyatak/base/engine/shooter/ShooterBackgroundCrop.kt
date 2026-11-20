package ru.mykvm.pyatak.base.engine.shooter

import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize

fun DrawScope.shooterBackgroundCrop(background: ImageBitmap) {
    val screenW = size.width
    val screenH = size.height
    val imgW = background.width.toFloat()
    val imgH = background.height.toFloat()

    val scale = maxOf(screenW / imgW, screenH / imgH)

    val scaledW = (imgW * scale).toInt()
    val scaledH = (imgH * scale).toInt()

    val offsetX = ((screenW - scaledW) / 2f).toInt()
    val offsetY = ((screenH - scaledH) / 2f).toInt()

    drawImage(
        image = background,
        dstOffset = IntOffset(offsetX, offsetY),
        dstSize = IntSize(scaledW, scaledH)
    )
}