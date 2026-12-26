package ru.mykvm.pyatak.base.engine.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.imageResource
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.koinInject
import ru.mykvm.pyatak.base.engine.ComposeResources.Res
import ru.mykvm.pyatak.base.engine.ComposeResources.backgroundIntro
import ru.mykvm.pyatak.base.engine.ComposeResources.boyRpgIdleN
import ru.mykvm.pyatak.base.engine.ComposeResources.chewhryakaIdleS
import ru.mykvm.pyatak.base.engine.ComposeResources.chewhryakaTalkS
import ru.mykvm.pyatak.base.engine.ComposeResources.chewhryakaWalkS
import ru.mykvm.pyatak.base.engine.ComposeResources.girlRpgIdleN
import ru.mykvm.pyatak.base.engine.ComposeResources.hryaksoloEatingS
import ru.mykvm.pyatak.base.engine.ComposeResources.hryaksoloIdleS
import ru.mykvm.pyatak.base.engine.ComposeResources.hryaksoloWalkS
import ru.mykvm.pyatak.base.engine.ComposeResources.introGrassTile
import ru.mykvm.pyatak.base.engine.ComposeResources.introHouseTile
import ru.mykvm.pyatak.base.engine.ComposeResources.introTreeTile
import ru.mykvm.pyatak.base.engine.ComposeResources.pigStarShipFlyIng
import ru.mykvm.pyatak.base.engine.model.GameSound
import ru.mykvm.pyatak.base.engine.rpg.drawNpcSpeechBubble
import ru.mykvm.pyatak.base.engine.utils.SoundPlayer
import kotlin.time.Duration.Companion.milliseconds

private enum class IntroStage {
    PIG_WARS_TEXT,
    FADE_TO_VILLAGE,
    VILLAGE_SHIP_LANDING,
    NPC_APPROACHING,
    DIALOGUE,
    FADE_TO_BLACK
}

private data class DialogueReplica(
    val speakerName: String,
    val isHryakSolo: Boolean,
    val text: String
)

@Composable
fun IntroStory(
    isBoy: Boolean = true,
    modifier: Modifier = Modifier,
    finishIntro: () -> Unit = {}
) {
    var stage by remember { mutableStateOf(IntroStage.PIG_WARS_TEXT) }
    val fadeAlpha = remember { Animatable(0f) }
    val textCrawlProgress = remember { Animatable(0f) }
    val shipLandingProgress = remember { Animatable(0f) }
    val npcWalkProgress = remember { Animatable(0f) }
    var currentReplicaIndex by remember { mutableIntStateOf(0) }

    val textMeasurer = rememberTextMeasurer()
    val soundPlayer: SoundPlayer = koinInject()
    val lifecycleOwner = LocalLifecycleOwner.current

    DisposableEffect(lifecycleOwner, soundPlayer) {
        var isMusicPlaying = false

        fun startMusic() {
            if (!isMusicPlaying && stage != IntroStage.FADE_TO_BLACK) {
                soundPlayer.playMusic(GameSound.INTRO_MAIN_SOUND, isLooping = true)
                isMusicPlaying = true
            }
        }

        fun stopMusic() {
            if (isMusicPlaying) {
                soundPlayer.stopMusic()
                isMusicPlaying = false
            }
        }

        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_RESUME, Lifecycle.Event.ON_START -> {
                    startMusic()
                }
                Lifecycle.Event.ON_PAUSE, Lifecycle.Event.ON_STOP -> {
                    stopMusic()
                }
                else -> {}
            }
        }

        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            stopMusic()
        }
    }

    var animTimeMs by remember { mutableLongStateOf(0L) }
    LaunchedEffect(Unit) {
        val startTime = withFrameNanos { it }
        while (true) {
            withFrameNanos { frameTime ->
                animTimeMs = (frameTime - startTime) / 1_000_000L
            }
        }
    }

    val dialogReplicas = remember {
        listOf(
            DialogueReplica(
                speakerName = "Хряк Соло",
                isHryakSolo = true,
                text = "Чухряка, кажется мы приземлились точно по координатам!"
            ),
            DialogueReplica(
                speakerName = "Чухряка",
                isHryakSolo = false,
                text = "Гр-р-р-хряк! (Перевод: Эта планета выглядит спокойно, но опасность близко...)"
            ),
            DialogueReplica(
                speakerName = "Хряк Соло",
                isHryakSolo = true,
                text = "Эй, юный герой! Мы искали именно тебя. Готов ли ты узнать свою судьбу?"
            ),
            DialogueReplica(
                speakerName = "Чухряка",
                isHryakSolo = false,
                text = "Хрю-хрю-у-у! (Перевод: Собирай вещи, твое приключение начинается!)"
            )
        )
    }

    // Управление этапами истории
    LaunchedEffect(stage) {
        when (stage) {
            IntroStage.PIG_WARS_TEXT -> {
                textCrawlProgress.snapTo(0f)
                textCrawlProgress.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(durationMillis = 45_000, easing = LinearEasing)
                )
                delay(2500L.milliseconds)
                stage = IntroStage.FADE_TO_VILLAGE
            }
            IntroStage.FADE_TO_VILLAGE -> {
                fadeAlpha.snapTo(0f)
                fadeAlpha.animateTo(1f, tween(800))
                stage = IntroStage.VILLAGE_SHIP_LANDING
            }
            IntroStage.VILLAGE_SHIP_LANDING -> {
                fadeAlpha.animateTo(0f, tween(800))
                shipLandingProgress.snapTo(0f)
                shipLandingProgress.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(durationMillis = 3500, easing = LinearEasing)
                )
                delay(1000L.milliseconds)
                stage = IntroStage.NPC_APPROACHING
            }
            IntroStage.NPC_APPROACHING -> {
                npcWalkProgress.snapTo(0f)
                npcWalkProgress.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(durationMillis = 3200, easing = LinearEasing)
                )
                stage = IntroStage.DIALOGUE
            }
            IntroStage.FADE_TO_BLACK -> {
                soundPlayer.stopMusic()
                fadeAlpha.animateTo(1f, tween(1000))
                finishIntro()
            }
            else -> {}
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        when (stage) {
            IntroStage.PIG_WARS_TEXT, IntroStage.FADE_TO_VILLAGE -> {
                StarWarsIntroScreen(
                    textProgress = textCrawlProgress.value,
                    onSkip = { stage = IntroStage.FADE_TO_VILLAGE }
                )
            }
            IntroStage.VILLAGE_SHIP_LANDING, IntroStage.NPC_APPROACHING, IntroStage.DIALOGUE, IntroStage.FADE_TO_BLACK -> {
                VillageRpgScene(
                    isBoy = isBoy,
                    animTimeMs = animTimeMs,
                    shipLandingProgress = shipLandingProgress.value,
                    npcWalkProgress = npcWalkProgress.value,
                    stage = stage,
                    currentReplica = if (stage == IntroStage.DIALOGUE) dialogReplicas[currentReplicaIndex] else null,
                    textMeasurer = textMeasurer,
                    onNextDialogue = {
                        if (currentReplicaIndex < dialogReplicas.lastIndex) {
                            currentReplicaIndex++
                        } else {
                            stage = IntroStage.FADE_TO_BLACK
                        }
                    }
                )
            }
        }

        // Затенение между экранами
        if (fadeAlpha.value > 0f) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = fadeAlpha.value.coerceIn(0f, 1f)))
            )
        }
    }
}

@Composable
private fun StarWarsIntroScreen(
    textProgress: Float,
    onSkip: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .clickable { onSkip() }
    ) {
        Image(
            painter = painterResource(Res.drawable.backgroundIntro),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.45f))
        )

        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .clipToBounds(),
            contentAlignment = Alignment.BottomCenter
        ) {
            val screenHeight = maxHeight
            val endOffsetY = -screenHeight * 1.2f
            val currentY = screenHeight + (endOffsetY - screenHeight) * textProgress

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth(0.85f)
                    .graphicsLayer {
                        rotationX = 35f
                        cameraDistance = 10f * density
                        transformOrigin = TransformOrigin(0.5f, 0.8f)
                        translationY = currentY.toPx()
                    }
            ) {
                Text(
                    text = "Не так давно в одной не очень далекой галактике...",
                    color = Color(0xFFFFD700),
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(bottom = 24.dp)
                )

                Text(
                    text = "ЭПИЗОД I\nСВИНАЯ УГРОЗА",
                    color = Color(0xFFFFD700),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(bottom = 24.dp)
                )

                Text(
                    text = "Хрюшевики - верные подданные Лорда Хрюнделя захватили десятки планет.\n\n" +
                            "Легендарные герои Хряк Соло и Чухряка скрываясь от хрюшевиков отправляются в неизведанный уголок галактики на своем космическом корабле в поисках надежды.\n\n" +
                            "Их путь лежит на планету, которая известна нам под названием Земля, где проживает наш юный герой...",
                    color = Color(0xFFFFE81F),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    lineHeight = 28.sp,
                    textAlign = TextAlign.Center
                )
            }
        }

        Text(
            text = "Нажмите, чтобы пропустить",
            color = Color.White.copy(alpha = 0.6f),
            fontSize = 13.sp,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(20.dp)
        )
    }
}

@Composable
private fun VillageRpgScene(
    isBoy: Boolean,
    animTimeMs: Long,
    shipLandingProgress: Float,
    npcWalkProgress: Float,
    stage: IntroStage,
    currentReplica: DialogueReplica?,
    textMeasurer: TextMeasurer,
    onNextDialogue: () -> Unit
) {
    val grassImg = imageResource(Res.drawable.introGrassTile)
    val treeImg = imageResource(Res.drawable.introTreeTile)
    val houseImg = imageResource(Res.drawable.introHouseTile)
    val shipImg = imageResource(Res.drawable.pigStarShipFlyIng)

    val heroIdleImg = imageResource(if (isBoy) Res.drawable.boyRpgIdleN else Res.drawable.girlRpgIdleN)

    val hryakIdleImg = imageResource(Res.drawable.hryaksoloIdleS)
    val hryakWalkImg = imageResource(Res.drawable.hryaksoloWalkS)
    val hryakEatImg = imageResource(Res.drawable.hryaksoloEatingS)

    val chewIdleImg = imageResource(Res.drawable.chewhryakaIdleS)
    val chewWalkImg = imageResource(Res.drawable.chewhryakaWalkS)
    val chewTalkImg = imageResource(Res.drawable.chewhryakaTalkS)

    val frame64 = ((animTimeMs / 100) % 64).toInt()
    val shipFrame25 = ((animTimeMs / 100) % 25).toInt()

    Box(modifier = Modifier.fillMaxSize()) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val canvasW = size.width
            val canvasH = size.height
            val tileSize = canvasW / 14f

            // 1. Трава спрайтом introGrassTile (128x128)
            val grassDim = tileSize * 1.5f
            val gridCols = (canvasW / grassDim).toInt() + 1
            val gridRows = (canvasH / grassDim).toInt() + 1
            for (r in 0 until gridRows) {
                for (c in 0 until gridCols) {
                    drawImage(
                        image = grassImg,
                        dstOffset = IntOffset((c * grassDim).toInt(), (r * grassDim).toInt()),
                        dstSize = IntSize(grassDim.toInt(), grassDim.toInt())
                    )
                }
            }

            // 2. Деревья на локации (introTreeTile 512x512)
            val treeW = tileSize * 2.8f
            val treeH = tileSize * 3.4f
            val treePositions = listOf(
                Offset(canvasW * 0.02f, canvasH * 0.04f),
                Offset(canvasW * 0.85f, canvasH * 0.02f),
                Offset(canvasW * 0.88f, canvasH * 0.22f),
                Offset(canvasW * 0.03f, canvasH * 0.60f),
                Offset(canvasW * 0.86f, canvasH * 0.62f)
            )
            treePositions.forEach { pos ->
                drawImage(
                    image = treeImg,
                    dstOffset = IntOffset(pos.x.toInt(), pos.y.toInt()),
                    dstSize = IntSize(treeW.toInt(), treeH.toInt())
                )
            }

            // 3. Увеличенный дом справа от персонажа (introHouseTile 512x512)
            val houseW = tileSize * 5.4f
            val houseH = tileSize * 4.6f
            val houseX = canvasW * 0.54f
            val houseY = canvasH * 0.22f
            drawImage(
                image = houseImg,
                dstOffset = IntOffset(houseX.toInt(), houseY.toInt()),
                dstSize = IntSize(houseW.toInt(), houseH.toInt())
            )

            // 4. Персонаж (мальчик или девочка) в самом низу экрана
            val heroW = tileSize * 1.35f
            val heroH = tileSize * 1.65f
            val heroX = canvasW * 0.28f
            val heroY = canvasH * 0.74f

            drawSpriteFrame(
                image = heroIdleImg,
                frameIndex = frame64,
                cols = 8,
                rows = 8,
                dstOffset = IntOffset(heroX.toInt(), heroY.toInt()),
                dstSize = IntSize(heroW.toInt(), heroH.toInt())
            )

            // 5. Посадка корабля наверху экрана
            val shipW = tileSize * 4.5f
            val shipH = tileSize * 4.5f
            val shipTargetX = canvasW * 0.20f
            val shipTargetY = -canvasH * 0.01f
            val shipStartY = -shipH * 1.4f
            val currentShipY = shipStartY + (shipTargetY - shipStartY) * shipLandingProgress

            // Тень под кораблем
            if (shipLandingProgress > 0.08f) {
                val shadowAlpha = (shipLandingProgress * 0.5f).coerceAtMost(0.5f)
                val shadowW = shipW * 0.75f * shipLandingProgress
                val shadowH = tileSize * 0.7f * shipLandingProgress
                drawOval(
                    color = Color.Black.copy(alpha = shadowAlpha),
                    topLeft = Offset(shipTargetX + (shipW - shadowW) / 2f, shipTargetY + shipH * 0.75f),
                    size = Size(shadowW, shadowH)
                )
            }

            // Корабль с правильной сеткой (5x5 спрайт-шит)
            drawSpriteFrame(
                image = shipImg,
                frameIndex = shipFrame25,
                cols = 5,
                rows = 5,
                dstOffset = IntOffset(shipTargetX.toInt(), currentShipY.toInt()),
                dstSize = IntSize(shipW.toInt(), shipH.toInt())
            )

            // 6. Персонажи Хряк Соло и Чухряка
            if (stage != IntroStage.VILLAGE_SHIP_LANDING || shipLandingProgress >= 1f) {
                val npcStartX = shipTargetX + shipW * 0.20f
                val npcStartY = shipTargetY + shipH * 0.50f
                val npcTargetY = heroY - tileSize * 1.3f

                val hryakX = npcStartX + tileSize * 0.7f
                val chewX = npcStartX
                val hryakY = npcStartY + (npcTargetY - npcStartY) * npcWalkProgress
                val chewY = npcStartY + (npcTargetY - npcStartY) * npcWalkProgress

                val npcW = tileSize * 1.3f
                val npcH = tileSize * 1.6f

                val (hryakSprite, chewSprite) = when {
                    npcWalkProgress < 1f && stage == IntroStage.NPC_APPROACHING -> {
                        hryakWalkImg to chewWalkImg
                    }
                    stage == IntroStage.DIALOGUE || stage == IntroStage.FADE_TO_BLACK -> {
                        hryakEatImg to chewTalkImg
                    }
                    else -> {
                        hryakIdleImg to chewIdleImg
                    }
                }

                // Отрисовка Хряка Соло
                drawSpriteFrame(
                    image = hryakSprite,
                    frameIndex = frame64,
                    cols = 8,
                    rows = 8,
                    dstOffset = IntOffset(hryakX.toInt(), hryakY.toInt()),
                    dstSize = IntSize(npcW.toInt(), npcH.toInt())
                )

                // Отрисовка Чухряки
                drawSpriteFrame(
                    image = chewSprite,
                    frameIndex = frame64,
                    cols = 8,
                    rows = 8,
                    dstOffset = IntOffset(chewX.toInt(), chewY.toInt()),
                    dstSize = IntSize(npcW.toInt(), npcH.toInt())
                )

                // 7. Облачко с диалогом над говорящим персонажем
                if (stage == IntroStage.DIALOGUE && currentReplica != null) {
                    val speakerX = if (currentReplica.isHryakSolo) hryakX + npcW / 2f else chewX + npcW / 2f
                    val speakerY = if (currentReplica.isHryakSolo) hryakY else chewY

                    drawNpcSpeechBubble(
                        textMeasurer = textMeasurer,
                        text = currentReplica.text,
                        anchorCenterX = speakerX,
                        anchorTopY = speakerY - 6f,
                        tileSizePx = tileSize
                    )
                }
            }
        }

        // Кнопка "Дальше" во время диалога
        if (stage == IntroStage.DIALOGUE) {
            Button(
                onClick = onNextDialogue,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE5A93B),
                    contentColor = Color(0xFF231809)
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(end = 28.dp, bottom = 24.dp)
            ) {
                Text(
                    text = "Дальше",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                )
            }
        }
    }
}

private fun DrawScope.drawSpriteFrame(
    image: ImageBitmap,
    frameIndex: Int,
    cols: Int,
    rows: Int,
    dstOffset: IntOffset,
    dstSize: IntSize
) {
    val frameWidth = image.width / cols
    val frameHeight = image.height / rows
    val col = frameIndex % cols
    val row = frameIndex / cols

    drawImage(
        image = image,
        srcOffset = IntOffset(col * frameWidth, row * frameHeight),
        srcSize = IntSize(frameWidth, frameHeight),
        dstOffset = dstOffset,
        dstSize = dstSize
    )
}
