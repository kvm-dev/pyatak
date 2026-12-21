package ru.mykvm.pyatak.base.engine.model

import org.jetbrains.compose.resources.DrawableResource

sealed interface GameItem {
    val id: String
    val name: String
    val description: String
    val icon: DrawableResource

    /** 1. Экипировка для куклы */
    data class Equipment(
        override val id: String,
        override val name: String,
        override val description: String,
        override val icon: DrawableResource,          // Квадратная иконка для карусели
        val iconEquipment: DrawableResource,          // Текстура/спрайт для куклы CharacterDoll
        val slotType: EquipmentSlotType,
    ) : GameItem

    /** 2. Квестовые предметы */
    data class Quest(
        override val id: String,
        override val name: String,
        override val description: String,
        override val icon: DrawableResource,
        val count: Int = 1,
    ) : GameItem

    /** 3. Предметы для торговли */
    data class Trade(
        override val id: String,
        override val name: String,
        override val description: String,
        override val icon: DrawableResource,
        val price: Int,
        val count: Int = 1,
    ) : GameItem
}