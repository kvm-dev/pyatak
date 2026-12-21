package ru.mykvm.pyatak.base.engine.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource
import ru.mykvm.pyatak.base.engine.ComposeResources.Res
import ru.mykvm.pyatak.base.engine.ComposeResources.inventoryBackground
import ru.mykvm.pyatak.base.engine.ComposeResources.pyatakLogo
import ru.mykvm.pyatak.base.engine.CrewSection
import ru.mykvm.pyatak.base.engine.model.Character
import ru.mykvm.pyatak.base.engine.model.Crew
import ru.mykvm.pyatak.base.engine.model.EquipmentSlotType
import ru.mykvm.pyatak.base.engine.model.GameItem

@Composable
fun CharacterScreen(
    character: Character,
    crew: Crew,
    items: List<GameItem>,
    headItem: GameItem.Equipment? = null,
    bodyItem: GameItem.Equipment? = null,
    bootsItem: GameItem.Equipment? = null,
    weaponItem: GameItem.Equipment? = null,
    onSlotClick: (EquipmentSlotType) -> Unit = {},
    onItemClick: (GameItem) -> Unit = {},
    onEquipClick: (GameItem.Equipment) -> Unit = {},
    onUnequipClick: (GameItem.Equipment) -> Unit = {},
    onClose: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.fillMaxSize()) {
        // 1. Фоновая картинка на весь экран
        Image(
            painter = painterResource(Res.drawable.inventoryBackground),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // 2. Лёгкое затемнение поверх фона
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.35f))
        )

        // 3. Основной интерфейс экрана
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 12.dp)
        ) {
            // Единая верхняя строка: Имя + Здоровье + Стамина + Пятаки + Кнопка закрыть (✕)
            Row(
                modifier = Modifier.align(Alignment.TopCenter),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = character.name,
                    color = Color.White,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f, fill = false)
                )

                HeaderStatPill(symbol = "❤️", value = character.hp)
                HeaderStatPill(symbol = "⚡", value = character.stamina)
                HeaderStatPill(
                    iconRes = Res.drawable.pyatakLogo,
                    value = character.money,
                    isHighlighted = true
                )

                // Кнопка закрыть в той же строке справа от монеток
                Box(
                    modifier = Modifier
                        .size(30.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.85f))
                        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, CircleShape)
                        .clickable(onClick = onClose),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "✕",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Основная горизонтальная сетка
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 46.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // 1. Левая и центральная часть (68%): Кукла во всю высоту + табличный рюкзак со скроллом
                Row(
                    modifier = Modifier
                        .weight(0.68f)
                        .fillMaxHeight(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CharacterDoll(
                        modifier = Modifier.fillMaxHeight(),
                        headItem = headItem,
                        bodyItem = bodyItem,
                        bootsItem = bootsItem,
                        weaponItem = weaponItem,
                        onSlotClick = onSlotClick,
                        onUnequipClick = onUnequipClick
                    )

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "Рюкзак",
                            style = MaterialTheme.typography.titleMedium
                        )
                        ItemsGrid(
                            items = items,
                            onItemClick = onItemClick,
                            onEquipClick = onEquipClick,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth()
                        )
                    }
                }

                // 2. Правая часть экрана (32%): сверху «Характеристики», снизу «Команда»
                Column(
                    modifier = Modifier
                        .weight(0.32f)
                        .fillMaxHeight(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.75f))
                            .padding(horizontal = 14.dp, vertical = 10.dp)
                    ) {
                        Text(
                            text = "Характеристики",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(Modifier.height(6.dp))

                        val statEntries = character.stats.asList()
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.SpaceEvenly
                        ) {
                            statEntries.forEach { (label, value) ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.bodySmall,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.weight(1f)
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Text(
                                        text = value.toString(),
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                        }
                    }

                    CrewSection(
                        selectedTeam = crew.selectedTeam,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}
