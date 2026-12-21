package ru.mykvm.pyatak.base.engine

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PlainTooltip
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.rememberTooltipState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource
import ru.mykvm.pyatak.base.engine.hero.HeroType

@Composable
fun CrewSection(
    selectedTeam: List<HeroType>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f))
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Text(
            text = "Команда",
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(Modifier.height(8.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(2) { slotIndex ->
                val hero = selectedTeam.getOrNull(slotIndex)
                CrewSlotBox(hero = hero)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CrewSlotBox(hero: HeroType?) {
    val slotShape = RoundedCornerShape(12.dp)

    if (hero != null) {
        val tooltipState = rememberTooltipState(isPersistent = false)
        val scope = rememberCoroutineScope()

        TooltipBox(
            positionProvider = TooltipDefaults.rememberPlainTooltipPositionProvider(),
            tooltip = {
                PlainTooltip(
                    shape = RoundedCornerShape(8.dp),
                    containerColor = MaterialTheme.colorScheme.inverseSurface,
                    contentColor = MaterialTheme.colorScheme.inverseOnSurface
                ) {
                    Text(
                        text = hero.displayName,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Medium
                    )
                }
            },
            state = tooltipState
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(slotShape)
                    .background(MaterialTheme.colorScheme.surface)
                    .border(1.5.dp, MaterialTheme.colorScheme.primary, slotShape)
                    .clickable { scope.launch { tooltipState.show() } },
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(hero.icon),
                    contentDescription = hero.displayName,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    } else {
        // Пустой слот, если в selectedTeam нет героя на этой позиции
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(slotShape)
                .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.35f))
                .border(1.dp, MaterialTheme.colorScheme.outlineVariant, slotShape)
        )
    }
}