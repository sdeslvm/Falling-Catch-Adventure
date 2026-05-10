package com.example.catchfalling.data

data class GameState(
    val score: Int = 0,
    val coins: Int = 0,
    val lives: Int = 3,
    val gameActive: Boolean = false,
    val gameOver: Boolean = false,
    val gameWon: Boolean = false,
    val inMiniGame: Boolean = false
)

data class FallingObject(
    val id: Int,
    val x: Float,
    val y: Float,
    val width: Float,
    val height: Float,
    val type: ObjectType
)

enum class ObjectType {
    COIN,
    GOLD_COIN,
    TRASH
}

data class Player(
    val x: Float,
    val y: Float,
    val width: Float,
    val height: Float
)
