package ru.mykvm.pyatak.base.engine.rpg

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import ru.mykvm.pyatak.base.engine.model.RpgNpcAction
import ru.mykvm.pyatak.base.engine.model.RpgNpcFacing
import ru.mykvm.pyatak.base.engine.model.RpgNpcState
import ru.mykvm.pyatak.base.engine.model.RpgNpcType
import ru.mykvm.pyatak.base.engine.model.getRpgNpcAmbientPhrases
import ru.mykvm.pyatak.base.engine.model.getRpgNpcSheet
import kotlin.math.hypot
import kotlin.random.Random

fun updateRpgNpc(
    npc: RpgNpcState,
    playerCenter: Offset,
    npcWidthPx: Float,
    npcHeightPx: Float,
    tileSizePx: Float,
    dt: Float,
    advanceFrame: Boolean
): RpgNpcState {
    val npcCenter = Offset(
        npc.position.x + npcWidthPx / 2f,
        npc.position.y + npcHeightPx / 2f
    )
    val distanceToPlayer = hypot(playerCenter.x - npcCenter.x, playerCenter.y - npcCenter.y)
    val interactionRadius = tileSizePx * 1.8f
    val isPlayerNear = distanceToPlayer <= interactionRadius

    var nextPos = npc.position
    var nextFacing = npc.facing
    var nextAction = npc.action
    var nextTimer = npc.stateTimer - dt

    var nextSpeechText = npc.speechBubbleText
    var nextSpeechTimer = npc.speechTimer - dt

    if (isPlayerNear) {
        // Игрок подошёл близко: прячем облачко и переводим в Idle
        nextSpeechText = null
        nextSpeechTimer = Random.nextFloat() * 3f + 3f
        nextAction = RpgNpcAction.Idle

        // Поворачиваем к игроку тех NPC, у кого есть Idle влево и вправо
        nextFacing = when (npc.type) {
            RpgNpcType.ITEMS_TRADER,
            RpgNpcType.RACER,
            RpgNpcType.MAYOR,
            RpgNpcType.SHERIFF,
            RpgNpcType.OFFICER,
            RpgNpcType.GRAND_DOC,
            RpgNpcType.NURSE,
            RpgNpcType.SOLDIER -> RpgNpcFacing.DOWN
            else -> if (playerCenter.x < npcCenter.x) RpgNpcFacing.LEFT else RpgNpcFacing.RIGHT
        }

        if (nextTimer < 0.5f) nextTimer = 0.5f
    } else {
        // Игрок на расстоянии: периодически показываем случайную фразу
        if (nextSpeechTimer <= 0f) {
            if (nextSpeechText != null) {
                nextSpeechText = null
                nextSpeechTimer = Random.nextFloat() * 3f + 4f
            } else {
                val phrases = getRpgNpcAmbientPhrases(npc.type)
                nextSpeechText = phrases.random()
                nextSpeechTimer = 3.5f
            }
        }

        when (npc.type) {
            RpgNpcType.SOLDIER -> {
                if (nextAction == RpgNpcAction.Walk) {
                    val dirSign = if (nextFacing == RpgNpcFacing.RIGHT) 1f else -1f
                    val targetX = npc.position.x + dirSign * npc.moveSpeed * dt
                    val minX = npc.homePosition.x - npc.patrolRangePx
                    val maxX = npc.homePosition.x + npc.patrolRangePx

                    if (targetX <= minX || targetX >= maxX) {
                        val stoppedAtLeft = targetX <= minX
                        nextPos = Offset(targetX.coerceIn(minX, maxX), npc.position.y)
                        if (Random.nextBoolean()) {
                            nextAction = RpgNpcAction.Reload
                            nextFacing = if (stoppedAtLeft) RpgNpcFacing.LEFT else RpgNpcFacing.RIGHT
                            nextTimer = 1.7f // 40 кадров на 24 FPS ≈ 1.67 сек (ровно 1 цикл перезарядки)
                        } else {
                            nextAction = RpgNpcAction.Idle
                            nextFacing = RpgNpcFacing.DOWN
                            nextTimer = Random.nextFloat() * 2f + 1.5f
                        }
                    } else {
                        nextPos = Offset(targetX, npc.position.y)
                    }
                } else {
                    if (nextTimer <= 0f) {
                        nextAction = RpgNpcAction.Walk
                        nextFacing = if (npc.position.x <= npc.homePosition.x) {
                            RpgNpcFacing.RIGHT
                        } else {
                            RpgNpcFacing.LEFT
                        }
                    }
                }
            }

            RpgNpcType.SHERIFF -> {
                if (nextAction == RpgNpcAction.Walk) {
                    val dirSign = if (nextFacing == RpgNpcFacing.RIGHT) 1f else -1f
                    val targetX = npc.position.x + dirSign * npc.moveSpeed * dt
                    val minX = npc.homePosition.x - npc.patrolRangePx
                    val maxX = npc.homePosition.x + npc.patrolRangePx

                    if (targetX <= minX || targetX >= maxX) {
                        nextPos = Offset(targetX.coerceIn(minX, maxX), npc.position.y)
                        nextFacing = RpgNpcFacing.DOWN
                        // Выбираем случайное занятие на месте: постоять, потанцевать или пострелять вверх
                        nextAction = when (Random.nextInt(10)) {
                            in 0..3 -> RpgNpcAction.Idle
                            in 4..6 -> RpgNpcAction.Dance
                            else -> RpgNpcAction.ShootUp
                        }
                        nextTimer = Random.nextFloat() * 1.5f + 2.5f
                    } else {
                        nextPos = Offset(targetX, npc.position.y)
                    }
                } else {
                    if (nextTimer <= 0f) {
                        nextAction = RpgNpcAction.Walk
                        nextFacing = if (npc.position.x <= npc.homePosition.x) {
                            RpgNpcFacing.RIGHT
                        } else {
                            RpgNpcFacing.LEFT
                        }
                    }
                }
            }

            RpgNpcType.MAYOR -> {
                if (nextAction == RpgNpcAction.Walk) {
                    val dirSign = if (nextFacing == RpgNpcFacing.RIGHT) 1f else -1f
                    val targetX = npc.position.x + dirSign * npc.moveSpeed * dt
                    val minX = npc.homePosition.x - npc.patrolRangePx
                    val maxX = npc.homePosition.x + npc.patrolRangePx

                    if (targetX <= minX) {
                        nextPos = Offset(minX, npc.position.y)
                        nextAction = RpgNpcAction.Idle
                        nextFacing = RpgNpcFacing.DOWN
                        nextTimer = Random.nextFloat() * 2.5f + 2.0f
                    } else if (targetX >= maxX) {
                        nextPos = Offset(maxX, npc.position.y)
                        nextAction = RpgNpcAction.Idle
                        nextFacing = RpgNpcFacing.DOWN
                        nextTimer = Random.nextFloat() * 2.5f + 2.0f
                    } else {
                        nextPos = Offset(targetX, npc.position.y)
                    }
                } else {
                    if (nextTimer <= 0f) {
                        nextAction = RpgNpcAction.Walk
                        nextFacing = if (npc.position.x <= npc.homePosition.x) {
                            RpgNpcFacing.RIGHT
                        } else {
                            RpgNpcFacing.LEFT
                        }
                    }
                }
            }

            RpgNpcType.RACER -> {
                nextAction = RpgNpcAction.Walk
                val minX = npc.homePosition.x
                val maxX = npc.homePosition.x + npc.patrolWidthPx
                val minY = npc.homePosition.y
                val maxY = npc.homePosition.y + npc.patrolHeightPx
                val step = npc.moveSpeed * dt
                val eps = 2f

                // Определяем текущую сторону круга строго по координатам, чтобы после Idle не было рывков
                val onTopEdge = kotlin.math.abs(npc.position.y - minY) <= eps && npc.position.x < maxX - eps
                val onRightEdge = kotlin.math.abs(npc.position.x - maxX) <= eps && npc.position.y < maxY - eps
                val onBottomEdge = kotlin.math.abs(npc.position.y - maxY) <= eps && npc.position.x > minX + eps

                when {
                    onTopEdge -> {
                        val targetX = npc.position.x + step
                        if (targetX >= maxX) {
                            nextPos = Offset(maxX, minY)
                            nextFacing = RpgNpcFacing.DOWN
                        } else {
                            nextPos = Offset(targetX, minY)
                            nextFacing = RpgNpcFacing.RIGHT
                        }
                    }
                    onRightEdge -> {
                        val targetY = npc.position.y + step
                        if (targetY >= maxY) {
                            nextPos = Offset(maxX, maxY)
                            nextFacing = RpgNpcFacing.LEFT
                        } else {
                            nextPos = Offset(maxX, targetY)
                            nextFacing = RpgNpcFacing.DOWN
                        }
                    }
                    onBottomEdge -> {
                        val targetX = npc.position.x - step
                        if (targetX <= minX) {
                            nextPos = Offset(minX, maxY)
                            nextFacing = RpgNpcFacing.UP
                        } else {
                            nextPos = Offset(targetX, maxY)
                            nextFacing = RpgNpcFacing.LEFT
                        }
                    }
                    else -> {
                        // Левая сторона трассы (движение вверх)
                        val targetY = npc.position.y - step
                        if (targetY <= minY) {
                            nextPos = Offset(minX, minY)
                            nextFacing = RpgNpcFacing.RIGHT
                        } else {
                            nextPos = Offset(minX, targetY)
                            nextFacing = RpgNpcFacing.UP
                        }
                    }
                }
            }

            RpgNpcType.CLEANER -> {
                if (nextAction == RpgNpcAction.Walk) {
                    val dirSign = if (nextFacing == RpgNpcFacing.RIGHT) 1f else -1f
                    val targetX = npc.position.x + dirSign * npc.moveSpeed * dt
                    val minX = npc.homePosition.x - npc.patrolRangePx
                    val maxX = npc.homePosition.x + npc.patrolRangePx

                    if (targetX <= minX) {
                        nextPos = Offset(minX, npc.position.y)
                        nextAction = RpgNpcAction.Idle
                        nextFacing = RpgNpcFacing.LEFT
                        nextTimer = Random.nextFloat() * 2f + 1.5f
                    } else if (targetX >= maxX) {
                        nextPos = Offset(maxX, npc.position.y)
                        nextAction = RpgNpcAction.Idle
                        nextFacing = RpgNpcFacing.RIGHT
                        nextTimer = Random.nextFloat() * 2f + 1.5f
                    } else {
                        nextPos = Offset(targetX, npc.position.y)
                    }
                } else {
                    if (nextTimer <= 0f) {
                        nextAction = RpgNpcAction.Walk
                        nextFacing = if (npc.position.x <= npc.homePosition.x) {
                            RpgNpcFacing.RIGHT
                        } else {
                            RpgNpcFacing.LEFT
                        }
                    }
                }
            }

            RpgNpcType.ASTRONOMER -> {
                if (nextTimer <= 0f) {
                    if (nextAction == RpgNpcAction.LookTelescope) {
                        nextAction = RpgNpcAction.Idle
                        nextTimer = Random.nextFloat() * 2.5f + 2.0f
                    } else {
                        nextAction = RpgNpcAction.LookTelescope
                        nextFacing = if (Random.nextBoolean()) RpgNpcFacing.RIGHT else RpgNpcFacing.LEFT
                        nextTimer = Random.nextFloat() * 3.0f + 3.0f
                    }
                }
            }

            RpgNpcType.FACTORY_WORKER,
            RpgNpcType.PIG_BOY,
            RpgNpcType.PIG_GIRL -> {
                if (nextAction == RpgNpcAction.Walk) {
                    val dirSign = if (nextFacing == RpgNpcFacing.DOWN) 1f else -1f
                    val targetY = npc.position.y + dirSign * npc.moveSpeed * dt
                    val minY = npc.homePosition.y - npc.patrolRangePx
                    val maxY = npc.homePosition.y + npc.patrolRangePx

                    if (targetY <= minY) {
                        nextPos = Offset(npc.position.x, minY)
                        nextAction = RpgNpcAction.Idle
                        nextFacing = if (Random.nextBoolean()) RpgNpcFacing.LEFT else RpgNpcFacing.RIGHT
                        nextTimer = Random.nextFloat() * 1.5f + 1.0f
                    } else if (targetY >= maxY) {
                        nextPos = Offset(npc.position.x, maxY)
                        nextAction = RpgNpcAction.Idle
                        nextFacing = if (Random.nextBoolean()) RpgNpcFacing.LEFT else RpgNpcFacing.RIGHT
                        nextTimer = Random.nextFloat() * 1.5f + 1.0f
                    } else {
                        nextPos = Offset(npc.position.x, targetY)
                    }
                } else {
                    if (nextTimer <= 0f) {
                        nextAction = RpgNpcAction.Walk
                        nextFacing = if (npc.position.y <= npc.homePosition.y) {
                            RpgNpcFacing.DOWN
                        } else {
                            RpgNpcFacing.UP
                        }
                    }
                }
            }

            RpgNpcType.COOK_TRADER,
            RpgNpcType.GRANDMOTHER,
            RpgNpcType.GRANDFATHER -> {
                nextAction = RpgNpcAction.Idle
                if (nextTimer <= 0f) {
                    nextFacing = if (nextFacing == RpgNpcFacing.RIGHT) RpgNpcFacing.LEFT else RpgNpcFacing.RIGHT
                    nextTimer = Random.nextFloat() * 3f + 2.5f
                }
            }

            RpgNpcType.ITEMS_TRADER,
            RpgNpcType.OFFICER,
            RpgNpcType.GRAND_DOC,
            RpgNpcType.NURSE -> {
                nextAction = RpgNpcAction.Idle
                nextFacing = RpgNpcFacing.DOWN
            }
        }
    }

    val sheetInfo = getRpgNpcSheet(npc.type, nextAction, nextFacing)
    var nextFrame = if (nextAction != npc.action || nextFacing != npc.facing) {
        0
    } else {
        npc.currentFrame
    }

    if (advanceFrame) {
        nextFrame = (nextFrame + 1) % sheetInfo.totalFrames
    }

    return npc.copy(
        position = nextPos,
        facing = nextFacing,
        action = nextAction,
        currentFrame = nextFrame,
        stateTimer = nextTimer,
        isInteractingWithPlayer = isPlayerNear,
        speechBubbleText = nextSpeechText,
        speechTimer = nextSpeechTimer
    )
}

fun isCollidingWithAnyNpc(
    playerPos: Offset,
    charWidthPx: Float,
    charHeightPx: Float,
    npcs: List<RpgNpcState>
): Boolean {
    val playerFootRect = Rect(
        left = playerPos.x + charWidthPx * 0.23f,
        top = playerPos.y + charHeightPx * 0.62f,
        right = playerPos.x + charWidthPx * 0.77f,
        bottom = playerPos.y + charHeightPx * 0.96f
    )

    return npcs.any { npc ->
        val npcFootRect = Rect(
            left = npc.position.x + charWidthPx * 0.23f,
            top = npc.position.y + charHeightPx * 0.62f,
            right = npc.position.x + charWidthPx * 0.77f,
            bottom = npc.position.y + charHeightPx * 0.96f
        )
        playerFootRect.overlaps(npcFootRect)
    }
}