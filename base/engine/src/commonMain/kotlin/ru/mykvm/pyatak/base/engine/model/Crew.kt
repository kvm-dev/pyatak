package ru.mykvm.pyatak.base.engine.model

import ru.mykvm.pyatak.base.engine.hero.HeroType

data class Crew(
    val availableTeam: List<HeroType>,
    val selectedTeam: List<HeroType>
)