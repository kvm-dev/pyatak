package ru.mykvm.pyatak.base.engine.utils

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.ExperimentalResourceApi
import platform.AVFAudio.AVAudioPlayer
import platform.Foundation.NSURL
import ru.mykvm.pyatak.base.engine.ComposeResources.Res
import ru.mykvm.pyatak.base.engine.enemy.EnemyType
import ru.mykvm.pyatak.base.engine.hero.HeroType
import ru.mykvm.pyatak.base.engine.model.GameSound

actual class SoundPlayer {
    private val scope = CoroutineScope(Dispatchers.Main)
    // Удерживаем ссылки на активные плееры, чтобы ARC не удалял их во время звучания
    private val activePlayers = mutableListOf<AVAudioPlayer>()

    @OptIn(ExperimentalResourceApi::class, ExperimentalForeignApi::class)
    actual fun playSound(sound: GameSound, heroType: HeroType?, enemyType: EnemyType?) {
        scope.launch {
            try {
                val path = getSoundResourcePath(sound, heroType, enemyType)
                val uriString = Res.getUri(path)

                val url = NSURL(string = uriString)
                val player = AVAudioPlayer(contentsOfURL = url, error = null)

                player.prepareToPlay()
                player.play()

                // Очищаем отыгравшие плееры и кэшируем текущий
                activePlayers.removeAll { !it.playing }
                activePlayers.add(player)
            } catch (e: Exception) {
                println("Ошибка звука iOS: ${e.message}")
            }
        }
    }

    private var musicPlayer: AVAudioPlayer? = null

    @OptIn(ExperimentalResourceApi::class, ExperimentalForeignApi::class)
    actual fun playMusic(sound: GameSound, isLooping: Boolean) {
        scope.launch {
            try {
                stopMusic()
                val path = getSoundResourcePath(sound, null, null)
                val uriString = Res.getUri(path)

                val url = NSURL(string = uriString)
                val player = AVAudioPlayer(contentsOfURL = url, error = null)
                player.numberOfLoops = if (isLooping) -1L else 0L
                player.prepareToPlay()
                player.play()
                musicPlayer = player
            } catch (e: Exception) {
                println("Ошибка музыки iOS: ${e.message}")
            }
        }
    }

    actual fun stopMusic() {
        try {
            musicPlayer?.stop()
        } catch (e: Exception) {
            println("Ошибка остановки музыки iOS: ${e.message}")
        } finally {
            musicPlayer = null
        }
    }
}