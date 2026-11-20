package ru.mykvm.pyatak.base.engine.model

data class Cannon(
    var x: Float,
    val width: Float = 120f,
    val height: Float = 120f,
    var isShooting: Boolean = false,
    var currentFrame: Int = 0,
    var frameTimer: Float = 0f
) {
    fun shoot() {
        isShooting = true
        currentFrame = 1
        frameTimer = 0f
    }
}