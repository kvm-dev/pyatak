package ru.mykvm.pyatak.base.engine.model

import org.jetbrains.compose.resources.DrawableResource
import ru.mykvm.pyatak.base.engine.ComposeResources.Res
import ru.mykvm.pyatak.base.engine.ComposeResources.boyRpgIdleE
import ru.mykvm.pyatak.base.engine.ComposeResources.boyRpgIdleN
import ru.mykvm.pyatak.base.engine.ComposeResources.boyRpgIdleS
import ru.mykvm.pyatak.base.engine.ComposeResources.boyRpgIdleW
import ru.mykvm.pyatak.base.engine.ComposeResources.boyRpgWalkE
import ru.mykvm.pyatak.base.engine.ComposeResources.boyRpgWalkN
import ru.mykvm.pyatak.base.engine.ComposeResources.boyRpgWalkS
import ru.mykvm.pyatak.base.engine.ComposeResources.boyRpgWalkW
import ru.mykvm.pyatak.base.engine.ComposeResources.girlRpgIdleE
import ru.mykvm.pyatak.base.engine.ComposeResources.girlRpgIdleN
import ru.mykvm.pyatak.base.engine.ComposeResources.girlRpgIdleS
import ru.mykvm.pyatak.base.engine.ComposeResources.girlRpgIdleW
import ru.mykvm.pyatak.base.engine.ComposeResources.girlRpgWalkE
import ru.mykvm.pyatak.base.engine.ComposeResources.girlRpgWalkN
import ru.mykvm.pyatak.base.engine.ComposeResources.girlRpgWalkS
import ru.mykvm.pyatak.base.engine.ComposeResources.girlRpgWalkW

data class RpgSpriteSheetInfo(
    val resource: DrawableResource,
    val cols: Int,
    val rows: Int,
    val scale: Float = 1f,
    val yOffsetRatio: Float = 0f,
    val reverseFrames: Boolean = false
) {
    val totalFrames: Int get() = cols * rows
}

data class RpgCharacterSpriteSet(
    val sheets: Map<Pair<RpgActionState, RpgDirection>, RpgSpriteSheetInfo>
) {
    fun getSheet(action: RpgActionState, direction: RpgDirection): RpgSpriteSheetInfo {
        return sheets[action to direction]
            ?: sheets[RpgActionState.IDLE to RpgDirection.S]!!
    }
}

fun getRpgCharacterSprites(type: RpgCharacterType): RpgCharacterSpriteSet {
    return when (type) {
        RpgCharacterType.BOY -> RpgCharacterSpriteSet(
            sheets = mapOf(
                // --- IDLE (все 8x8) ---
                (RpgActionState.IDLE to RpgDirection.N) to RpgSpriteSheetInfo(Res.drawable.boyRpgIdleN, cols = 8, rows = 8),
                (RpgActionState.IDLE to RpgDirection.NE) to RpgSpriteSheetInfo(Res.drawable.boyRpgIdleE, cols = 8, rows = 8),
                (RpgActionState.IDLE to RpgDirection.E) to RpgSpriteSheetInfo(Res.drawable.boyRpgIdleE, cols = 8, rows = 8),
                (RpgActionState.IDLE to RpgDirection.SE) to RpgSpriteSheetInfo(Res.drawable.boyRpgIdleE, cols = 8, rows = 8),
                (RpgActionState.IDLE to RpgDirection.S) to RpgSpriteSheetInfo(Res.drawable.boyRpgIdleS, cols = 8, rows = 8),
                (RpgActionState.IDLE to RpgDirection.SW) to RpgSpriteSheetInfo(Res.drawable.boyRpgIdleW, cols = 8, rows = 8),
                (RpgActionState.IDLE to RpgDirection.W) to RpgSpriteSheetInfo(Res.drawable.boyRpgIdleW, cols = 8, rows = 8),
                (RpgActionState.IDLE to RpgDirection.NW) to RpgSpriteSheetInfo(Res.drawable.boyRpgIdleW, cols = 8, rows = 8),
                // --- WALK (SE и SW имеют 7 строк!) ---
                (RpgActionState.WALK to RpgDirection.N) to RpgSpriteSheetInfo(Res.drawable.boyRpgWalkN, cols = 8, rows = 8),
                (RpgActionState.WALK to RpgDirection.NE) to RpgSpriteSheetInfo(Res.drawable.boyRpgWalkE, cols = 8, rows = 8),
                (RpgActionState.WALK to RpgDirection.E) to RpgSpriteSheetInfo(Res.drawable.boyRpgWalkE, cols = 8, rows = 8),
                (RpgActionState.WALK to RpgDirection.SE) to RpgSpriteSheetInfo(Res.drawable.boyRpgWalkE, cols = 8, rows = 8),
                (RpgActionState.WALK to RpgDirection.S) to RpgSpriteSheetInfo(Res.drawable.boyRpgWalkS, cols = 8, rows = 8),
                (RpgActionState.WALK to RpgDirection.SW) to RpgSpriteSheetInfo(Res.drawable.boyRpgWalkW, cols = 8, rows = 8, reverseFrames = true),
                (RpgActionState.WALK to RpgDirection.W) to RpgSpriteSheetInfo(Res.drawable.boyRpgWalkW, cols = 8, rows = 8, reverseFrames = true),
                (RpgActionState.WALK to RpgDirection.NW) to RpgSpriteSheetInfo(Res.drawable.boyRpgWalkW, cols = 8, rows = 8, reverseFrames = true),
            )
        )
        RpgCharacterType.GIRL -> RpgCharacterSpriteSet(
            sheets = mapOf(
                // --- IDLE (все 8x8) ---
                (RpgActionState.IDLE to RpgDirection.N) to RpgSpriteSheetInfo(Res.drawable.girlRpgIdleN, cols = 8, rows = 8, scale = 0.78F),
                (RpgActionState.IDLE to RpgDirection.NE) to RpgSpriteSheetInfo(Res.drawable.girlRpgIdleE, cols = 8, rows = 8),
                (RpgActionState.IDLE to RpgDirection.E) to RpgSpriteSheetInfo(Res.drawable.girlRpgIdleE, cols = 8, rows = 8),
                (RpgActionState.IDLE to RpgDirection.SE) to RpgSpriteSheetInfo(Res.drawable.girlRpgIdleE, cols = 8, rows = 8),
                (RpgActionState.IDLE to RpgDirection.S) to RpgSpriteSheetInfo(Res.drawable.girlRpgIdleS, cols = 8, rows = 8),
                (RpgActionState.IDLE to RpgDirection.SW) to RpgSpriteSheetInfo(Res.drawable.girlRpgIdleW, cols = 8, rows = 8),
                (RpgActionState.IDLE to RpgDirection.W) to RpgSpriteSheetInfo(Res.drawable.girlRpgIdleW, cols = 8, rows = 8),
                (RpgActionState.IDLE to RpgDirection.NW) to RpgSpriteSheetInfo(Res.drawable.girlRpgIdleW, cols = 8, rows = 8),
                // --- WALK (SE и SW имеют 7 строк!) ---
                (RpgActionState.WALK to RpgDirection.N) to RpgSpriteSheetInfo(Res.drawable.girlRpgWalkN, cols = 8, rows = 8),
                (RpgActionState.WALK to RpgDirection.NE) to RpgSpriteSheetInfo(Res.drawable.girlRpgWalkE, cols = 8, rows = 8),
                (RpgActionState.WALK to RpgDirection.E) to RpgSpriteSheetInfo(Res.drawable.girlRpgWalkE, cols = 8, rows = 8),
                (RpgActionState.WALK to RpgDirection.SE) to RpgSpriteSheetInfo(Res.drawable.girlRpgWalkE, cols = 8, rows = 8),
                (RpgActionState.WALK to RpgDirection.S) to RpgSpriteSheetInfo(Res.drawable.girlRpgWalkS, cols = 8, rows = 8),
                (RpgActionState.WALK to RpgDirection.SW) to RpgSpriteSheetInfo(Res.drawable.girlRpgWalkW, cols = 8, rows = 8, reverseFrames = true),
                (RpgActionState.WALK to RpgDirection.W) to RpgSpriteSheetInfo(Res.drawable.girlRpgWalkW, cols = 8, rows = 8, reverseFrames = true),
                (RpgActionState.WALK to RpgDirection.NW) to RpgSpriteSheetInfo(Res.drawable.girlRpgWalkW, cols = 8, rows = 8, reverseFrames = true),
            )
        )
    }
}