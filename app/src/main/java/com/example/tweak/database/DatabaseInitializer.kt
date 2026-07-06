package com.example.tweak.database

import com.example.tweak.R
import com.example.tweak.entities.Game

object DatabaseInitializer {

    val games = listOf(

        Game(
            1,
            "Reigns",
            "Devolver Digital",
            "Карточная стратегия",
            410,
            R.drawable.reigns_card,
            R.drawable.game1,
            R.drawable.game2
        ),

        Game(
            2,
            "Stardew Valley",
            "ConcernedApe",
            "Фермерский симулятор жизни",
            1200,
            R.drawable.stardew_card,
            R.drawable.star1,
            R.drawable.star2
        ),

        Game(
            3,
            "Minecraft",
            "Mojang",
            "Кубический мир",
            520,
            R.drawable.minecraft_card,
            R.drawable.mine1,
            R.drawable.mine2
        ),

        Game(
            4,
            "Baba Is You",
            "Hempuli",
            "Головоломка",
            1100,
            R.drawable.baba_card,
            R.drawable.baba1,
            R.drawable.baba2
        )

    )

}