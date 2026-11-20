package ru.mykvm.pyatak.base.engine.model

data class Bird(
    var x: Float,
    var y: Float,
    val speed: Float = 220f,
    var currentFrame: Int = 0,
    var frameTimer: Float = 0f
)