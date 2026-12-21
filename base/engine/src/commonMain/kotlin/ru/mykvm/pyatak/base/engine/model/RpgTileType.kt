package ru.mykvm.pyatak.base.engine.model

import androidx.compose.ui.graphics.Color

enum class RpgTileType(
    val symbol: Char,
    val baseColor: Color,
    val isWalkable: Boolean
) {
    SAND('.', Color(0xFFE6C280), true),          // Песок
    ROAD('=', Color(0xFFC29B61), true),          // Утоптанная дорога
    WALL('#', Color(0xFFB86B35), false),         // Внешняя стена / граница карты
    DOOR('D', Color(0xFF5C3A21), true),          // Вход в здание (проходимый)
    SPHINX('S', Color(0xFFD97706), false),       // Статуя Сфинкса-свинки
    PALM('T', Color(0xFFE6C280), false),         // Пальма на песке
    MARKET('M', Color(0xFFD97706), false),       // Торговый прилавок

    // Здания (коллизии — непроходимые, отрисовываются цельными PNG поверх песка)
    HOUSE('B', Color(0xFFE6C280), false),        // Обычный жилой дом
    POLICE('P', Color(0xFFE6C280), false),       // Полицейский участок
    HOSPITAL('H', Color(0xFFE6C280), false),     // Больница
    OBSERVATORY('O', Color(0xFFE6C280), false),  // Обсерватория
    MAYOR('G', Color(0xFFE6C280), false),        // Дом мэра
    ARMY('A', Color(0xFFE6C280), false),         // Здание военных
    FACTORY('F', Color(0xFFE6C280), false);      // Фабрика

    companion object {
        fun fromSymbol(char: Char): RpgTileType {
            return entries.find { it.symbol == char } ?: SAND
        }
    }
}