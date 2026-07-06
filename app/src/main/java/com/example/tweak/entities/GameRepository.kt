package com.example.tweak.entities

import com.example.tweak.database.GameDao

class GameRepository(
    private val gameDao: GameDao
) {

    suspend fun getAllGames(): List<Game> {
        return gameDao.getAllGames()
    }

    suspend fun getGameById(id: Int): Game? {
        return gameDao.getGameById(id)
    }

    suspend fun insertGames(games: List<Game>) {
        gameDao.insertGames(games)
    }

}