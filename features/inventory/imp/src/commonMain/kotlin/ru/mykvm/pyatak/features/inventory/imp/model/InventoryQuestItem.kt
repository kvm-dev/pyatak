package ru.mykvm.pyatak.features.inventory.imp.model

import org.jetbrains.compose.resources.DrawableResource

data class InventoryQuestItem(
     val id: String,
     val name: String,
     val description: String,
     val icon: DrawableResource,
     val count: Int = 1,
)