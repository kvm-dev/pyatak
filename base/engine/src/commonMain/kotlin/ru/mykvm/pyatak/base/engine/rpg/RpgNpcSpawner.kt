package ru.mykvm.pyatak.base.engine.rpg

import androidx.compose.runtime.Composable
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.ImageBitmap
import org.jetbrains.compose.resources.imageResource
import ru.mykvm.pyatak.base.engine.ComposeResources.Res
import ru.mykvm.pyatak.base.engine.ComposeResources.astronomerIdleE
import ru.mykvm.pyatak.base.engine.ComposeResources.astronomerIdleW
import ru.mykvm.pyatak.base.engine.ComposeResources.astronomerTelescopeE
import ru.mykvm.pyatak.base.engine.ComposeResources.astronomerTelescopeW
import ru.mykvm.pyatak.base.engine.ComposeResources.basicTraderIdle
import ru.mykvm.pyatak.base.engine.ComposeResources.cleanerIdleE
import ru.mykvm.pyatak.base.engine.ComposeResources.cleanerIdleW
import ru.mykvm.pyatak.base.engine.ComposeResources.cleanerWalkE
import ru.mykvm.pyatak.base.engine.ComposeResources.cleanerWalkW
import ru.mykvm.pyatak.base.engine.ComposeResources.cookTraderIdleE
import ru.mykvm.pyatak.base.engine.ComposeResources.cookTraderIdleW
import ru.mykvm.pyatak.base.engine.ComposeResources.factoryWorkerIdleE
import ru.mykvm.pyatak.base.engine.ComposeResources.factoryWorkerIdleW
import ru.mykvm.pyatak.base.engine.ComposeResources.factoryWorkerWalkN
import ru.mykvm.pyatak.base.engine.ComposeResources.factoryWorkerWalkS
import ru.mykvm.pyatak.base.engine.ComposeResources.grandDocIdle
import ru.mykvm.pyatak.base.engine.ComposeResources.grandFatherIdleE
import ru.mykvm.pyatak.base.engine.ComposeResources.grandFatherIdleW
import ru.mykvm.pyatak.base.engine.ComposeResources.grandMotherIdleE
import ru.mykvm.pyatak.base.engine.ComposeResources.grandMotherIdleW
import ru.mykvm.pyatak.base.engine.ComposeResources.mayorIdle
import ru.mykvm.pyatak.base.engine.ComposeResources.mayorWalkE
import ru.mykvm.pyatak.base.engine.ComposeResources.mayorWalkW
import ru.mykvm.pyatak.base.engine.ComposeResources.nurseIdle
import ru.mykvm.pyatak.base.engine.ComposeResources.officerIdle
import ru.mykvm.pyatak.base.engine.ComposeResources.pigBoyIdleE
import ru.mykvm.pyatak.base.engine.ComposeResources.pigBoyIdleW
import ru.mykvm.pyatak.base.engine.ComposeResources.pigBoySprintN
import ru.mykvm.pyatak.base.engine.ComposeResources.pigBoySprintS
import ru.mykvm.pyatak.base.engine.ComposeResources.pigGirlIdleE
import ru.mykvm.pyatak.base.engine.ComposeResources.pigGirlIdleW
import ru.mykvm.pyatak.base.engine.ComposeResources.pigGirlSprintN
import ru.mykvm.pyatak.base.engine.ComposeResources.pigGirlSprintS
import ru.mykvm.pyatak.base.engine.ComposeResources.racerIdle
import ru.mykvm.pyatak.base.engine.ComposeResources.racerSprintE
import ru.mykvm.pyatak.base.engine.ComposeResources.racerSprintN
import ru.mykvm.pyatak.base.engine.ComposeResources.racerSprintS
import ru.mykvm.pyatak.base.engine.ComposeResources.racerSprintW
import ru.mykvm.pyatak.base.engine.ComposeResources.sheriffDance
import ru.mykvm.pyatak.base.engine.ComposeResources.sheriffIdle
import ru.mykvm.pyatak.base.engine.ComposeResources.sheriffShootingUp
import ru.mykvm.pyatak.base.engine.ComposeResources.sheriffWalkE
import ru.mykvm.pyatak.base.engine.ComposeResources.sheriffWalkW
import ru.mykvm.pyatak.base.engine.ComposeResources.soldierPigIdle
import ru.mykvm.pyatak.base.engine.ComposeResources.soldierPigReloadE
import ru.mykvm.pyatak.base.engine.ComposeResources.soldierPigReloadW
import ru.mykvm.pyatak.base.engine.ComposeResources.soldierPigWalkE
import ru.mykvm.pyatak.base.engine.ComposeResources.soldierPigWalkW
import ru.mykvm.pyatak.base.engine.model.RpgNpcAction
import ru.mykvm.pyatak.base.engine.model.RpgNpcFacing
import ru.mykvm.pyatak.base.engine.model.RpgNpcState
import ru.mykvm.pyatak.base.engine.model.RpgNpcType

@Composable
fun rememberRpgNpcBitmaps(): Map<Triple<RpgNpcType, RpgNpcAction, RpgNpcFacing>, ImageBitmap> {
    return mapOf(
        Triple(RpgNpcType.PIG_BOY, RpgNpcAction.Idle, RpgNpcFacing.RIGHT) to imageResource(Res.drawable.pigBoyIdleE),
        Triple(RpgNpcType.PIG_BOY, RpgNpcAction.Idle, RpgNpcFacing.LEFT) to imageResource(Res.drawable.pigBoyIdleW),
        Triple(RpgNpcType.PIG_BOY, RpgNpcAction.Walk, RpgNpcFacing.UP) to imageResource(Res.drawable.pigBoySprintN),
        Triple(RpgNpcType.PIG_BOY, RpgNpcAction.Walk, RpgNpcFacing.DOWN) to imageResource(Res.drawable.pigBoySprintS),

        Triple(RpgNpcType.PIG_GIRL, RpgNpcAction.Idle, RpgNpcFacing.RIGHT) to imageResource(Res.drawable.pigGirlIdleE),
        Triple(RpgNpcType.PIG_GIRL, RpgNpcAction.Idle, RpgNpcFacing.LEFT) to imageResource(Res.drawable.pigGirlIdleW),
        Triple(RpgNpcType.PIG_GIRL, RpgNpcAction.Walk, RpgNpcFacing.UP) to imageResource(Res.drawable.pigGirlSprintN),
        Triple(RpgNpcType.PIG_GIRL, RpgNpcAction.Walk, RpgNpcFacing.DOWN) to imageResource(Res.drawable.pigGirlSprintS),

        Triple(RpgNpcType.SOLDIER, RpgNpcAction.Idle, RpgNpcFacing.DOWN) to imageResource(Res.drawable.soldierPigIdle),
        Triple(RpgNpcType.SOLDIER, RpgNpcAction.Walk, RpgNpcFacing.RIGHT) to imageResource(Res.drawable.soldierPigWalkE),
        Triple(RpgNpcType.SOLDIER, RpgNpcAction.Walk, RpgNpcFacing.LEFT) to imageResource(Res.drawable.soldierPigWalkW),
        Triple(RpgNpcType.SOLDIER, RpgNpcAction.Reload, RpgNpcFacing.RIGHT) to imageResource(Res.drawable.soldierPigReloadE),
        Triple(RpgNpcType.SOLDIER, RpgNpcAction.Reload, RpgNpcFacing.LEFT) to imageResource(Res.drawable.soldierPigReloadW),

        Triple(RpgNpcType.OFFICER, RpgNpcAction.Idle, RpgNpcFacing.DOWN) to imageResource(Res.drawable.officerIdle),
        Triple(RpgNpcType.GRAND_DOC, RpgNpcAction.Idle, RpgNpcFacing.DOWN) to imageResource(Res.drawable.grandDocIdle),
        Triple(RpgNpcType.NURSE, RpgNpcAction.Idle, RpgNpcFacing.DOWN) to imageResource(Res.drawable.nurseIdle),

        Triple(RpgNpcType.SHERIFF, RpgNpcAction.Idle, RpgNpcFacing.DOWN) to imageResource(Res.drawable.sheriffIdle),
        Triple(RpgNpcType.SHERIFF, RpgNpcAction.Walk, RpgNpcFacing.RIGHT) to imageResource(Res.drawable.sheriffWalkE),
        Triple(RpgNpcType.SHERIFF, RpgNpcAction.Walk, RpgNpcFacing.LEFT) to imageResource(Res.drawable.sheriffWalkW),
        Triple(RpgNpcType.SHERIFF, RpgNpcAction.Dance, RpgNpcFacing.DOWN) to imageResource(Res.drawable.sheriffDance),
        Triple(RpgNpcType.SHERIFF, RpgNpcAction.ShootUp, RpgNpcFacing.DOWN) to imageResource(Res.drawable.sheriffShootingUp),

        Triple(RpgNpcType.GRANDMOTHER, RpgNpcAction.Idle, RpgNpcFacing.RIGHT) to imageResource(Res.drawable.grandMotherIdleE),
        Triple(RpgNpcType.GRANDMOTHER, RpgNpcAction.Idle, RpgNpcFacing.LEFT) to imageResource(Res.drawable.grandMotherIdleW),

        Triple(RpgNpcType.GRANDFATHER, RpgNpcAction.Idle, RpgNpcFacing.RIGHT) to imageResource(Res.drawable.grandFatherIdleE),
        Triple(RpgNpcType.GRANDFATHER, RpgNpcAction.Idle, RpgNpcFacing.LEFT) to imageResource(Res.drawable.grandFatherIdleW),

        Triple(RpgNpcType.MAYOR, RpgNpcAction.Idle, RpgNpcFacing.DOWN) to imageResource(Res.drawable.mayorIdle),
        Triple(RpgNpcType.MAYOR, RpgNpcAction.Walk, RpgNpcFacing.RIGHT) to imageResource(Res.drawable.mayorWalkE),
        Triple(RpgNpcType.MAYOR, RpgNpcAction.Walk, RpgNpcFacing.LEFT) to imageResource(Res.drawable.mayorWalkW),

        Triple(RpgNpcType.CLEANER, RpgNpcAction.Idle, RpgNpcFacing.RIGHT) to imageResource(Res.drawable.cleanerIdleE),
        Triple(RpgNpcType.CLEANER, RpgNpcAction.Idle, RpgNpcFacing.LEFT) to imageResource(Res.drawable.cleanerIdleW),
        Triple(RpgNpcType.CLEANER, RpgNpcAction.Walk, RpgNpcFacing.RIGHT) to imageResource(Res.drawable.cleanerWalkE),
        Triple(RpgNpcType.CLEANER, RpgNpcAction.Walk, RpgNpcFacing.LEFT) to imageResource(Res.drawable.cleanerWalkW),

        Triple(RpgNpcType.ASTRONOMER, RpgNpcAction.Idle, RpgNpcFacing.RIGHT) to imageResource(Res.drawable.astronomerIdleE),
        Triple(RpgNpcType.ASTRONOMER, RpgNpcAction.Idle, RpgNpcFacing.LEFT) to imageResource(Res.drawable.astronomerIdleW),
        Triple(RpgNpcType.ASTRONOMER, RpgNpcAction.LookTelescope, RpgNpcFacing.RIGHT) to imageResource(Res.drawable.astronomerTelescopeE),
        Triple(RpgNpcType.ASTRONOMER, RpgNpcAction.LookTelescope, RpgNpcFacing.LEFT) to imageResource(Res.drawable.astronomerTelescopeW),

        Triple(RpgNpcType.FACTORY_WORKER, RpgNpcAction.Idle, RpgNpcFacing.RIGHT) to imageResource(Res.drawable.factoryWorkerIdleE),
        Triple(RpgNpcType.FACTORY_WORKER, RpgNpcAction.Idle, RpgNpcFacing.LEFT) to imageResource(Res.drawable.factoryWorkerIdleW),
        Triple(RpgNpcType.FACTORY_WORKER, RpgNpcAction.Walk, RpgNpcFacing.UP) to imageResource(Res.drawable.factoryWorkerWalkN),
        Triple(RpgNpcType.FACTORY_WORKER, RpgNpcAction.Walk, RpgNpcFacing.DOWN) to imageResource(Res.drawable.factoryWorkerWalkS),

        Triple(RpgNpcType.ITEMS_TRADER, RpgNpcAction.Idle, RpgNpcFacing.DOWN) to imageResource(Res.drawable.basicTraderIdle),

        Triple(RpgNpcType.COOK_TRADER, RpgNpcAction.Idle, RpgNpcFacing.RIGHT) to imageResource(Res.drawable.cookTraderIdleE),
        Triple(RpgNpcType.COOK_TRADER, RpgNpcAction.Idle, RpgNpcFacing.LEFT) to imageResource(Res.drawable.cookTraderIdleW),

        Triple(RpgNpcType.RACER, RpgNpcAction.Idle, RpgNpcFacing.DOWN) to imageResource(Res.drawable.racerIdle),
        Triple(RpgNpcType.RACER, RpgNpcAction.Walk, RpgNpcFacing.RIGHT) to imageResource(Res.drawable.racerSprintE),
        Triple(RpgNpcType.RACER, RpgNpcAction.Walk, RpgNpcFacing.LEFT) to imageResource(Res.drawable.racerSprintW),
        Triple(RpgNpcType.RACER, RpgNpcAction.Walk, RpgNpcFacing.UP) to imageResource(Res.drawable.racerSprintN),
        Triple(RpgNpcType.RACER, RpgNpcAction.Walk, RpgNpcFacing.DOWN) to imageResource(Res.drawable.racerSprintS)
    )
}

fun createInitialTownNpcs(tileSizePx: Float): List<RpgNpcState> {
    val cleanerStart = Offset(16f * tileSizePx, 15f * tileSizePx)
    val astronomerStart = Offset(28f * tileSizePx, 20f * tileSizePx)
    val factoryWorkerStart = Offset(9.5f * tileSizePx, 19.5f * tileSizePx)
    val itemsTraderStart = Offset(15.5f * tileSizePx, 19f * tileSizePx)
    val cookTraderStart = Offset(18f * tileSizePx, 17f * tileSizePx)
    val racerStart = Offset(23f * tileSizePx, 21.5f * tileSizePx)
    val mayorStart = Offset(6f * tileSizePx, 5.5f * tileSizePx)
    val grandMotherStart = Offset(30f * tileSizePx, 15f * tileSizePx)
    val grandFatherStart = Offset(29f * tileSizePx, 13f * tileSizePx)
    val sheriffStart = Offset(3.5f * tileSizePx, 14.5f * tileSizePx)
    val officerStart = Offset(26.5f * tileSizePx, 4.2f * tileSizePx)
    val grandDocStart = Offset(13.5f * tileSizePx, 11.5f * tileSizePx)
    val nurseStart = Offset(17f * tileSizePx, 13f * tileSizePx)
    val soldierStart = Offset(25f * tileSizePx, 6.2f * tileSizePx)
    val pigBoyStart = Offset(8.8f * tileSizePx, 11.5f * tileSizePx)
    val pigGirlStart = Offset(9.9f * tileSizePx, 11.5f * tileSizePx)
    return listOf(
        RpgNpcState(
            id = "town_pig_boy",
            type = RpgNpcType.PIG_BOY,
            homePosition = pigBoyStart,
            position = pigBoyStart,
            facing = RpgNpcFacing.DOWN,
            action = RpgNpcAction.Walk,
            patrolRangePx = 2.2f * tileSizePx,
            moveSpeed = tileSizePx * 1.85f
        ),
        RpgNpcState(
            id = "town_pig_girl",
            type = RpgNpcType.PIG_GIRL,
            homePosition = pigGirlStart,
            position = pigGirlStart,
            facing = RpgNpcFacing.UP,
            action = RpgNpcAction.Walk,
            patrolRangePx = 2.2f * tileSizePx,
            moveSpeed = tileSizePx * 1.95f
        ),
        RpgNpcState(
            id = "army_soldier",
            type = RpgNpcType.SOLDIER,
            homePosition = soldierStart,
            position = soldierStart,
            facing = RpgNpcFacing.RIGHT,
            action = RpgNpcAction.Walk,
            patrolRangePx = 2f * tileSizePx,
            moveSpeed = tileSizePx * 1.1f
        ),
        RpgNpcState(
            id = "army_officer",
            type = RpgNpcType.OFFICER,
            homePosition = officerStart,
            position = officerStart,
            facing = RpgNpcFacing.DOWN,
            action = RpgNpcAction.Idle
        ),
        RpgNpcState(
            id = "hospital_grand_doc",
            type = RpgNpcType.GRAND_DOC,
            homePosition = grandDocStart,
            position = grandDocStart,
            facing = RpgNpcFacing.DOWN,
            action = RpgNpcAction.Idle
        ),
        RpgNpcState(
            id = "hospital_nurse",
            type = RpgNpcType.NURSE,
            homePosition = nurseStart,
            position = nurseStart,
            facing = RpgNpcFacing.DOWN,
            action = RpgNpcAction.Idle
        ),
        RpgNpcState(
            id = "town_sheriff",
            type = RpgNpcType.SHERIFF,
            homePosition = sheriffStart,
            position = sheriffStart,
            facing = RpgNpcFacing.RIGHT,
            action = RpgNpcAction.Walk,
            patrolRangePx = 2f * tileSizePx,
            moveSpeed = tileSizePx * 1.0f
        ),
        RpgNpcState(
            id = "town_grandmother",
            type = RpgNpcType.GRANDMOTHER,
            homePosition = grandMotherStart,
            position = grandMotherStart,
            facing = RpgNpcFacing.RIGHT,
            action = RpgNpcAction.Idle,
            stateTimer = 3.5f
        ),
        RpgNpcState(
            id = "town_grandfather",
            type = RpgNpcType.GRANDFATHER,
            homePosition = grandFatherStart,
            position = grandFatherStart,
            facing = RpgNpcFacing.LEFT,
            action = RpgNpcAction.Idle,
            stateTimer = 4f
        ),
        RpgNpcState(
            id = "town_mayor",
            type = RpgNpcType.MAYOR,
            homePosition = mayorStart,
            position = mayorStart,
            facing = RpgNpcFacing.RIGHT,
            action = RpgNpcAction.Walk,
            patrolRangePx = 2f * tileSizePx,
            moveSpeed = tileSizePx * 0.85f
        ),
        RpgNpcState(
            id = "town_cleaner",
            type = RpgNpcType.CLEANER,
            homePosition = cleanerStart,
            position = cleanerStart,
            facing = RpgNpcFacing.RIGHT,
            action = RpgNpcAction.Walk,
            patrolRangePx = 2.5f * tileSizePx,
            moveSpeed = tileSizePx * 1.1f
        ),
        RpgNpcState(
            id = "observatory_astronomer",
            type = RpgNpcType.ASTRONOMER,
            homePosition = astronomerStart,
            position = astronomerStart,
            facing = RpgNpcFacing.LEFT,
            action = RpgNpcAction.LookTelescope,
            stateTimer = 4f
        ),
        RpgNpcState(
            id = "factory_worker",
            type = RpgNpcType.FACTORY_WORKER,
            homePosition = factoryWorkerStart,
            position = factoryWorkerStart,
            facing = RpgNpcFacing.DOWN,
            action = RpgNpcAction.Walk,
            patrolRangePx = 2.5f * tileSizePx,
            moveSpeed = tileSizePx * 1.05f
        ),
        RpgNpcState(
            id = "items_trader",
            type = RpgNpcType.ITEMS_TRADER,
            homePosition = itemsTraderStart,
            position = itemsTraderStart,
            facing = RpgNpcFacing.DOWN,
            action = RpgNpcAction.Idle
        ),
        RpgNpcState(
            id = "cook_trader",
            type = RpgNpcType.COOK_TRADER,
            homePosition = cookTraderStart,
            position = cookTraderStart,
            facing = RpgNpcFacing.LEFT,
            action = RpgNpcAction.Idle,
            stateTimer = 3f
        ),
        RpgNpcState(
            id = "desert_racer",
            type = RpgNpcType.RACER,
            homePosition = racerStart,
            position = racerStart,
            facing = RpgNpcFacing.RIGHT,
            action = RpgNpcAction.Walk,
            patrolWidthPx = 2.5f * tileSizePx,
            patrolHeightPx = 3f * tileSizePx,
            moveSpeed = tileSizePx * 2.2f
        )
    )
}