package ru.mykvm.pyatak.base.engine.rpg

import androidx.compose.ui.geometry.Offset

fun canMoveTo(
    targetPos: Offset,
    playerWidth: Float,
    playerHeight: Float,
    tileSizePx: Float
): Boolean {
    // Чуть расширяем хитбокс по ширине (0.18..0.82) и поднимаем верхнюю границу (0.58),
    // чтобы при диагональном движении у двери персонаж не заезжал под край стены
    val footLeft = targetPos.x + playerWidth * 0.18f
    val footRight = targetPos.x + playerWidth * 0.82f
    val footTop = targetPos.y + playerHeight * 0.58f
    val footBottom = targetPos.y + playerHeight * 0.95f

    val points = listOf(
        Offset(footLeft, footTop),
        Offset(footRight, footTop),
        Offset(footLeft, footBottom),
        Offset(footRight, footBottom)
    )

    return points.all { pt ->
        val col = (pt.x / tileSizePx).toInt()
        val row = (pt.y / tileSizePx).toInt()
        RpgDesertTownMap.getTile(col, row).isWalkable
    }
}