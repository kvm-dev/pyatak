package ru.mykvm.pyatak.features.inventory.imp.data

import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_fur_coat
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_fur_coat_cell
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_knight_armor
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_knight_armor_cell
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_knight_boots
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_knight_boots_cell
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_knight_helmet
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_knight_helmet_cell
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_lightsaber
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_lightsaber_cell
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_magic_bow
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_magic_bow_cell
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_racing_helmet
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_racing_helmet_cell
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_seven_league_boots
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_seven_league_boots_cell
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_slides
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_slides_cell
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_slingshot
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_slingshot_cell
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_sword
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_sword_cell
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_tshirt
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_tshirt_cell
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_warm_hat
import ru.mykvm.pyatak.base.engine.ComposeResources.item_equip_warm_hat_cell
import ru.mykvm.pyatak.features.inventory.imp.model.InventoryEquipmentItem
import ru.mykvm.pyatak.features.inventory.imp.model.InventoryEquipmentSlotType
import ru.mykvm.pyatak.features.inventory.imp.model.InventoryQuestItem
import ru.mykvm.pyatak.features.inventory.imp.model.InventoryTradeItem

object InventoryItemsRepository {
    fun getEquipmentItems(): List<InventoryEquipmentItem>{
        return listOf(
            InventoryEquipmentItem(
                id = "id1",
                name = "Рогатка",
                description = "Просто и удобное оружие дальнего боя",
                icon = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_slingshot,
                iconEquipment = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_slingshot_cell,
                slotType = InventoryEquipmentSlotType.WEAPON
            ),
            InventoryEquipmentItem(
                id = "id2",
                name = "Меч",
                description = "Простоое и надежное оружие ближнего боя",
                icon = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_sword,
                iconEquipment = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_sword_cell,
                slotType = InventoryEquipmentSlotType.WEAPON
            ),
            InventoryEquipmentItem(
                id = "id3",
                name = "Волшебный лук",
                description = "Чрезвычайно эффективное оружие дальнего боя",
                icon = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_magic_bow,
                iconEquipment = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_magic_bow_cell,
                slotType = InventoryEquipmentSlotType.WEAPON
            ),
            InventoryEquipmentItem(
                id = "id4",
                name = "Световой меч",
                description = "Элегантное и эффективное оружие ближнего боя",
                icon = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_lightsaber,
                iconEquipment = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_lightsaber_cell,
                slotType = InventoryEquipmentSlotType.WEAPON
            ),
            InventoryEquipmentItem(
                id = "id5",
                name = "Меховая шапка",
                description = "Сохранит тебе уши в холодную погоду, но в жару будет только мешать",
                icon = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_warm_hat,
                iconEquipment = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_warm_hat_cell,
                slotType = InventoryEquipmentSlotType.HEAD
            ),
            InventoryEquipmentItem(
                id = "id6",
                name = "Кепка",
                description = "Защитит от солнечного удара в жару, но будет только мешать в холодную погоду",
                icon = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_warm_hat,
                iconEquipment = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_warm_hat_cell,
                slotType = InventoryEquipmentSlotType.HEAD
            ),
            InventoryEquipmentItem(
                id = "id7",
                name = "Рыцарский шлем",
                description = "Способен существенно повысить сопротивление ударам врага",
                icon = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_knight_helmet,
                iconEquipment = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_knight_helmet_cell,
                slotType = InventoryEquipmentSlotType.HEAD
            ),
            InventoryEquipmentItem(
                id = "id8",
                name = "Гоночный шлем",
                description = "Существенно улучшает твою аэродинамику во время движения",
                icon = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_racing_helmet,
                iconEquipment = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_racing_helmet_cell,
                slotType = InventoryEquipmentSlotType.HEAD
            ),
            InventoryEquipmentItem(
                id = "id9",
                name = "Сапоги-скороходы",
                description = "Сильно увеличивают твою скорость перемещения",
                icon = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_seven_league_boots,
                iconEquipment = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_seven_league_boots_cell,
                slotType = InventoryEquipmentSlotType.BOOTS
            ),
            InventoryEquipmentItem(
                id = "id10",
                name = "Теплые сапоги",
                description = "В холодную погоду держат твои ноги в тепле, но в жару будут мешать",
                icon = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_seven_league_boots,
                iconEquipment = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_seven_league_boots_cell,
                slotType = InventoryEquipmentSlotType.BOOTS
            ),
            InventoryEquipmentItem(
                id = "id11",
                name = "Шлепки",
                description = "Очень удобно в них перемещаться в жаркую погоду, но в холод есть риск заболеть",
                icon = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_slides,
                iconEquipment = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_slides_cell,
                slotType = InventoryEquipmentSlotType.BOOTS
            ),
            InventoryEquipmentItem(
                id = "id12",
                name = "Рыцарские сапоги",
                description = "Отличная защита ваших ног в бою",
                icon = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_knight_boots,
                iconEquipment = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_knight_boots_cell,
                slotType = InventoryEquipmentSlotType.BOOTS
            ),
            InventoryEquipmentItem(
                id = "id13",
                name = "Шуба",
                description = "Отлично защищает от холода, но в жару тебе в ней будет очень жарко",
                icon = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_fur_coat,
                iconEquipment = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_fur_coat_cell,
                slotType = InventoryEquipmentSlotType.BODY
            ),
            InventoryEquipmentItem(
                id = "id14",
                name = "Майка",
                description = "Прекрасный вариант летней одежды, но зимой в ней можно простудиться",
                icon = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_tshirt,
                iconEquipment = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_tshirt_cell,
                slotType = InventoryEquipmentSlotType.BODY
            ),
            InventoryEquipmentItem(
                id = "id15",
                name = "Рыцарская броня",
                description = "Великолепная защита всего тела в бою",
                icon = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_knight_armor,
                iconEquipment = ru.mykvm.pyatak.base.engine.ComposeResources.Res.drawable.item_equip_knight_armor_cell,
                slotType = InventoryEquipmentSlotType.BODY
            )

        )
    }
    fun getQuestItems(): List<InventoryQuestItem>{
        return listOf()
    }
    fun getTradeItems(): List<InventoryTradeItem>{
        return listOf()
    }
}