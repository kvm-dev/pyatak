package ru.mykvm.pyatak.base.engine.rpg

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import ru.mykvm.pyatak.base.engine.model.RpgTileType
import kotlin.math.sin


fun DrawScope.drawDesertTile(
    tile: RpgTileType,
    col: Int,
    row: Int,
    x: Float,
    y: Float,
    tileSize: Float,
    timeSeconds: Float = 0f
) {
    val baseBg = when (tile) {
        RpgTileType.ROAD -> Color(0xFFC8A165)
        else -> Color(0xFFE6C280)
    }
    drawRect(
        color = baseBg,
        topLeft = Offset(x, y),
        size = Size(tileSize + 1f, tileSize + 1f)
    )

    when (tile) {
        RpgTileType.SAND,
        RpgTileType.HOUSE,
        RpgTileType.POLICE,
        RpgTileType.HOSPITAL,
        RpgTileType.OBSERVATORY,
        RpgTileType.MAYOR,
        RpgTileType.ARMY,
        RpgTileType.FACTORY -> {
            if (tile == RpgTileType.SAND) {
                val dunePath = Path().apply {
                    moveTo(x + tileSize * 0.1f, y + tileSize * 0.35f)
                    quadraticTo(
                        x + tileSize * 0.5f, y + tileSize * 0.25f,
                        x + tileSize * 0.9f, y + tileSize * 0.38f
                    )
                }
                drawPath(
                    path = dunePath,
                    color = Color(0xFFD9B166),
                    style = Stroke(width = 2.5f)
                )
                drawCircle(
                    color = Color(0xFFC99E57),
                    radius = tileSize * 0.035f,
                    center = Offset(x + tileSize * 0.72f, y + tileSize * 0.75f)
                )
            }
        }

        RpgTileType.SPHINX -> {
            // Отрисовывается целиком поверх тайлов в RpgGameScreen
        }

        RpgTileType.DOOR -> {
            drawRoundRect(
                color = Color(0xFFC29B61),
                topLeft = Offset(x + tileSize * 0.12f, y + tileSize * 0.55f),
                size = Size(tileSize * 0.76f, tileSize * 0.45f),
                cornerRadius = CornerRadius(8f, 8f)
            )
        }

        RpgTileType.ROAD -> {
            drawRect(
                color = Color(0xFFB58C50),
                topLeft = Offset(x + tileSize * 0.08f, y + tileSize * 0.08f),
                size = Size(tileSize * 0.84f, tileSize * 0.84f)
            )
            val stoneColor = Color(0xFFA37B43)
            drawRoundRect(
                color = stoneColor,
                topLeft = Offset(x + tileSize * 0.18f, y + tileSize * 0.2f),
                size = Size(tileSize * 0.26f, tileSize * 0.2f),
                cornerRadius = CornerRadius(6f, 6f)
            )
            drawRoundRect(
                color = stoneColor,
                topLeft = Offset(x + tileSize * 0.55f, y + tileSize * 0.52f),
                size = Size(tileSize * 0.28f, tileSize * 0.22f),
                cornerRadius = CornerRadius(6f, 6f)
            )
        }

        RpgTileType.WALL -> {
            drawRect(
                color = Color.Black.copy(alpha = 0.22f),
                topLeft = Offset(x + tileSize * 0.06f, y + tileSize * 0.85f),
                size = Size(tileSize, tileSize * 0.22f)
            )
            drawRect(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFFC97B42), Color(0xFFA65A26)),
                    startY = y,
                    endY = y + tileSize
                ),
                topLeft = Offset(x, y),
                size = Size(tileSize + 1f, tileSize + 1f)
            )
            drawRect(
                color = Color(0xFF7C3F16),
                topLeft = Offset(x, y + tileSize * 0.82f),
                size = Size(tileSize + 1f, tileSize * 0.18f)
            )
        }

        RpgTileType.PALM -> {
            drawOval(
                color = Color.Black.copy(alpha = 0.2f),
                topLeft = Offset(x + tileSize * 0.25f, y + tileSize * 0.68f),
                size = Size(tileSize * 0.65f, tileSize * 0.28f)
            )
            drawRoundRect(
                color = Color(0xFF78350F),
                topLeft = Offset(x + tileSize * 0.43f, y + tileSize * 0.38f),
                size = Size(tileSize * 0.14f, tileSize * 0.45f),
                cornerRadius = CornerRadius(6f, 6f)
            )
            val leafCenters = listOf(
                Offset(x + tileSize * 0.30f, y + tileSize * 0.34f),
                Offset(x + tileSize * 0.70f, y + tileSize * 0.34f),
                Offset(x + tileSize * 0.35f, y + tileSize * 0.22f),
                Offset(x + tileSize * 0.65f, y + tileSize * 0.22f),
                Offset(x + tileSize * 0.50f, y + tileSize * 0.38f)
            )
            leafCenters.forEach { pt ->
                drawCircle(color = Color(0xFF15803D), radius = tileSize * 0.22f, center = pt)
            }
            drawCircle(
                color = Color(0xFF22C55E),
                radius = tileSize * 0.18f,
                center = Offset(x + tileSize * 0.50f, y + tileSize * 0.26f)
            )
        }

        RpgTileType.MARKET -> {
            drawRect(
                color = Color.Black.copy(alpha = 0.22f),
                topLeft = Offset(x + tileSize * 0.12f, y + tileSize * 0.78f),
                size = Size(tileSize * 0.82f, tileSize * 0.18f)
            )
            drawRect(
                color = Color(0xFF78350F),
                topLeft = Offset(x + tileSize * 0.12f, y + tileSize * 0.62f),
                size = Size(tileSize * 0.76f, tileSize * 0.24f)
            )
            drawCircle(
                color = Color(0xFFF59E0B),
                radius = tileSize * 0.08f,
                center = Offset(x + tileSize * 0.30f, y + tileSize * 0.72f)
            )
            drawCircle(
                color = Color(0xFFEF4444),
                radius = tileSize * 0.08f,
                center = Offset(x + tileSize * 0.50f, y + tileSize * 0.72f)
            )
            drawCircle(
                color = Color(0xFF10B981),
                radius = tileSize * 0.08f,
                center = Offset(x + tileSize * 0.70f, y + tileSize * 0.72f)
            )
            drawRoundRect(
                color = Color(0xFFB91C1C),
                topLeft = Offset(x + tileSize * 0.08f, y + tileSize * 0.12f),
                size = Size(tileSize * 0.84f, tileSize * 0.52f),
                cornerRadius = CornerRadius(8f, 8f)
            )
            val stripeWidth = tileSize * 0.16f
            drawRect(
                color = Color(0xFFFEF3C7),
                topLeft = Offset(x + tileSize * 0.24f, y + tileSize * 0.12f),
                size = Size(stripeWidth, tileSize * 0.52f)
            )
            drawRect(
                color = Color(0xFFFEF3C7),
                topLeft = Offset(x + tileSize * 0.58f, y + tileSize * 0.12f),
                size = Size(stripeWidth, tileSize * 0.52f)
            )
            drawRect(
                color = Color(0xFF7F1D1D),
                topLeft = Offset(x + tileSize * 0.08f, y + tileSize * 0.58f),
                size = Size(tileSize * 0.84f, tileSize * 0.07f)
            )
        }
    }
}

 fun DrawScope.drawPigSphinxStatue(
    x: Float,
    y: Float,
    width: Float,
    height: Float
) {
    val stoneLight = Color(0xFFE7B973)
    val stoneMid = Color(0xFFC68E45)
    val stoneDark = Color(0xFF966427)
    val stoneOutline = Color(0xFF6B4416)
    val gold = Color(0xFFFBBF24)
    val lapisBlue = Color(0xFF1E3A8A)
    val pigPink = Color(0xFFF4A4B0)
    val pigPinkDark = Color(0xFFD97789)

    // 1. Тень от монумента на песке
    drawOval(
        color = Color.Black.copy(alpha = 0.24f),
        topLeft = Offset(x + width * 0.04f, y + height * 0.76f),
        size = Size(width * 0.94f, height * 0.24f)
    )

    // 2. Каменный постамент (плита основания)
    drawRoundRect(
        color = stoneDark,
        topLeft = Offset(x + width * 0.06f, y + height * 0.72f),
        size = Size(width * 0.88f, height * 0.22f),
        cornerRadius = CornerRadius(14f, 14f)
    )
    drawRoundRect(
        brush = Brush.verticalGradient(
            colors = listOf(stoneLight, stoneMid),
            startY = y + height * 0.68f,
            endY = y + height * 0.86f
        ),
        topLeft = Offset(x + width * 0.08f, y + height * 0.68f),
        size = Size(width * 0.84f, height * 0.18f),
        cornerRadius = CornerRadius(12f, 12f)
    )
    // Декоративные каменные блоки на постаменте
    for (i in 1..5) {
        val bx = x + width * (0.08f + i * 0.14f)
        drawLine(
            color = stoneDark.copy(alpha = 0.5f),
            start = Offset(bx, y + height * 0.69f),
            end = Offset(bx, y + height * 0.85f),
            strokeWidth = 2.5f
        )
    }

    // 3. Хвост-закорючка сзади (справа)
    val tailPath = Path().apply {
        moveTo(x + width * 0.84f, y + height * 0.54f)
        cubicTo(
            x + width * 0.94f, y + height * 0.44f,
            x + width * 0.92f, y + height * 0.34f,
            x + width * 0.86f, y + height * 0.40f
        )
        cubicTo(
            x + width * 0.82f, y + height * 0.44f,
            x + width * 0.88f, y + height * 0.52f,
            x + width * 0.93f, y + height * 0.48f
        )
    }
    drawPath(
        path = tailPath,
        color = stoneDark,
        style = Stroke(width = 7f, cap = StrokeCap.Round)
    )

    // 4. Лежащее тело сфинкса (справа налево)
    drawRoundRect(
        brush = Brush.verticalGradient(
            colors = listOf(stoneLight, stoneMid, stoneDark),
            startY = y + height * 0.36f,
            endY = y + height * 0.74f
        ),
        topLeft = Offset(x + width * 0.32f, y + height * 0.38f),
        size = Size(width * 0.53f, height * 0.36f),
        cornerRadius = CornerRadius(48f, 48f)
    )
    drawRoundRect(
        color = stoneOutline,
        topLeft = Offset(x + width * 0.32f, y + height * 0.38f),
        size = Size(width * 0.53f, height * 0.36f),
        cornerRadius = CornerRadius(48f, 48f),
        style = Stroke(width = 2.5f)
    )

    // Заднее бедро (рельеф)
    drawOval(
        color = stoneMid,
        topLeft = Offset(x + width * 0.64f, y + height * 0.44f),
        size = Size(width * 0.21f, height * 0.28f)
    )
    drawOval(
        color = stoneDark.copy(alpha = 0.6f),
        topLeft = Offset(x + width * 0.64f, y + height * 0.44f),
        size = Size(width * 0.21f, height * 0.28f),
        style = Stroke(width = 2.5f)
    )

    // 5. Вытянутые вперёд передние лапы (влево)
    // Дальняя лапа
    drawRoundRect(
        color = stoneDark,
        topLeft = Offset(x + width * 0.12f, y + height * 0.58f),
        size = Size(width * 0.28f, height * 0.13f),
        cornerRadius = CornerRadius(18f, 18f)
    )
    // Ближняя лапа
    drawRoundRect(
        brush = Brush.verticalGradient(
            colors = listOf(stoneLight, stoneMid),
            startY = y + height * 0.61f,
            endY = y + height * 0.76f
        ),
        topLeft = Offset(x + width * 0.10f, y + height * 0.62f),
        size = Size(width * 0.32f, height * 0.14f),
        cornerRadius = CornerRadius(20f, 20f)
    )
    drawRoundRect(
        color = stoneOutline,
        topLeft = Offset(x + width * 0.10f, y + height * 0.62f),
        size = Size(width * 0.32f, height * 0.14f),
        cornerRadius = CornerRadius(20f, 20f),
        style = Stroke(width = 2f)
    )

    // 6. Египетский головной убор (Немес)
    val nemesPath = Path().apply {
        moveTo(x + width * 0.23f, y + height * 0.12f)
        lineTo(x + width * 0.44f, y + height * 0.12f)
        lineTo(x + width * 0.50f, y + height * 0.56f)
        lineTo(x + width * 0.38f, y + height * 0.62f)
        lineTo(x + width * 0.20f, y + height * 0.56f)
        close()
    }
    drawPath(path = nemesPath, color = gold)
    drawPath(path = nemesPath, color = stoneOutline, style = Stroke(width = 2.5f))

    // Синие полоски на немесе
    for (i in 0..3) {
        val sy = y + height * (0.20f + i * 0.09f)
        drawLine(
            color = lapisBlue,
            start = Offset(x + width * 0.22f, sy),
            end = Offset(x + width * 0.46f, sy),
            strokeWidth = 4.5f
        )
    }

    // 7. Свиные ушки сверху
    val leftEar = Path().apply {
        moveTo(x + width * 0.24f, y + height * 0.16f)
        quadraticTo(x + width * 0.18f, y + height * 0.02f, x + width * 0.28f, y + height * 0.06f)
        quadraticTo(x + width * 0.31f, y + height * 0.11f, x + width * 0.29f, y + height * 0.16f)
        close()
    }
    drawPath(path = leftEar, color = pigPink)
    drawPath(path = leftEar, color = stoneOutline, style = Stroke(width = 2f))

    val rightEar = Path().apply {
        moveTo(x + width * 0.36f, y + height * 0.16f)
        quadraticTo(x + width * 0.38f, y + height * 0.02f, x + width * 0.46f, y + height * 0.07f)
        quadraticTo(x + width * 0.45f, y + height * 0.13f, x + width * 0.41f, y + height * 0.16f)
        close()
    }
    drawPath(path = rightEar, color = pigPink)
    drawPath(path = rightEar, color = stoneOutline, style = Stroke(width = 2f))

    // 8. Голова свинки
    drawOval(
        brush = Brush.verticalGradient(
            colors = listOf(stoneLight, stoneMid),
            startY = y + height * 0.14f,
            endY = y + height * 0.50f
        ),
        topLeft = Offset(x + width * 0.22f, y + height * 0.14f),
        size = Size(width * 0.21f, height * 0.36f)
    )
    drawOval(
        color = stoneOutline,
        topLeft = Offset(x + width * 0.22f, y + height * 0.14f),
        size = Size(width * 0.21f, height * 0.36f),
        style = Stroke(width = 2.5f)
    )

    // Золотой урей (кобра-символ на лбу)
    drawCircle(
        color = gold,
        radius = height * 0.03f,
        center = Offset(x + width * 0.30f, y + height * 0.16f)
    )

    // Глаза сфинкса
    drawCircle(
        color = Color(0xFF1E293B),
        radius = height * 0.024f,
        center = Offset(x + width * 0.27f, y + height * 0.27f)
    )
    drawCircle(
        color = Color(0xFF1E293B),
        radius = height * 0.024f,
        center = Offset(x + width * 0.35f, y + height * 0.27f)
    )

    // 9. Фирменный пятачок свинки
    drawOval(
        color = pigPink,
        topLeft = Offset(x + width * 0.24f, y + height * 0.31f),
        size = Size(width * 0.12f, height * 0.13f)
    )
    drawOval(
        color = pigPinkDark,
        topLeft = Offset(x + width * 0.24f, y + height * 0.31f),
        size = Size(width * 0.12f, height * 0.13f),
        style = Stroke(width = 2.5f)
    )
    // Ноздри
    drawOval(
        color = Color(0xFF702435),
        topLeft = Offset(x + width * 0.27f, y + height * 0.35f),
        size = Size(width * 0.02f, height * 0.05f)
    )
    drawOval(
        color = Color(0xFF702435),
        topLeft = Offset(x + width * 0.31f, y + height * 0.35f),
        size = Size(width * 0.02f, height * 0.05f)
    )
}