package ru.mykvm.pyatak.base.engine.utils

import ru.mykvm.pyatak.base.engine.enemy.EnemyType
import ru.mykvm.pyatak.base.engine.hero.HeroType
import ru.mykvm.pyatak.base.engine.model.GameSound

expect class SoundPlayer() {
    fun playSound(sound: GameSound, heroType: HeroType? = null, enemyType: EnemyType? = null)
    fun playMusic(sound: GameSound, isLooping: Boolean = true)
    fun stopMusic()
}

fun getSoundResourcePath(sound: GameSound, heroType: HeroType?, enemyType: EnemyType?): String {
    val fileName = when (sound) {
        GameSound.INTRO_MAIN_SOUND -> "intoMainSound"
        else -> when {
            heroType != null -> "${heroType.name.lowercase()}_${sound.name.lowercase()}"
            enemyType != null -> "${enemyType.name.lowercase()}_${sound.name.lowercase()}"
            else -> sound.name.lowercase()
        }
    }
    return "files/sounds/$fileName.mp3"
}