package ru.mykvm.pyatak.base.engine.control

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.hypot

@Composable
fun RpgVirtualJoystick(
    modifier: Modifier = Modifier,
    size: Dp = 130.dp,
    onDirectionChanged: (Offset) -> Unit
) {
    var knobOffset by remember { mutableStateOf(Offset.Zero) }

    Canvas(
        modifier = modifier
            .size(size)
            .pointerInput(Unit) {
                val maxRadius = size.toPx() / 2f
                val knobRadius = maxRadius * 0.38f
                val maxTravel = maxRadius - knobRadius

                detectDragGestures(
                    onDragEnd = {
                        knobOffset = Offset.Zero
                        onDirectionChanged(Offset.Zero)
                    },
                    onDragCancel = {
                        knobOffset = Offset.Zero
                        onDirectionChanged(Offset.Zero)
                    },
                    onDrag = { change, dragAmount ->
                        change.consume()
                        val newX = knobOffset.x + dragAmount.x
                        val newY = knobOffset.y + dragAmount.y
                        val distance = hypot(newX, newY)

                        knobOffset = if (distance <= maxTravel) {
                            Offset(newX, newY)
                        } else {
                            Offset(
                                x = (newX / distance) * maxTravel,
                                y = (newY / distance) * maxTravel
                            )
                        }

                        val normalized = if (distance > maxTravel * 0.15f) {
                            Offset(knobOffset.x / maxTravel, knobOffset.y / maxTravel)
                        } else {
                            Offset.Zero
                        }
                        onDirectionChanged(normalized)
                    }
                )
            }
    ) {
        val center = Offset(this.size.width / 2f, this.size.height / 2f)
        val outerRadius = this.size.width / 2f
        val innerRadius = outerRadius * 0.38f

        // 1. Полупрозрачная серая база джойстика
        drawCircle(
            color = Color(0xFF6B7280).copy(alpha = 0.30f),
            radius = outerRadius,
            center = center
        )

        // 2. Тонкая серая обводка базы
        drawCircle(
            color = Color(0xFF374151).copy(alpha = 0.50f),
            radius = outerRadius,
            center = center,
            style = Stroke(width = 4f)
        )

        // 3. Серые полупрозрачные стрелочки (вверх, вниз, влево, вправо)
        val arrowDist = outerRadius * 0.76f
        val arrowSize = outerRadius * 0.11f
        val arrowColor = Color(0xFF374151).copy(alpha = 0.55f)
        val arrowStroke = Stroke(
            width = 4f,
            cap = StrokeCap.Round,
            join = StrokeJoin.Round
        )

        // Стрелка ВВЕРХ
        val upPath = Path().apply {
            moveTo(center.x - arrowSize, center.y - arrowDist + arrowSize)
            lineTo(center.x, center.y - arrowDist)
            lineTo(center.x + arrowSize, center.y - arrowDist + arrowSize)
        }
        drawPath(path = upPath, color = arrowColor, style = arrowStroke)

        // Стрелка ВНИЗ
        val downPath = Path().apply {
            moveTo(center.x - arrowSize, center.y + arrowDist - arrowSize)
            lineTo(center.x, center.y + arrowDist)
            lineTo(center.x + arrowSize, center.y + arrowDist - arrowSize)
        }
        drawPath(path = downPath, color = arrowColor, style = arrowStroke)

        // Стрелка ВЛЕВО
        val leftPath = Path().apply {
            moveTo(center.x - arrowDist + arrowSize, center.y - arrowSize)
            lineTo(center.x - arrowDist, center.y)
            lineTo(center.x - arrowDist + arrowSize, center.y + arrowSize)
        }
        drawPath(path = leftPath, color = arrowColor, style = arrowStroke)

        // Стрелка ВПРАВО
        val rightPath = Path().apply {
            moveTo(center.x + arrowDist - arrowSize, center.y - arrowSize)
            lineTo(center.x + arrowDist, center.y)
            lineTo(center.x + arrowDist - arrowSize, center.y + arrowSize)
        }
        drawPath(path = rightPath, color = arrowColor, style = arrowStroke)

        // 4. Полупрозрачный серый стик (шляпка)
        val knobCenter = Offset(
            x = center.x + knobOffset.x,
            y = center.y + knobOffset.y
        )
        drawCircle(
            color = Color(0xFF4B5563).copy(alpha = 0.65f),
            radius = innerRadius,
            center = knobCenter
        )
        drawCircle(
            color = Color(0xFF1F2937).copy(alpha = 0.55f),
            radius = innerRadius,
            center = knobCenter,
            style = Stroke(width = 3f)
        )
    }
}