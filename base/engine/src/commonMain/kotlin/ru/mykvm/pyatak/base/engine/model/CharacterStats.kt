package ru.mykvm.pyatak.base.engine.model

data class CharacterStats(
    val communication: Int = 0,
    val endurance: Int = 0,
    val health: Int = 0,
    val luck: Int = 0,
    val trade: Int = 0
) {
    fun asList(): List<Pair<String, Int>> = listOf(
        "Общение" to communication,
        "Выносливость" to endurance,
        "Здоровье" to health,
        "Удача" to luck,
        "Торговля" to trade
    )
}