package ru.mykvm.pyatak.features.inventory.imp.model

import org.jetbrains.compose.resources.DrawableResource

data class InventoryEquipmentItem(
    val id: String,
    val name: String,
    val description: String,
    val icon: DrawableResource,
    val iconEquipment: DrawableResource,
    val slotType: InventoryEquipmentSlotType,
)
enum class InventoryEquipmentSlotType {
    HEAD,
    BODY,
    BOOTS,
    WEAPON
}