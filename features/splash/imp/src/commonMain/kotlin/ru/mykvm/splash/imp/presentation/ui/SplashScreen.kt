package ru.mykvm.splash.imp.presentation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.koin.compose.viewmodel.koinViewModel
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect
import ru.mykvm.pyatak.base.engine.ComposeResources.doll
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_fur_coat
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_fur_coat_cell
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_seven_league_boots
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_seven_league_boots_cell
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_slingshot
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_slingshot_cell
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_warm_hat
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_warm_hat_cell
import ru.mykvm.pyatak.base.engine.components.CharacterScreen
import ru.mykvm.pyatak.base.engine.components.IntroStory
import ru.mykvm.pyatak.base.engine.components.TicketScanner
import ru.mykvm.pyatak.base.engine.hero.HeroStats
import ru.mykvm.pyatak.base.engine.hero.HeroType
import ru.mykvm.pyatak.base.engine.model.Character
import ru.mykvm.pyatak.base.engine.model.CharacterStats
import ru.mykvm.pyatak.base.engine.model.Crew
import ru.mykvm.pyatak.base.engine.model.EquipmentSlotType
import ru.mykvm.pyatak.base.engine.model.GameItem
import ru.mykvm.splash.imp.ComposeResources.Res
import ru.mykvm.splash.imp.presentation.viewmodel.SplashScreenViewModel

@Composable
fun SplashScreen(viewModel: SplashScreenViewModel = koinViewModel(), onNavigateToHome: () -> Unit, onNavigationAuthorization: () -> Unit, modifier: Modifier) {

    val state by viewModel.collectAsState()

    viewModel.collectSideEffect { sideEffect ->
        when (sideEffect) {
            SplashScreenSideEffects.NAVIGATE_TO_AUTHORIZED_ZONE_SIDE_EFFECT -> { onNavigateToHome() }
            SplashScreenSideEffects.NAVIGATE_TO_AUTHORIZATION_ZONE_SIDE_EFFECT -> { onNavigationAuthorization() }
        }
    }

    when(state){
        SplashScreenViewState.Idle -> {
            viewModel.intentHandler(SplashScreenIntents.InitViewModelIntent)
        }

        SplashScreenViewState.Loading-> {
            HeroStats.humanPlayerHealth = 8
//            Platformer(
//                gameMap = lostCityLevel,
//                enemyData = lostCityEnemies,
//                initialTeamClasses = listOf(
//                    HeroType.HUNTSMAN,
//                    HeroType.GIRL_BOW,
//                    HeroType.BOY_SWORD
//                ),
//                onGameOver = {
//                    // 💀 Сработает, если вся тройка погибла
//                    println("Игра Окончена: команда полностью разбита!")
//                    // Здесь можно открыть экран поражения или сделать рестарт
//                },
//                onLevelComplete = { resources, deadHeroes ->
//                    // 🎉 Сработает, когда на карте не осталось живых врагов
//                    println("Уровень успешно завершен!")
//
//                    // Пример обработки собранных ресурсов:
//                    resources.forEach { (resourceType, count) ->
//                        println("Добыто ресурса ${resourceType.name}: $count шт.")
//                    }
//
//                    // Пример обработки потерь:
//                    if (deadHeroes.isEmpty()) {
//                        println("Идеально! Вся команда выжила.")
//                    } else {
//                        println("Потери в бою: погибшие классы -> ${deadHeroes.joinToString { it.displayName }}")
//                    }
//
//                    // Здесь можно начислить награды в профиль и загрузить следующую карту
//                }
//            )


//            Shooter(
//                backgroundResource = Res.drawable.spaceBackground,
//                hitOverlayResource = Res.drawable.failCannon,
//                initialLives = 3,
//                totalBirdsCount = 15,
//                onFailure = { killedBirds ->
//                    // Переход на экран поражения
//                },
//                onSuccess = { killedBirds, lostLives ->
//                    // Переход на экран победы
//                }
//            )
//            RPG(characterType = RpgCharacterType.BOY)
//            val character = Character(
//                name = "Марк",
//                ticketId = "блабла бла",
//                hp = HeroType.BOY_SWORD.health,
//                money = 1000,
//                stamina = HeroType.BOY_SWORD.stamina,
//                stats = CharacterStats()
//            )
//            val crew = Crew(availableTeam = listOf(HeroType.HUNTSMAN, HeroType.MECHANIC, HeroType.SHAMAN,
//                HeroType.DOCTOR, HeroType.MINER),
//                selectedTeam = listOf(HeroType.HUNTSMAN))
//            val sevenLeagueBoots = GameItem.Equipment(id = "id1", name = "Сапоги скороходы", description = "Прибавляют в скорости бега", iconEquipment = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_seven_league_boots_cell, icon = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_seven_league_boots, slotType = EquipmentSlotType.BOOTS)
//            val slingShot = GameItem.Equipment(id = "id2", name = "Рогатка", description = "Весьма эффективное оружие дальнего боя", iconEquipment = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_slingshot_cell, icon = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_slingshot, slotType = EquipmentSlotType.WEAPON)
//            val hat = GameItem.Equipment(id = "id3", name = "Теплая шапка", description = "Уменьшает негативный эффект в холодных условиях, но наносит негативный эффект в жару", iconEquipment = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_warm_hat_cell, icon = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_warm_hat, slotType = EquipmentSlotType.HEAD)
//            val shuba = GameItem.Equipment(id = "id4", name = "Шуба", description = "Уменьшает негативный эффект в холодных условиях, но наносит негативный эффект в жару", iconEquipment = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_fur_coat_cell, icon = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_fur_coat, slotType = EquipmentSlotType.BODY)
//            val shuba2 = GameItem.Equipment(id = "id5", name = "Шуба", description = "Уменьшает негативный эффект в холодных условиях, но наносит негативный эффект в жару", iconEquipment = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_fur_coat_cell, icon = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_fur_coat, slotType = EquipmentSlotType.BODY)
//            val shuba3 = GameItem.Equipment(id = "id6", name = "Шуба", description = "Уменьшает негативный эффект в холодных условиях, но наносит негативный эффект в жару", iconEquipment = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_fur_coat_cell, icon = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_fur_coat, slotType = EquipmentSlotType.BODY)
//            val shuba4 = GameItem.Equipment(id = "id7", name = "Шуба", description = "Уменьшает негативный эффект в холодных условиях, но наносит негативный эффект в жару", iconEquipment = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_fur_coat_cell, icon = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_fur_coat, slotType = EquipmentSlotType.BODY)
//            val shuba5 = GameItem.Equipment(id = "id8", name = "Шуба", description = "Уменьшает негативный эффект в холодных условиях, но наносит негативный эффект в жару", iconEquipment = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_fur_coat_cell, icon = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_fur_coat, slotType = EquipmentSlotType.BODY)
//
//            val items = listOf(sevenLeagueBoots, slingShot, hat, shuba, shuba2, shuba3, shuba4, shuba5)
//            CharacterScreen(character = character, crew, items = items, headItem = hat, bodyItem = shuba, weaponItem = slingShot, bootsItem = sevenLeagueBoots)

            //test qr
//            var isScannerOpen by remember { mutableStateOf(false) }
//            var scannedCode by remember { mutableStateOf<String?>(null) }
//            Box(modifier = Modifier.fillMaxSize()) {
//                Column(
//                    modifier = Modifier
//                        .fillMaxSize()
//                        .padding(24.dp),
//                    horizontalAlignment = Alignment.CenterHorizontally,
//                    verticalArrangement = Arrangement.Center
//                ) {
//                    Button(onClick = { isScannerOpen = true }) {
//                        Text("Открыть сканер билета")
//                    }
//
//                    scannedCode?.let { code ->
//                        Spacer(modifier = Modifier.height(16.dp))
//                        Text(
//                            text = "Распознанный QR: $code",
//                            style = MaterialTheme.typography.bodyLarge
//                        )
//                    }
//                }
//
//                if (isScannerOpen) {
//                    TicketScanner(
//                        onTicketScanned = { qrData -> /* ... */ },
//                        onCloseClick = { /* ... */ }
//                    )
//                }
//            }
            IntroStory(
                isBoy = false, // true для мальчика (boyRpgIdleN), false для девочки (girlRpgIdleN)
                finishIntro = {
                    // Переход на следующий экран / логика завершения интро
                    println("Интро завершено!")
                }
            )
//            Box(
//                modifier = Modifier
//                    .fillMaxHeight()
//                    .background(
//                        brush = Brush.verticalGradient(
//                            colors = listOf(
//                                AppTheme.colors.mainSplashDark,
//                                AppTheme.colors.secondSplashDark
//                            )
//                        )
//                    )
//            ) {
//
//                Image(
//                    painter = painterResource(drawable.background),
//                    contentDescription = "background",
//                    modifier = Modifier.fillMaxSize(), // Растягиваем на весь экран
//                    contentScale = ContentScale.Crop   // Заполняем экран, мягко обрезая края при необходимости
//                )
//                FlyStarship(modifier = Modifier.width(160.dp).padding(start = 4.dp, top = 6.dp))
//                LoadingLogo(modifier = Modifier.align(Alignment.BottomEnd))
//            }
        }
    }
}
