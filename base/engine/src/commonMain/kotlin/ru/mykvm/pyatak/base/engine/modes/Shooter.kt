package ru.mykvm.pyatak.base.engine.modes

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.imageResource
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.koinInject
import ru.mykvm.pyatak.base.engine.ComposeResources.Res
import ru.mykvm.pyatak.base.engine.ComposeResources.cannon
import ru.mykvm.pyatak.base.engine.ComposeResources.failCannon
import ru.mykvm.pyatak.base.engine.ComposeResources.spaceBackground
import ru.mykvm.pyatak.base.engine.ComposeResources.spaceBird
import ru.mykvm.pyatak.base.engine.model.Bird
import ru.mykvm.pyatak.base.engine.model.Cannon
import ru.mykvm.pyatak.base.engine.model.GameSound
import ru.mykvm.pyatak.base.engine.shooter.shooterBackgroundCrop
import ru.mykvm.pyatak.base.engine.shooter.shooterSpritePlayer
import ru.mykvm.pyatak.base.engine.utils.SoundPlayer
import kotlin.math.abs
import kotlin.random.Random
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun Shooter(
    backgroundResource: DrawableResource = Res.drawable.spaceBackground,
    hitOverlayResource: DrawableResource = Res.drawable.failCannon,
    initialLives: Int = 3,
    totalBirdsCount: Int = 10,
    onFailure: (killedBirds: Int) -> Unit,
    onSuccess: (killedBirds: Int, lostLives: Int) -> Unit
) {
    val soundPlayer: SoundPlayer = koinInject()
    // Загрузка ресурсов из composeResources/drawable
    val bgImage: ImageBitmap = imageResource(backgroundResource)
    val birdSheet: ImageBitmap = imageResource(Res.drawable.spaceBird)
    val cannonImage: ImageBitmap = imageResource(Res.drawable.cannon)

    // Настройки спрайта ПТИЦЫ (сетка 8x8, цикл взмаха крыльев — первые 16 кадров)
    val birdColumns = 8
    val birdRows = 8
    val totalBirdFrames = 16
    val birdFrameDuration = 0.05f

    // Настройки спрайта ПУШКИ (сетка 5x5, кадр 0 — покой, кадры 1..13 — вспышка и дым)
    val cannonColumns = 5
    val cannonRows = 5
    val lastShootFrame = 13
    val cannonFrameDuration = 0.035f

    // Настройки таймингов игры
    val shootInterval = 2.0f     // Автовыстрел пушки каждые 2 секунды
    val birdSpawnInterval = 3.5f // Появление новой птицы каждые 1.5 секунды

    // Состояния прогресса игры
    var currentLives by remember { mutableStateOf(initialLives) }
    var killedBirds by remember { mutableStateOf(0) }
    var spawnedBirds by remember { mutableStateOf(0) }
    var isGameOver by remember { mutableStateOf(false) }

    // Состояние и анимация полноэкранной PNG-картинки при столкновении птицы с пушкой
    var hitTriggerCount by remember { mutableStateOf(0) }
    val overlayAlpha = remember { Animatable(0f) }

    LaunchedEffect(hitTriggerCount) {
        if (hitTriggerCount > 0) {
            overlayAlpha.animateTo(1f, animationSpec = tween(durationMillis = 200))
            delay(1500L.milliseconds)
            overlayAlpha.animateTo(0f, animationSpec = tween(durationMillis = 300))
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val density = LocalDensity.current
        val screenWidthPx = with(density) { maxWidth.toPx() }
        val screenHeightPx = with(density) { maxHeight.toPx() }

        // Адаптивные размеры спрайтов относительно ширины экрана
        val birdSizePx = (screenWidthPx * 0.15f).toInt()
        val birdDstSize = IntSize(birdSizePx, birdSizePx)

        val cannonSizePx = screenWidthPx * 0.20f
        val cannonDstSize = IntSize(cannonSizePx.toInt(), cannonSizePx.toInt())

        // Состояние пушки
        val cannon = remember {
            mutableStateOf(
                Cannon(
                    x = screenWidthPx / 2f - cannonSizePx / 2f,
                    width = cannonSizePx,
                    height = cannonSizePx
                )
            )
        }

        // Список активных птиц на игровом поле
        val birds = remember { mutableStateListOf<Bird>() }

        // Триггер перерисовки Canvas на каждом кадре
        var frameTick by remember { mutableStateOf(0L) }

        // ИГРОВОЙ ЦИКЛ
        LaunchedEffect(screenWidthPx, screenHeightPx, isGameOver) {
            if (isGameOver) return@LaunchedEffect

            var lastTimeNanos = withFrameNanos { it }
            var shootTimer = 0f
            var spawnTimer = birdSpawnInterval

            while (!isGameOver) {
                withFrameNanos { currentTimeNanos ->
                    val dt = (currentTimeNanos - lastTimeNanos) / 1_000_000_000f
                    lastTimeNanos = currentTimeNanos

                    val currentCannon = cannon.value

                    // 1. Спавн птиц (пока не достигнем лимита totalBirdsCount)
                    if (spawnedBirds < totalBirdsCount) {
                        spawnTimer += dt
                        if (spawnTimer >= birdSpawnInterval) {
                            spawnTimer = 0f
                            val maxSpawnX = (screenWidthPx - birdSizePx).coerceAtLeast(1f)
                            val randomX = Random.nextFloat() * maxSpawnX
                            birds.add(
                                Bird(
                                    x = randomX,
                                    y = -birdSizePx.toFloat()
                                )
                            )
                            spawnedBirds++
                        }
                    }

                    // 2. Автоматический выстрел раз в 2 секунды и проверка попадания по оси
                    shootTimer += dt
                    if (shootTimer >= shootInterval) {
                        shootTimer = 0f
                        currentCannon.shoot()

                        val cannonCenterX = currentCannon.x + currentCannon.width / 2f
                        val hitTolerance = (currentCannon.width + birdSizePx) * 0.35f

                        val hitBird = birds
                            .filter { bird ->
                                val birdCenterX = bird.x + birdSizePx / 2f
                                val isOnSameAxis = abs(cannonCenterX - birdCenterX) <= hitTolerance
                                val isVisibleOnScreen = bird.y + birdSizePx > 0f
                                isOnSameAxis && isVisibleOnScreen
                            }
                            .maxByOrNull { it.y }

                        if (hitBird != null) {
                            birds.remove(hitBird)
                            soundPlayer.playSound(GameSound.CANNON_SUCCESS)
                            killedBirds++
                        }
                    }

                    // 3. Обновление анимации выстрела пушки
                    if (currentCannon.isShooting) {
                        soundPlayer.playSound(GameSound.CANNON_SHOOT)
                        currentCannon.frameTimer += dt
                        if (currentCannon.frameTimer >= cannonFrameDuration) {
                            currentCannon.frameTimer = 0f
                            currentCannon.currentFrame++
                            if (currentCannon.currentFrame > lastShootFrame) {
                                currentCannon.currentFrame = 0
                                currentCannon.isShooting = false
                            }
                        }
                    }

                    // 4. Движение птиц и проверка прорыва за линию пушки
                    val cannonBottom = screenHeightPx - 5f

                    val iterator = birds.iterator()
                    while (iterator.hasNext()) {
                        val b = iterator.next()
                        b.y += b.speed * dt

                        val birdBottom = b.y + birdSizePx

                        // Проверяем, долетела ли птица до горизонтального уровня пушки (по оси Y) или ниже
                        if (birdBottom >= cannonBottom) {
                            iterator.remove()
                            hitTriggerCount++ // 👈 Запускаем полноэкранный PNG-эффект на 1.5 сек
                            currentLives = (currentLives - 1).coerceAtLeast(0)

                            if (currentLives == 0 && !isGameOver) {
                                isGameOver = true
                                onFailure(killedBirds)
                                soundPlayer.playSound(GameSound.GAME_OVER)
                                return@withFrameNanos
                            }
                            continue
                        }

                        // Покадровая анимация взмаха крыльев
                        b.frameTimer += dt
                        if (b.frameTimer >= birdFrameDuration) {
                            b.frameTimer = 0f
                            b.currentFrame = (b.currentFrame + 1) % totalBirdFrames
                        }
                    }

                    // 5. Проверка победы: все птицы появились, поле пустое и игрок жив
                    if (!isGameOver && spawnedBirds >= totalBirdsCount && birds.isEmpty() && currentLives > 0) {
                        isGameOver = true
                        val lostLives = initialLives - currentLives
                        onSuccess(killedBirds, lostLives)
                        soundPlayer.playSound(GameSound.LEVEL_WIN)
                        return@withFrameNanos
                    }

                    frameTick = currentTimeNanos
                }
            }
        }

        // ИГРОВОЕ ПОЛЕ (CANVAS)
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(screenWidthPx, isGameOver) {
                    if (isGameOver) return@pointerInput
                    detectHorizontalDragGestures { change, dragAmount ->
                        change.consume()
                        val currentCannon = cannon.value
                        val newX = (currentCannon.x + dragAmount)
                            .coerceIn(0f, screenWidthPx - currentCannon.width)
                        cannon.value = currentCannon.copy(x = newX)
                    }
                }
        ) {
            val tick = frameTick
            // Слой 1 (задний план): Фон уровня
            shooterBackgroundCrop(bgImage)
            // Слой 2 (средний план): Пушка внизу экрана
            val c = cannon.value
            shooterSpritePlayer(
                spriteSheet = cannonImage,
                frameIndex = c.currentFrame,
                columns = cannonColumns,
                rows = cannonRows,
                dstOffset = IntOffset(c.x.toInt(), (screenHeightPx - c.height - 20f).toInt()),
                dstSize = cannonDstSize
            )

            // Слой 3 (передний план, поверх пушки): Летящие птицы
            for (i in birds.indices) {
                val b = birds[i]
                shooterSpritePlayer(
                    spriteSheet = birdSheet,
                    frameIndex = b.currentFrame,
                    columns = birdColumns,
                    rows = birdRows,
                    dstOffset = IntOffset(b.x.toInt(), b.y.toInt()),
                    dstSize = birdDstSize
                )
            }
        }

        // ИНТЕРФЕЙС (HUD): ЖИЗНИ В ЛЕВОМ ВЕРХНЕМ УГЛУ
        Row(
            modifier = Modifier
                .align(Alignment.TopStart)
                .statusBarsPadding()
                .padding(16.dp)
                .background(
                    color = Color.Black.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(12.dp)
                )
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "❤️ $currentLives",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }

        // ПОЛНОЭКРАННЫЙ PNG-ЭФФЕКТ ПРИ СТОЛКНОВЕНИИ ПТИЦЫ С ПУШКОЙ
        if (overlayAlpha.value > 0f) {
            soundPlayer.playSound(GameSound.CANNON_FAIL)
            Image(
                painter = painterResource(hitOverlayResource),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer { alpha = overlayAlpha.value }
            )
        }
    }
}

