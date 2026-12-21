package ru.mykvm.pyatak.base.engine.model

data class Character(
    val name: String,
    val ticketId: String,
    val money: Int,
    val hp: Int,
    val stamina: Int,
    val stats: CharacterStats = CharacterStats()
)