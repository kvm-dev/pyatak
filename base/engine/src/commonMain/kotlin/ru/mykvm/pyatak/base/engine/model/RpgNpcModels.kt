package ru.mykvm.pyatak.base.engine.model

import androidx.compose.ui.geometry.Offset
import org.jetbrains.compose.resources.DrawableResource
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


enum class RpgNpcFacing {
    LEFT, RIGHT, UP, DOWN
}

sealed interface RpgNpcAction {
    data object Idle : RpgNpcAction
    data object Walk : RpgNpcAction
    data object LookTelescope : RpgNpcAction
    data object Dance : RpgNpcAction
    data object ShootUp : RpgNpcAction
    data object Reload : RpgNpcAction
}

data class RpgNpcSheetInfo(
    val resource: DrawableResource,
    val cols: Int,
    val rows: Int,
    val totalFrames: Int = cols * rows,
    val scale: Float = 1f,
    val validFrames: List<Int>? = null
)

enum class RpgNpcType {
    CLEANER,
    ASTRONOMER,
    FACTORY_WORKER,
    ITEMS_TRADER,
    COOK_TRADER,
    RACER,
    MAYOR,
    GRANDMOTHER,
    GRANDFATHER,
    SHERIFF,
    OFFICER,
    GRAND_DOC,
    NURSE,
    SOLDIER,
    PIG_BOY,
    PIG_GIRL
}

data class RpgNpcState(
    val id: String,
    val type: RpgNpcType,
    val homePosition: Offset,
    val position: Offset,
    val facing: RpgNpcFacing = RpgNpcFacing.RIGHT,
    val action: RpgNpcAction = RpgNpcAction.Idle,
    val currentFrame: Int = 0,
    val stateTimer: Float = 0f,
    val patrolRangePx: Float = 0f,
    val patrolWidthPx: Float = 0f,
    val patrolHeightPx: Float = 0f,
    val moveSpeed: Float = 55f,
    val isInteractingWithPlayer: Boolean = false,
    val speechBubbleText: String? = null,
    val speechTimer: Float = 3f
)

fun getRpgNpcAmbientPhrases(type: RpgNpcType): List<String> {
    return when (type) {
        RpgNpcType.PIG_BOY -> listOf(
            "Догоняй, если сможешь! Я быстрее!",
            "Смотри, как я умею разгоняться!",
            "Вот вырасту — тоже стану гонщиком!",
            "Кто последний до перекрёстка, тот варёный жёлудь!"
        )
        RpgNpcType.PIG_GIRL -> listOf(
            "А вот и не обгонишь! Я всё равно быстрее!",
            "Хи-хи, бежим наперегонки до участка!",
            "Шериф разрешил нам бегать только по дорожке!",
            "Уф, ну и жара сегодня в пустыне!"
        )
        RpgNpcType.SOLDIER -> listOf(
            "Так точно! Патрулирую периметр базы!",
            "Оружие всегда должно быть проверено и готово!",
            "Ни один враг не проскочит мимо моего поста!",
            "Эх, скорее бы смениться с дежурства..."
        )
        RpgNpcType.OFFICER -> listOf(
            "Смирно! На базе всё под строгим контролем!",
            "Песчаная буря не помеха для боевой подготовки!",
            "Гражданским за периметр базы без пропуска нельзя.",
            "Порядок и дисциплина — залог безопасности города!"
        )
        RpgNpcType.GRAND_DOC -> listOf(
            "Не забывайте пить больше воды в такую жару!",
            "Здоровье жителей — наша главная забота.",
            "Если натрёте мозоли от бега по пустыне — заходите!",
            "Кхм, надо бы пополнить запасы целебных трав..."
        )
        RpgNpcType.NURSE -> listOf(
            "Добро пожаловать в городскую больницу!",
            "Главврач сегодня в отличном настроении!",
            "Не перегревайтесь на солнце, носите головной убор!",
            "У нас всегда найдётся пластырь и прохладная вода!"
        )
        RpgNpcType.SHERIFF -> listOf(
            "В этом городе закон — это я! Хрю-хрю!",
            "Тихо сегодня в пустыне... даже слишком тихо.",
            "Пиф-паф! Эх, скучновато на посту!",
            "Следи за порядком, путник, шериф не дремлет!"
        )
        RpgNpcType.GRANDMOTHER -> listOf(
            "Ох, испекла бы пирожков, да песок на зубах хрустит...",
            "Дед, ты опять свою кепку на солнце забыл!",
            "Какая славная молодёжь нынче пошла!",
            "Помню, раньше на этом месте одни барханы были..."
        )
        RpgNpcType.GRANDFATHER -> listOf(
            "Эх, в мои годы я быстрее этого гонщика бегал!",
            "Кхм-кхм... Погода сегодня к дождю, чувствую!",
            "Бабуля, где мои очки? Опять куда-то запропастились...",
            "Хороший городок у нас, тихий и спокойный."
        )
        RpgNpcType.RACER -> listOf(
            "Врум-врум! Иду на рекорд круга!",
            "Бип-бип, хрюк-хрюк, врум-врум",
            "Отличное сцепление на поворотах!",
            "Ещё пара кругов для разогрева!"
        )
        RpgNpcType.MAYOR -> listOf(
            "Мой город процветает с каждым днём!",
            "Хм, нужно проверить бюджет на ремонт дорог...",
            "Просто позови меня, если нужно распилить бюджет...",
            "Мои финансы и мое благополучие — превыше всего!"
        )
        RpgNpcType.CLEANER -> listOf(
            "Опять песок намело...",
            "Только подмёл — и снова пыль!",
            "Чистота — залог порядка на Арахисе!",
            "Эх, ветер сегодня разгулялся..."
        )
        RpgNpcType.ASTRONOMER -> listOf(
            "Звёзды сегодня необычно яркие...",
            "Хм, созвездие Пятачка сместилось!",
            "Какой редкий парад планет!",
            "Нужно записать эти координаты..."
        )
        RpgNpcType.FACTORY_WORKER -> listOf(
            "Шестерёнки крутятся без перебоя!",
            "На фабрике сегодня жаркая смена...",
            "Нужно проверить давление в котлах.",
            "Без нас весь город бы встал!"
        )
        RpgNpcType.ITEMS_TRADER -> listOf(
            "Подходи, налетай! Редкие находки!",
            "Отличные товары со всех концов галактики",
            "Только сегодня — скидка для путников!",
            "Ищешь что-то особенное? У меня всё есть!"
        )
        RpgNpcType.COOK_TRADER -> listOf(
            "Свежая выпечка! С пылу с жару!",
            "Попробуй фирменную похлёбку с трюфелями!",
            "Лучший перекус перед долгой дорогой!",
            "М-м-м, какой аромат специй..."
        )
    }
}

fun getRpgNpcSheet(type: RpgNpcType, action: RpgNpcAction, facing: RpgNpcFacing): RpgNpcSheetInfo {
    return when (type) {
        RpgNpcType.PIG_BOY -> when (action) {
            RpgNpcAction.Walk -> if (facing == RpgNpcFacing.UP) {
                RpgNpcSheetInfo(Res.drawable.pigBoySprintN, cols = 8, rows = 8)
            } else {
                RpgNpcSheetInfo(Res.drawable.pigBoySprintS, cols = 8, rows = 8, scale = 0.9f)
            }
            else -> if (facing == RpgNpcFacing.RIGHT) {
                RpgNpcSheetInfo(Res.drawable.pigBoyIdleE, cols = 8, rows = 8)
            } else {
                RpgNpcSheetInfo(Res.drawable.pigBoyIdleW, cols = 8, rows = 8)
            }
        }

        RpgNpcType.PIG_GIRL -> when (action) {
            RpgNpcAction.Walk -> if (facing == RpgNpcFacing.UP) {
                RpgNpcSheetInfo(Res.drawable.pigGirlSprintN, cols = 8, rows = 8)
            } else {
                RpgNpcSheetInfo(Res.drawable.pigGirlSprintS, cols = 8, rows = 8)
            }
            else -> if (facing == RpgNpcFacing.RIGHT) {
                RpgNpcSheetInfo(Res.drawable.pigGirlIdleE, cols = 8, rows = 8, scale = 0.73f)
            } else {
                RpgNpcSheetInfo(Res.drawable.pigGirlIdleW, cols = 8, rows = 8, scale = 0.73f)
            }
        }

        RpgNpcType.SOLDIER -> when (action) {
            RpgNpcAction.Walk -> if (facing == RpgNpcFacing.RIGHT) {
                RpgNpcSheetInfo(Res.drawable.soldierPigWalkE, cols = 8, rows = 8, scale = 0.9f)
            } else {
                RpgNpcSheetInfo(Res.drawable.soldierPigWalkW, cols = 8, rows = 8, scale = 0.9f)
            }
            RpgNpcAction.Reload -> if (facing == RpgNpcFacing.RIGHT) {
                RpgNpcSheetInfo(
                    resource = Res.drawable.soldierPigReloadE,
                    cols = 7,
                    rows = 6,
                    scale = 0.9f,
                    totalFrames = 40 // кадры 0..39, пустые 40 и 41 в конце не затрагиваются
                )
            } else {
                RpgNpcSheetInfo(
                    resource = Res.drawable.soldierPigReloadW,
                    cols = 7,
                    rows = 6,
                    scale = 0.9f,
                    totalFrames = 40,
                    validFrames = (0..34).toList() + (37..41).toList() // пропускаем пустые ячейки 35 и 36!
                )
            }
            else -> RpgNpcSheetInfo(Res.drawable.soldierPigIdle, cols = 8, rows = 8)
        }

        RpgNpcType.OFFICER -> RpgNpcSheetInfo(Res.drawable.officerIdle, cols = 8, rows = 8)
        RpgNpcType.GRAND_DOC -> RpgNpcSheetInfo(Res.drawable.grandDocIdle, cols = 8, rows = 8)
        RpgNpcType.NURSE -> RpgNpcSheetInfo(Res.drawable.nurseIdle, cols = 8, rows = 8)

        RpgNpcType.SHERIFF -> when (action) {
            RpgNpcAction.Walk -> if (facing == RpgNpcFacing.RIGHT) {
                RpgNpcSheetInfo(Res.drawable.sheriffWalkE, cols = 8, rows = 8, scale = 0.9f)
            } else {
                RpgNpcSheetInfo(Res.drawable.sheriffWalkW, cols = 8, rows = 8, scale = 0.9f)
            }
            RpgNpcAction.Dance -> RpgNpcSheetInfo(Res.drawable.sheriffDance, cols = 8, rows = 8, scale = 0.9f)
            RpgNpcAction.ShootUp -> RpgNpcSheetInfo(Res.drawable.sheriffShootingUp, cols = 8, rows = 8)
            else -> RpgNpcSheetInfo(Res.drawable.sheriffIdle, cols = 8, rows = 8)
        }

        RpgNpcType.GRANDMOTHER -> if (facing == RpgNpcFacing.RIGHT) {
            RpgNpcSheetInfo(Res.drawable.grandMotherIdleE, cols = 8, rows = 8)
        } else {
            RpgNpcSheetInfo(Res.drawable.grandMotherIdleW, cols = 8, rows = 8)
        }

        RpgNpcType.GRANDFATHER -> if (facing == RpgNpcFacing.RIGHT) {
            RpgNpcSheetInfo(Res.drawable.grandFatherIdleE, cols = 8, rows = 8)
        } else {
            RpgNpcSheetInfo(Res.drawable.grandFatherIdleW, cols = 8, rows = 8)
        }

        RpgNpcType.MAYOR -> when (action) {
            RpgNpcAction.Walk -> if (facing == RpgNpcFacing.RIGHT) {
                RpgNpcSheetInfo(Res.drawable.mayorWalkE, cols = 8, rows = 8)
            } else {
                RpgNpcSheetInfo(Res.drawable.mayorWalkW, cols = 8, rows = 8)
            }
            else -> RpgNpcSheetInfo(Res.drawable.mayorIdle, cols = 8, rows = 8, scale = 0.92f)
        }

        RpgNpcType.RACER -> when (action) {
            RpgNpcAction.Walk -> when (facing) {
                RpgNpcFacing.RIGHT -> RpgNpcSheetInfo(Res.drawable.racerSprintE, cols = 8, rows = 8, scale = 0.85f)
                RpgNpcFacing.LEFT -> RpgNpcSheetInfo(Res.drawable.racerSprintW, cols = 8, rows = 8, scale = 0.85f)
                RpgNpcFacing.UP -> RpgNpcSheetInfo(Res.drawable.racerSprintN, cols = 8, rows = 8)
                RpgNpcFacing.DOWN -> RpgNpcSheetInfo(Res.drawable.racerSprintS, cols = 8, rows = 8)
            }
            else -> RpgNpcSheetInfo(Res.drawable.racerIdle, cols = 8, rows = 8)
        }

        RpgNpcType.CLEANER -> when (action) {
            RpgNpcAction.Walk -> if (facing == RpgNpcFacing.RIGHT) {
                RpgNpcSheetInfo(Res.drawable.cleanerWalkE, cols = 5, rows = 5)
            } else {
                RpgNpcSheetInfo(Res.drawable.cleanerWalkW, cols = 5, rows = 5)
            }
            else -> if (facing == RpgNpcFacing.RIGHT) {
                RpgNpcSheetInfo(Res.drawable.cleanerIdleE, cols = 8, rows = 8)
            } else {
                RpgNpcSheetInfo(Res.drawable.cleanerIdleW, cols = 8, rows = 8)
            }
        }

        RpgNpcType.ASTRONOMER -> when (action) {
            RpgNpcAction.LookTelescope -> if (facing == RpgNpcFacing.RIGHT) {
                RpgNpcSheetInfo(Res.drawable.astronomerTelescopeE, cols = 5, rows = 5, scale = 0.86f)
            } else {
                RpgNpcSheetInfo(Res.drawable.astronomerTelescopeW, cols = 5, rows = 5, scale = 0.86f)
            }
            else -> if (facing == RpgNpcFacing.RIGHT) {
                RpgNpcSheetInfo(Res.drawable.astronomerIdleE, cols = 8, rows = 7)
            } else {
                RpgNpcSheetInfo(Res.drawable.astronomerIdleW, cols = 8, rows = 7)
            }
        }

        RpgNpcType.FACTORY_WORKER -> when (action) {
            RpgNpcAction.Walk -> if (facing == RpgNpcFacing.UP) {
                RpgNpcSheetInfo(Res.drawable.factoryWorkerWalkN, cols = 8, rows = 8, scale = 0.86f)
            } else {
                RpgNpcSheetInfo(Res.drawable.factoryWorkerWalkS, cols = 8, rows = 8)
            }
            else -> if (facing == RpgNpcFacing.RIGHT) {
                RpgNpcSheetInfo(Res.drawable.factoryWorkerIdleE, cols = 8, rows = 8)
            } else {
                RpgNpcSheetInfo(Res.drawable.factoryWorkerIdleW, cols = 8, rows = 8)
            }
        }

        RpgNpcType.ITEMS_TRADER -> {
            RpgNpcSheetInfo(Res.drawable.basicTraderIdle, cols = 8, rows = 8)
        }

        RpgNpcType.COOK_TRADER -> if (facing == RpgNpcFacing.RIGHT) {
            RpgNpcSheetInfo(Res.drawable.cookTraderIdleE, cols = 8, rows = 8)
        } else {
            RpgNpcSheetInfo(Res.drawable.cookTraderIdleW, cols = 8, rows = 8)
        }
    }
}