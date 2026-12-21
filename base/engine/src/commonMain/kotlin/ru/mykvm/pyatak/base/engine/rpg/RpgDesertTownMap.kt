package ru.mykvm.pyatak.base.engine.rpg

import ru.mykvm.pyatak.base.engine.model.RpgTileType

data class RpgBuildingPlacement(
    val type: RpgTileType,
    val startCol: Int,
    val startRow: Int,
    val widthTiles: Int,
    val heightTiles: Int
)

object RpgDesertTownMap {
    // Карта 38 x 27 клеток
    val layout: List<String> = listOf(
        "######################################",
        "#..GGGGGG......==......AAAAAA........#",
        "#..GGGGGG......==......AAAAAA........#",
        "#..GGGGGG......==......AADDAA........#",
        "#..GGDDGG......==........==..........#",
        "#....==........==........==......T...#",
        "#....==...T....==........==..........#",
        "#====================================#",
        "#====================================#",
        "#........==..............==..........#",
        "#..PPPPP.==..HHHHH.......==...BBBBB..#",
        "#..PPPPP.==..HHHHH.......==...BBBBB..#",
        "#..PPDPP.==..HHDHH.......==...BBDBB..#",
        "#....==..==....==........==....==....#",
        "#....==..==....==........==....==....#",
        "#========++====++==============++====#",
        "#........==..............==..........#",
        "#..FFFFFF==....MMMM......==..OOOOO...#",
        "#..FFFFFF==..............==..OOOOO...#",
        "#..FFDDFF==....MMMM......==..OODOO...#",
        "#....==..==..............==...==.....#",
        "#....==..==...SSSSSSS....==...==.....#",
        "#..BBBBB......SSSSSSS........BBBBB...#",
        "#..BBBBB......SSSSSSS........BBBBB...#",
        "#..BBDBB......SSSSSSS........BBDBB...#",
        "#....==........................==....#",
        "######################################"
    ).map { row ->
        if (row.length > 38) row.take(38) else row.padEnd(38, '#')
    }

    val buildings: List<RpgBuildingPlacement> = listOf(
        RpgBuildingPlacement(RpgTileType.MAYOR, startCol = 3, startRow = 1, widthTiles = 6, heightTiles = 4),
        RpgBuildingPlacement(RpgTileType.ARMY, startCol = 23, startRow = 1, widthTiles = 6, heightTiles = 3),
        RpgBuildingPlacement(RpgTileType.POLICE, startCol = 3, startRow = 10, widthTiles = 5, heightTiles = 3),
        RpgBuildingPlacement(RpgTileType.HOSPITAL, startCol = 13, startRow = 10, widthTiles = 5, heightTiles = 3),
        RpgBuildingPlacement(RpgTileType.HOUSE, startCol = 30, startRow = 10, widthTiles = 5, heightTiles = 3),
        RpgBuildingPlacement(RpgTileType.FACTORY, startCol = 3, startRow = 17, widthTiles = 6, heightTiles = 3),
        RpgBuildingPlacement(RpgTileType.OBSERVATORY, startCol = 29, startRow = 17, widthTiles = 5, heightTiles = 3),
        RpgBuildingPlacement(RpgTileType.HOUSE, startCol = 3, startRow = 22, widthTiles = 5, heightTiles = 3),
        RpgBuildingPlacement(RpgTileType.HOUSE, startCol = 29, startRow = 22, widthTiles = 5, heightTiles = 3)
    )

    val rows: Int get() = layout.size
    val cols: Int get() = layout.maxOfOrNull { it.length } ?: 0

    fun getTile(col: Int, row: Int): RpgTileType {
        if (row !in layout.indices) return RpgTileType.WALL
        val rowString = layout[row]
        if (col !in rowString.indices) return RpgTileType.WALL
        return RpgTileType.fromSymbol(rowString[col])
    }
}