package ru.mykvm.pyatak.base.engine.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RichTooltip
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.rememberTooltipState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import ru.mykvm.pyatak.base.engine.ComposeResources.Res
import ru.mykvm.pyatak.base.engine.ComposeResources.bodyCell
import ru.mykvm.pyatak.base.engine.ComposeResources.bootsCell
import ru.mykvm.pyatak.base.engine.ComposeResources.doll
import ru.mykvm.pyatak.base.engine.ComposeResources.headCell
import ru.mykvm.pyatak.base.engine.ComposeResources.weaponCell
import ru.mykvm.pyatak.base.engine.model.EquipmentSlotType
import ru.mykvm.pyatak.base.engine.model.GameItem
import ru.mykvm.pyatak.base.engine.utils.rememberSafeTooltipPositionProvider

@Composable
fun CharacterDoll(
    modifier: Modifier = Modifier,
    headItem: GameItem.Equipment? = null,
    bodyItem: GameItem.Equipment? = null,
    bootsItem: GameItem.Equipment? = null,
    weaponItem: GameItem.Equipment? = null,
    onSlotClick: (EquipmentSlotType) -> Unit = {},
    onUnequipClick: (GameItem.Equipment) -> Unit = {}
) {
    val dollAspectRatio = 680f / 1024f

    BoxWithConstraints(
        modifier = modifier,
        contentAlignment = Alignment.CenterStart
    ) {
        val (w, h) = if (maxWidth / maxHeight > dollAspectRatio) {
            val fittedHeight = maxHeight
            val fittedWidth = fittedHeight * dollAspectRatio
            fittedWidth to fittedHeight
        } else {
            val fittedWidth = maxWidth
            val fittedHeight = fittedWidth / dollAspectRatio
            fittedWidth to fittedHeight
        }

        Box(modifier = Modifier.size(width = w, height = h)) {
            // 1. Фоновый силуэт
            Image(
                painter = painterResource(Res.drawable.doll),
                contentDescription = "Character silhouette",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.FillBounds
            )

            // 2. Голова
            EquipmentSlot(
                frameRes = Res.drawable.headCell,
                item = headItem,
                width = w * 0.14f,
                height = w * 0.14f,
                offsetX = w * 0.43f,
                offsetY = h * 0.145f,
                onEmptyClick = { onSlotClick(EquipmentSlotType.HEAD) },
                onUnequipClick = onUnequipClick
            )

            // 3. Тело
            EquipmentSlot(
                frameRes = Res.drawable.bodyCell,
                item = bodyItem,
                width = w * 0.23f,
                height = w * 0.255f,
                offsetX = w * 0.385f,
                offsetY = h * 0.285f,
                onEmptyClick = { onSlotClick(EquipmentSlotType.BODY) },
                onUnequipClick = onUnequipClick
            )

            // 4. Обувь
            EquipmentSlot(
                frameRes = Res.drawable.bootsCell,
                item = bootsItem,
                width = w * 0.21f,
                height = w * 0.25f,
                offsetX = w * 0.395f,
                offsetY = h * 0.545f,
                onEmptyClick = { onSlotClick(EquipmentSlotType.BOOTS) },
                onUnequipClick = onUnequipClick
            )

            // 5. Ячейка оружия (справа от руки)
            EquipmentSlot(
                frameRes = Res.drawable.weaponCell,
                item = weaponItem,
                width = w * 0.18f,
                height = w * 0.38f,
                offsetX = w * 0.69f,
                offsetY = h * 0.28f,
                onEmptyClick = { onSlotClick(EquipmentSlotType.WEAPON) },
                onUnequipClick = onUnequipClick
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun EquipmentSlot(
    frameRes: DrawableResource,
    item: GameItem.Equipment?,
    width: Dp,
    height: Dp,
    offsetX: Dp,
    offsetY: Dp,
    onEmptyClick: () -> Unit,
    onUnequipClick: (GameItem.Equipment) -> Unit
) {
    val slotModifier = Modifier
        .offset(x = offsetX, y = offsetY)
        .size(width = width, height = height)

    if (item != null) {
        val tooltipState = rememberTooltipState(isPersistent = true)
        val scope = rememberCoroutineScope()

        TooltipBox(
            positionProvider = rememberSafeTooltipPositionProvider(
                spacingBetweenTooltipAndAnchor = 8.dp,
                bottomMargin = 20.dp
            ),
            tooltip = {
                RichTooltip(
                    shape = RoundedCornerShape(12.dp),
                    title = {
                        Text(
                            text = item.name,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                    },
                    action = {
                        OutlinedButton(
                            onClick = {
                                scope.launch { tooltipState.dismiss() }
                                onUnequipClick(item)
                            },
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                            modifier = Modifier.height(32.dp)
                        ) {
                            Text(
                                text = "Снять",
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                    }
                ) {
                    Text(
                        text = item.description,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.widthIn(max = 220.dp)
                    )
                }
            },
            state = tooltipState
        ) {
            Box(
                modifier = slotModifier
                    .pointerInput(item.id) {
                        awaitPointerEventScope {
                            while (true) {
                                val event = awaitPointerEvent()
                                if (event.type == PointerEventType.Enter) {
                                    scope.launch { tooltipState.show() }
                                }
                            }
                        }
                    }
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = { scope.launch { tooltipState.show() } }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(frameRes),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.FillBounds
                )
                Image(
                    painter = painterResource(item.iconEquipment),
                    contentDescription = item.name,
                    modifier = Modifier.fillMaxSize(0.72f),
                    contentScale = ContentScale.Fit
                )
            }
        }
    } else {
        // Пустой слот — без тултипа, просто реагирует на клик
        Box(
            modifier = slotModifier.clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onEmptyClick
            ),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(frameRes),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.FillBounds
            )
        }
    }
}
