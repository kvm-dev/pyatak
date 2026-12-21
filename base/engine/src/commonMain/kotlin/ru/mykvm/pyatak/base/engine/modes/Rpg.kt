package ru.mykvm.pyatak.base.engine.modes

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import org.jetbrains.compose.resources.imageResource
import ru.mykvm.pyatak.base.engine.ComposeResources.Res
import ru.mykvm.pyatak.base.engine.ComposeResources.armyBuilding
import ru.mykvm.pyatak.base.engine.ComposeResources.factoryBuilding
import ru.mykvm.pyatak.base.engine.ComposeResources.hospitalBuilding
import ru.mykvm.pyatak.base.engine.ComposeResources.mayorBuilding
import ru.mykvm.pyatak.base.engine.ComposeResources.observatoryBuilding
import ru.mykvm.pyatak.base.engine.ComposeResources.ordinaryBuilding
import ru.mykvm.pyatak.base.engine.ComposeResources.pigStarShipFlyIng
import ru.mykvm.pyatak.base.engine.ComposeResources.policeBuilding
import ru.mykvm.pyatak.base.engine.ComposeResources.rpgMine
import ru.mykvm.pyatak.base.engine.ComposeResources.rpgOasis
import ru.mykvm.pyatak.base.engine.control.RpgVirtualJoystick
import ru.mykvm.pyatak.base.engine.model.RpgActionState
import ru.mykvm.pyatak.base.engine.model.RpgCharacterType
import ru.mykvm.pyatak.base.engine.model.RpgDirection
import ru.mykvm.pyatak.base.engine.model.RpgNpcAction
import ru.mykvm.pyatak.base.engine.model.RpgNpcState
import ru.mykvm.pyatak.base.engine.model.RpgNpcType
import ru.mykvm.pyatak.base.engine.model.RpgPlayerState
import ru.mykvm.pyatak.base.engine.model.RpgTileType
import ru.mykvm.pyatak.base.engine.model.getRpgCharacterSprites
import ru.mykvm.pyatak.base.engine.model.getRpgNpcSheet
import ru.mykvm.pyatak.base.engine.rpg.RpgDesertTownMap
import ru.mykvm.pyatak.base.engine.rpg.ShipPhase
import ru.mykvm.pyatak.base.engine.rpg.calculateRpgMovement
import ru.mykvm.pyatak.base.engine.rpg.canMoveTo
import ru.mykvm.pyatak.base.engine.rpg.createInitialStarShipState
import ru.mykvm.pyatak.base.engine.rpg.createInitialTownNpcs
import ru.mykvm.pyatak.base.engine.rpg.createWorldDecorBounds
import ru.mykvm.pyatak.base.engine.rpg.drawDesertTile
import ru.mykvm.pyatak.base.engine.rpg.drawMiniRacetrack
import ru.mykvm.pyatak.base.engine.rpg.drawNpcSpeechBubble
import ru.mykvm.pyatak.base.engine.rpg.drawPigSphinxStatue
import ru.mykvm.pyatak.base.engine.rpg.drawStarShipBody
import ru.mykvm.pyatak.base.engine.rpg.drawStarShipShadow
import ru.mykvm.pyatak.base.engine.rpg.isCollidingWithStaticOrMovingNpc
import ru.mykvm.pyatak.base.engine.rpg.rememberRpgNpcBitmaps
import ru.mykvm.pyatak.base.engine.rpg.updateRpgNpc
import ru.mykvm.pyatak.base.engine.rpg.updateStarShipState
import kotlin.math.hypot

@Composable
fun RPG(
    characterType: RpgCharacterType,
    modifier: Modifier = Modifier,
    onShipDeparted: () -> Unit = {}
) {
    val density = LocalDensity.current
    val textMeasurer = rememberTextMeasurer()

    val tileSizePx = with(density) { 48.dp.toPx() }
    val charWidthPx = tileSizePx * 1.15f
    val charHeightPx = tileSizePx * 1.35f

    val mapWidthPx = RpgDesertTownMap.cols * tileSizePx
    val mapHeightPx = RpgDesertTownMap.rows * tileSizePx

    val spriteSet = remember(characterType) { getRpgCharacterSprites(characterType) }
    val playerBitmaps: Map<Pair<RpgActionState, RpgDirection>, ImageBitmap> =
        spriteSet.sheets.mapValues { (_, info) -> imageResource(info.resource) }

    val buildingBitmaps: Map<RpgTileType, ImageBitmap> = mapOf(
        RpgTileType.MAYOR to imageResource(Res.drawable.mayorBuilding),
        RpgTileType.ARMY to imageResource(Res.drawable.armyBuilding),
        RpgTileType.POLICE to imageResource(Res.drawable.policeBuilding),
        RpgTileType.HOSPITAL to imageResource(Res.drawable.hospitalBuilding),
        RpgTileType.HOUSE to imageResource(Res.drawable.ordinaryBuilding),
        RpgTileType.FACTORY to imageResource(Res.drawable.factoryBuilding),
        RpgTileType.OBSERVATORY to imageResource(Res.drawable.observatoryBuilding)
    )

    val mineBitmap = imageResource(Res.drawable.rpgMine)
    val oasisBitmap = imageResource(Res.drawable.rpgOasis)
    val starShipBitmap = imageResource(Res.drawable.pigStarShipFlyIng)
    val npcBitmaps = rememberRpgNpcBitmaps()

    val decorBounds = remember(tileSizePx) { createWorldDecorBounds(tileSizePx) }
    var shipState by remember(characterType, tileSizePx) {
        mutableStateOf(createInitialStarShipState(tileSizePx))
    }
    val isPlayerVisible = shipState.phase == ShipPhase.PARKED

    fun isCollidingWithDecor(targetPos: Offset): Boolean {
        val footRect = Rect(
            left = targetPos.x + charWidthPx * 0.25f,
            top = targetPos.y + charHeightPx * 0.65f,
            right = targetPos.x + charWidthPx * 0.75f,
            bottom = targetPos.y + charHeightPx * 0.95f
        )
        return footRect.overlaps(decorBounds.oasisCollisionRect) ||
                footRect.overlaps(decorBounds.mineCollisionRect) ||
                (isPlayerVisible && footRect.overlaps(shipState.collisionRect))
    }

    var playerState by remember(characterType) {
        mutableStateOf(
            RpgPlayerState(
                character = characterType,
                position = shipState.exitPosition,
                direction = RpgDirection.S,
                action = RpgActionState.IDLE,
                currentFrame = 0
            )
        )
    }

    var joystickInput by remember { mutableStateOf(Offset.Zero) }
    var npcs by remember(tileSizePx) { mutableStateOf(createInitialTownNpcs(tileSizePx)) }
    var frameAccumulator by remember { mutableFloatStateOf(0f) }

    val nearbyBuildingDoor: RpgTileType? = remember(playerState.position, isPlayerVisible, tileSizePx) {
        if (!isPlayerVisible) return@remember null
        val footCenterX = playerState.position.x + charWidthPx * 0.5f
        val footCenterY = playerState.position.y + charHeightPx * 0.85f
        val playerCol = (footCenterX / tileSizePx).toInt()
        val playerRow = (footCenterY / tileSizePx).toInt()

        val isAtDoor = listOf(playerCol to playerRow, playerCol to (playerRow - 1)).any { (c, r) ->
            RpgDesertTownMap.layout.getOrNull(r)?.getOrNull(c) == 'D'
        }

        if (isAtDoor) {
            RpgDesertTownMap.buildings.firstOrNull { b ->
                playerCol in b.startCol until (b.startCol + b.widthTiles) &&
                        playerRow in b.startRow..(b.startRow + b.heightTiles + 1)
            }?.type
        } else {
            null
        }
    }

    val nearbyNpc: RpgNpcState? = remember(playerState.position, npcs, isPlayerVisible, tileSizePx) {
        if (!isPlayerVisible) return@remember null
        val playerCenter = Offset(
            playerState.position.x + charWidthPx * 0.5f,
            playerState.position.y + charHeightPx * 0.5f
        )
        val talkRadius = tileSizePx * 1.85f

        npcs
            .map { npc ->
                val npcCenter = Offset(
                    npc.position.x + charWidthPx * 0.5f,
                    npc.position.y + charHeightPx * 0.5f
                )
                npc to hypot(playerCenter.x - npcCenter.x, playerCenter.y - npcCenter.y)
            }
            .filter { (_, dist) -> dist <= talkRadius }
            .minByOrNull { (_, dist) -> dist }
            ?.first
    }

    val isNearStarShip: Boolean = remember(playerState.position, isPlayerVisible, tileSizePx) {
        if (!isPlayerVisible) return@remember false
        val playerFoot = Rect(
            left = playerState.position.x + charWidthPx * 0.2f,
            top = playerState.position.y + charHeightPx * 0.5f,
            right = playerState.position.x + charWidthPx * 0.8f,
            bottom = playerState.position.y + charHeightPx
        )
        playerFoot.overlaps(shipState.collisionRect.inflate(tileSizePx * 0.9f))
    }

    LaunchedEffect(characterType) {
        var lastFrameNanos = withFrameNanos { it }
        while (true) {
            val now = withFrameNanos { it }
            val dt = ((now - lastFrameNanos) / 1_000_000_000f).coerceIn(0f, 0.05f)
            lastFrameNanos = now

            frameAccumulator += dt
            val stepDuration = 1f / 24f
            val advanceFrame = frameAccumulator >= stepDuration
            if (advanceFrame) {
                frameAccumulator %= stepDuration
            }

            shipState = updateStarShipState(
                state = shipState,
                tileSizePx = tileSizePx,
                dt = dt,
                advanceFrame = advanceFrame,
                onLanded = {
                    playerState = playerState.copy(
                        position = shipState.exitPosition,
                        direction = RpgDirection.S,
                        action = RpgActionState.IDLE
                    )
                },
                onDeparted = onShipDeparted
            )
            val (deltaMove, newDir) = if (shipState.phase == ShipPhase.PARKED) {
                calculateRpgMovement(
                    inputVector = joystickInput,
                    speed = tileSizePx * 3.45f,
                    deltaTimeSeconds = dt
                )
            } else {
                Offset.Zero to null
            }
            val isMoving = deltaMove != Offset.Zero
            val nextAction = if (isMoving) RpgActionState.WALK else RpgActionState.IDLE
            val nextDirection = newDir ?: playerState.direction
            var nextPos = playerState.position
            if (isMoving && shipState.phase == ShipPhase.PARKED) {
                val candidateX = Offset(nextPos.x + deltaMove.x, nextPos.y)
                if (
                    canMoveTo(candidateX, charWidthPx, charHeightPx, tileSizePx) &&
                    !isCollidingWithStaticOrMovingNpc(nextPos, candidateX, charWidthPx, charHeightPx, npcs) &&
                    !isCollidingWithDecor(candidateX)
                ) {
                    nextPos = candidateX
                }
                val candidateY = Offset(nextPos.x, nextPos.y + deltaMove.y)
                if (
                    canMoveTo(candidateY, charWidthPx, charHeightPx, tileSizePx) &&
                    !isCollidingWithStaticOrMovingNpc(nextPos, candidateY, charWidthPx, charHeightPx, npcs) &&
                    !isCollidingWithDecor(candidateY)
                ) {
                    nextPos = candidateY
                }
            }
            val playerSheet = spriteSet.getSheet(nextAction, nextDirection)
            var nextFrame = if (nextAction != playerState.action) {
                0
            } else {
                playerState.currentFrame % playerSheet.totalFrames
            }
            if (advanceFrame) {
                nextFrame = (nextFrame + 1) % playerSheet.totalFrames
            }
            playerState = playerState.copy(
                position = nextPos,
                direction = nextDirection,
                action = nextAction,
                currentFrame = nextFrame
            )
            val playerCenter = if (shipState.phase == ShipPhase.PARKED) {
                Offset(nextPos.x + charWidthPx / 2f, nextPos.y + charHeightPx / 2f)
            } else {
                Offset(-10_000f, -10_000f)
            }
            npcs = npcs.map { npc ->
                updateRpgNpc(
                    npc = npc,
                    playerCenter = playerCenter,
                    npcWidthPx = charWidthPx,
                    npcHeightPx = charHeightPx,
                    tileSizePx = tileSizePx,
                    dt = dt,
                    advanceFrame = advanceFrame
                )
            }
        }
    }
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFE5C48D))
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val maxCameraX = (mapWidthPx - size.width).coerceAtLeast(0f)
            val maxCameraY = (mapHeightPx - size.height).coerceAtLeast(0f)
            val focusTarget = if (isPlayerVisible) {
                Offset(
                    playerState.position.x + charWidthPx / 2f,
                    playerState.position.y + charHeightPx / 2f
                )
            } else {
                shipState.focusCenter
            }
            val cameraX = (focusTarget.x - size.width / 2f).coerceIn(0f, maxCameraX)
            val cameraY = (focusTarget.y - size.height / 2f).coerceIn(0f, maxCameraY)
            translate(left = -cameraX, top = -cameraY) {
                val startCol = ((cameraX / tileSizePx).toInt() - 1).coerceIn(0, RpgDesertTownMap.cols - 1)
                val endCol = (((cameraX + size.width) / tileSizePx).toInt() + 1).coerceIn(0, RpgDesertTownMap.cols - 1)
                val startRow = ((cameraY / tileSizePx).toInt() - 1).coerceIn(0, RpgDesertTownMap.rows - 1)
                val endRow = (((cameraY + size.height) / tileSizePx).toInt() + 1).coerceIn(0, RpgDesertTownMap.rows - 1)
                for (row in startRow..endRow) {
                    for (col in startCol..endCol) {
                        val tile = RpgDesertTownMap.getTile(col, row)
                        drawDesertTile(tile, col, row, col * tileSizePx, row * tileSizePx, tileSizePx)
                    }
                }
                npcs.firstOrNull { it.type == RpgNpcType.RACER }?.let { racer ->
                    drawMiniRacetrack(
                        topLeft = racer.homePosition,
                        widthPx = racer.patrolWidthPx,
                        heightPx = racer.patrolHeightPx,
                        charWidthPx = charWidthPx,
                        charHeightPx = charHeightPx,
                        tileSizePx = tileSizePx
                    )
                }
                drawStarShipShadow(shipState, tileSizePx)
                val drawables = mutableListOf<Pair<Float, DrawScope.() -> Unit>>()
                drawables.add((decorBounds.oasisTop + decorBounds.oasisHeight * 0.45f) to {
                    drawImage(
                        image = oasisBitmap,
                        dstOffset = IntOffset(decorBounds.oasisLeft.toInt(), decorBounds.oasisTop.toInt()),
                        dstSize = IntSize(decorBounds.oasisWidth.toInt(), decorBounds.oasisHeight.toInt()),
                        filterQuality = FilterQuality.None
                    )
                })
                drawables.add((decorBounds.mineTop + decorBounds.mineHeight * 0.65f) to {
                    drawImage(
                        image = mineBitmap,
                        dstOffset = IntOffset(decorBounds.mineLeft.toInt(), decorBounds.mineTop.toInt()),
                        dstSize = IntSize(decorBounds.mineWidth.toInt(), decorBounds.mineHeight.toInt()),
                        filterQuality = FilterQuality.None
                    )
                })
                RpgDesertTownMap.buildings.forEach { b ->
                    val bBitmap = buildingBitmaps[b.type] ?: return@forEach
                    val bLeft = b.startCol * tileSizePx
                    val bTop = b.startRow * tileSizePx
                    val bWidth = b.widthTiles * tileSizePx
                    val bHeight = b.heightTiles * tileSizePx
                    val sortY = bTop + bHeight - tileSizePx * 0.85f
                    drawables.add(sortY to {
                        drawImage(
                            image = bBitmap,
                            dstOffset = IntOffset(bLeft.toInt(), bTop.toInt()),
                            dstSize = IntSize(bWidth.toInt(), bHeight.toInt()),
                            filterQuality = FilterQuality.None
                        )
                    })
                }
                drawables.add((24.5f * tileSizePx) to {
                    drawPigSphinxStatue(14 * tileSizePx, 21 * tileSizePx, 7 * tileSizePx, 4 * tileSizePx)
                })
                val currentShipTop = shipState.hoverTop + shipState.offsetY
                val shipSortY = if (shipState.offsetY < -tileSizePx * 0.5f) {
                    100_000f
                } else {
                    currentShipTop + shipState.height * 0.72f
                }
                drawables.add(shipSortY to {
                    drawStarShipBody(starShipBitmap, shipState)
                })
                npcs.forEach { npc ->
                    val sortY = npc.position.y + charHeightPx * 0.9f
                    drawables.add(sortY to {
                        val npcSheet = getRpgNpcSheet(npc.type, npc.action, npc.facing)
                        val npcBitmap = npcBitmaps[Triple(npc.type, npc.action, npc.facing)]
                            ?: npcBitmaps[Triple(npc.type, RpgNpcAction.Idle, npc.facing)]!!
                        val frameW = npcBitmap.width / npcSheet.cols
                        val frameH = npcBitmap.height / npcSheet.rows
                        val idx = npc.currentFrame % npcSheet.totalFrames
                        val safeF = npcSheet.validFrames?.getOrNull(idx) ?: idx
                        val fCol = safeF % npcSheet.cols
                        val fRow = safeF / npcSheet.cols
                        val ratio = frameW.toFloat() / frameH.toFloat()
                        val targetH = charHeightPx * npcSheet.scale
                        val targetW = targetH * ratio
                        val offsetX = (charWidthPx - targetW) / 2f
                        val offsetY = charHeightPx - targetH
                        drawImage(
                            image = npcBitmap,
                            srcOffset = IntOffset(fCol * frameW, fRow * frameH),
                            srcSize = IntSize(frameW, frameH),
                            dstOffset = IntOffset(
                                (npc.position.x + offsetX).toInt(),
                                (npc.position.y + offsetY).toInt()
                            ),
                            dstSize = IntSize(targetW.toInt(), targetH.toInt()),
                            filterQuality = FilterQuality.None
                        )
                        npc.speechBubbleText?.let { phrase ->
                            drawNpcSpeechBubble(
                                textMeasurer = textMeasurer,
                                text = phrase,
                                anchorCenterX = npc.position.x + charWidthPx / 2f,
                                anchorTopY = npc.position.y + offsetY - tileSizePx * 0.16f,
                                tileSizePx = tileSizePx
                            )
                        }
                    })
                }
                if (isPlayerVisible) {
                    val playerSortY = playerState.position.y + charHeightPx * 0.9f
                    drawables.add(playerSortY to {
                        val pSheet = spriteSet.getSheet(playerState.action, playerState.direction)
                        val pBitmap = playerBitmaps[playerState.action to playerState.direction]
                            ?: playerBitmaps[RpgActionState.IDLE to RpgDirection.S]!!

                        val frameW = pBitmap.width / pSheet.cols
                        val frameH = pBitmap.height / pSheet.rows
                        val rawFrame = playerState.currentFrame % pSheet.totalFrames
                        val safeF = if (pSheet.reverseFrames) {
                            pSheet.totalFrames - 1 - rawFrame
                        } else {
                            rawFrame
                        }
                        val fCol = safeF % pSheet.cols
                        val fRow = safeF / pSheet.cols

                        val ratio = frameW.toFloat() / frameH.toFloat()
                        val targetH = charHeightPx * pSheet.scale
                        val targetW = targetH * ratio

                        val offsetX = (charWidthPx - targetW) / 2f
                        val offsetY = (charHeightPx - targetH) + (charHeightPx * pSheet.yOffsetRatio)

                        drawImage(
                            image = pBitmap,
                            srcOffset = IntOffset(fCol * frameW, fRow * frameH),
                            srcSize = IntSize(frameW, frameH),
                            dstOffset = IntOffset(
                                (playerState.position.x + offsetX).toInt(),
                                (playerState.position.y + offsetY).toInt()
                            ),
                            dstSize = IntSize(targetW.toInt(), targetH.toInt()),
                            filterQuality = FilterQuality.None
                        )
                    })
                }
                drawables.sortedBy { it.first }.forEach { (_, drawBlock) ->
                    drawBlock()
                }
            }
        }
        if (isPlayerVisible) {
            RpgVirtualJoystick(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .navigationBarsPadding()
                    .padding(24.dp)
                    .zIndex(10f),
                onDirectionChanged = { input ->
                    joystickInput = input
                }
            )
        }
        Column(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .navigationBarsPadding()
                .padding(24.dp)
                .zIndex(10f),
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (isNearStarShip) {
                Button(
                    onClick = {
                        joystickInput = Offset.Zero
                        shipState = shipState.copy(
                            phase = ShipPhase.TAKEOFF,
                            delayTimer = 0.55f
                        )
                    },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF4B2E83),
                        contentColor = Color(0xFFFFF8EB)
                    )
                ) {
                    Text(
                        text = "Улететь",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
            if (nearbyBuildingDoor != null) {
                Button(
                    onClick = {
// TODO: обработка входа в здание nearbyBuildingDoor
                    },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF6D4C2F),
                        contentColor = Color(0xFFFFF8EB)
                    )
                ) {
                    Text(
                        text = "Войти",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
            if (nearbyNpc != null) {
                Button(
                    onClick = {
// TODO: обработка диалога с жителем nearbyNpc
                    },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF3E6B48),
                        contentColor = Color(0xFFFFF8EB)
                    )
                ) {
                    Text(
                        text = "Поговорить",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
        }
    }
}