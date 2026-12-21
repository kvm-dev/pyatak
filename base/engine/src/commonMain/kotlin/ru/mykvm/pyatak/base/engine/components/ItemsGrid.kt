package ru.mykvm.pyatak.base.engine.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RichTooltip
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.rememberTooltipState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource
import ru.mykvm.pyatak.base.engine.ComposeResources.Res
import ru.mykvm.pyatak.base.engine.ComposeResources.pyatakLogo
import ru.mykvm.pyatak.base.engine.model.GameItem
import ru.mykvm.pyatak.base.engine.utils.rememberSafeTooltipPositionProvider

@Composable
fun ItemsGrid(
    items: List<GameItem>,
    onItemClick: (GameItem) -> Unit = {},
    onEquipClick: (GameItem.Equipment) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val containerShape = RoundedCornerShape(16.dp)

    if (items.isEmpty()) {
        Box(
            modifier = modifier
                .clip(containerShape)
                .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.75f))
                .border(1.dp, MaterialTheme.colorScheme.outlineVariant, containerShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Рюкзак пуст",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        return
    }

    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 76.dp),
        modifier = modifier
            .clip(containerShape)
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.25f))
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, containerShape),
        contentPadding = PaddingValues(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(items, key = { it.id }) { item ->
            InventoryItemCell(
                item = item,
                onClick = { onItemClick(item) },
                onEquipClick = onEquipClick
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun InventoryItemCell(
    item: GameItem,
    onClick: () -> Unit,
    onEquipClick: (GameItem.Equipment) -> Unit
) {
    val tooltipState = rememberTooltipState(isPersistent = item is GameItem.Equipment)
    val scope = rememberCoroutineScope()
    val cellShape = RoundedCornerShape(12.dp)

    val count = when (item) {
        is GameItem.Quest -> item.count
        is GameItem.Trade -> item.count
        is GameItem.Equipment -> 1
    }

    TooltipBox(
        positionProvider = rememberSafeTooltipPositionProvider(
            spacingBetweenTooltipAndAnchor = 8.dp,
            bottomMargin = 20.dp // гарантированный отступ от нижней границы экрана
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
                action = if (item is GameItem.Equipment) {
                    {
                        Button(
                            onClick = {
                                scope.launch { tooltipState.dismiss() }
                                onEquipClick(item)
                            },
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                            modifier = Modifier.height(32.dp)
                        ) {
                            Text(
                                text = "Надеть",
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                    }
                } else null
            ) {
                Column(
                    modifier = Modifier.widthIn(max = 220.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = item.description,
                        style = MaterialTheme.typography.bodySmall
                    )
                    if (item is GameItem.Trade) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "Цена: ${item.price}",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold
                            )
                            Image(
                                painter = painterResource(Res.drawable.pyatakLogo),
                                contentDescription = "Пятак",
                                contentScale = ContentScale.Fit,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    }
                }
            }
        },
        state = tooltipState
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(cellShape)
                .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f))
                .border(1.dp, MaterialTheme.colorScheme.outlineVariant, cellShape)
                .pointerInput(item.id) {
                    awaitPointerEventScope {
                        while (true) {
                            val event = awaitPointerEvent()
                            when (event.type) {
                                PointerEventType.Enter -> scope.launch { tooltipState.show() }
                                PointerEventType.Exit -> {
                                    // Для обычных предметов закрываем при уводе курсора;
                                    // для экипировки оставляем открытой, чтобы можно было дотянуться курсором до кнопки
                                    if (item !is GameItem.Equipment) {
                                        tooltipState.dismiss()
                                    }
                                }
                            }
                        }
                    }
                }
                .clickable {
                    scope.launch { tooltipState.show() }
                    onClick()
                }
                .padding(6.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
            ) {
                Image(
                    painter = painterResource(item.icon),
                    contentDescription = item.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(8.dp))
                )

                if (count > 1) {
                    Text(
                        text = "x$count",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .clip(RoundedCornerShape(topStart = 6.dp, bottomEnd = 8.dp))
                            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.85f))
                            .padding(horizontal = 4.dp, vertical = 1.dp)
                    )
                }
            }

            Spacer(Modifier.height(4.dp))

            Text(
                text = item.name,
                style = MaterialTheme.typography.labelSmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}