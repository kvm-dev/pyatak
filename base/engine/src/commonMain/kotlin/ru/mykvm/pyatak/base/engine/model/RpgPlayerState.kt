package ru.mykvm.pyatak.base.engine.model

import androidx.compose.ui.geometry.Offset

data class RpgPlayerState(
    val character: RpgCharacterType = RpgCharacterType.BOY,
    val position: Offset = Offset(200f, 200f),
    val direction: RpgDirection = RpgDirection.S, //default
    val action: RpgActionState = RpgActionState.IDLE,
    val currentFrame: Int = 0
)