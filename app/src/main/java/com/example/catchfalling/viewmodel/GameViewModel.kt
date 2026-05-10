package com.example.catchfalling.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import com.example.catchfalling.data.GameState
import com.example.catchfalling.data.FallingObject
import com.example.catchfalling.data.ObjectType
import com.example.catchfalling.data.Player
import kotlin.random.Random

class GameViewModel : ViewModel() {
    private val _gameState = MutableStateFlow(GameState())
    val gameState: StateFlow<GameState> = _gameState

    private val _fallingObjects = MutableStateFlow<List<FallingObject>>(emptyList())
    val fallingObjects: StateFlow<List<FallingObject>> = _fallingObjects

    // Screen dimensions - будут установлены через setScreenSize()
    private var SCREEN_WIDTH = 1080f
    private var SCREEN_HEIGHT = 1920f
    private val PLAYER_WIDTH = 100f
    private val PLAYER_HEIGHT = 150f
    private var screenSizeInitialized = false

    private var PLAYER_SPAWN_Y = SCREEN_HEIGHT - PLAYER_HEIGHT - 20f

    private val _player = MutableStateFlow(Player(x = SCREEN_WIDTH / 2 - PLAYER_WIDTH / 2, y = PLAYER_SPAWN_Y, width = PLAYER_WIDTH, height = PLAYER_HEIGHT))
    val player: StateFlow<Player> = _player

    private val _miniGameTarget = MutableStateFlow(FallingObject(0, 500f, 500f, 80f, 80f, ObjectType.GOLD_COIN))
    val miniGameTarget: StateFlow<FallingObject> = _miniGameTarget

    private var nextObjectId = 0
    private var miniGameScore = 0
    private var miniGameTime = 0

    // Направление движения (-1 = влево, 0 = стоит, 1 = вправо)
    private var playerDirection = 0
    private val PLAYER_SPEED = 12f // пиксели за обновление (ускорено в 1.5 раза)

    fun setScreenSize(width: Float, height: Float) {
        // Только установить размер, не трогать позицию персонажа если она уже была установлена
        if (!screenSizeInitialized) {
            SCREEN_WIDTH = width
            SCREEN_HEIGHT = height
            PLAYER_SPAWN_Y = SCREEN_HEIGHT - PLAYER_HEIGHT - 20f
            _player.value = Player(x = SCREEN_WIDTH / 2 - PLAYER_WIDTH / 2, y = PLAYER_SPAWN_Y, width = PLAYER_WIDTH, height = PLAYER_HEIGHT)
            screenSizeInitialized = true
        } else if (SCREEN_WIDTH != width || SCREEN_HEIGHT != height) {
            // Если размер изменился (например, поворот экрана), обновить только границы
            SCREEN_WIDTH = width
            SCREEN_HEIGHT = height
            PLAYER_SPAWN_Y = SCREEN_HEIGHT - PLAYER_HEIGHT - 20f
        }
    }

    fun startGame() {
        _gameState.value = GameState(gameActive = true, lives = 3)
        _fallingObjects.value = emptyList()
        _player.value = Player(x = SCREEN_WIDTH / 2 - PLAYER_WIDTH / 2, y = PLAYER_SPAWN_Y, width = PLAYER_WIDTH, height = PLAYER_HEIGHT)
        nextObjectId = 0
    }

    fun movePlayer(x: Float) {
        val current = _player.value
        val newX = x.coerceIn(0f, SCREEN_WIDTH - current.width)
        _player.value = current.copy(x = newX)
    }

    fun setPlayerDirection(direction: Int) {
        playerDirection = direction
    }

    private fun updatePlayerPosition() {
        if (playerDirection == 0) return

        val current = _player.value
        val moveAmount = PLAYER_SPEED * playerDirection
        val newX = (current.x + moveAmount).coerceIn(0f, SCREEN_WIDTH - current.width)
        _player.value = current.copy(x = newX)
    }

    fun updateGame() {
        if (!_gameState.value.gameActive) return

        // Обновить позицию персонажа (плавное движение)
        updatePlayerPosition()

        // Создать случайные падающие объекты (ускорено в 1.5 раза)
        if (Random.nextFloat() < 0.03f) {
            addFallingObject()
        }

        // Обновить объекты (ускорено в 1.5 раза)
        val updated = _fallingObjects.value.mapNotNull { obj ->
            val newY = obj.y + 15f
            if (newY > SCREEN_HEIGHT) null else obj.copy(y = newY)
        }
        _fallingObjects.value = updated

        // Проверить столкновения
        checkCollisions()

        // Проверить конец игры
        if (_gameState.value.lives <= 0) {
            _gameState.value = _gameState.value.copy(gameActive = false, gameOver = true)
        }
    }

    private fun addFallingObject() {
        val type = when (Random.nextInt(10)) {
            0 -> ObjectType.GOLD_COIN
            1, 2 -> ObjectType.TRASH
            else -> ObjectType.COIN
        }
        val x = Random.nextFloat() * (1080f - 60f)
        val obj = FallingObject(
            id = nextObjectId++,
            x = x,
            y = -60f,
            width = 60f,
            height = 60f,
            type = type
        )
        _fallingObjects.value = _fallingObjects.value + obj
    }

    private fun checkCollisions() {
        val player = _player.value
        val newObjects = mutableListOf<FallingObject>()
        var scoreAdd = 0
        var coinsAdd = 0
        var livesAdd = 0

        for (obj in _fallingObjects.value) {
            val collides = obj.x < player.x + player.width &&
                    obj.x + obj.width > player.x &&
                    obj.y < player.y + player.height &&
                    obj.y + obj.height > player.y

            if (collides) {
                when (obj.type) {
                    ObjectType.COIN -> {
                        scoreAdd += 10
                        coinsAdd += 1
                    }
                    ObjectType.GOLD_COIN -> {
                        scoreAdd += 50
                        coinsAdd += 5
                        startMiniGame()
                    }
                    ObjectType.TRASH -> {
                        livesAdd -= 1
                    }
                }
            } else {
                newObjects.add(obj)
            }
        }

        _fallingObjects.value = newObjects
        val current = _gameState.value
        _gameState.value = current.copy(
            score = (current.score + scoreAdd).coerceAtLeast(0),
            coins = current.coins + coinsAdd,
            lives = (current.lives + livesAdd).coerceAtLeast(0)
        )
    }

    fun startMiniGame() {
        _gameState.value = _gameState.value.copy(inMiniGame = true)
        miniGameScore = 0
        miniGameTime = 0
        updateMiniGameTarget()
    }

    fun updateMiniGame() {
        miniGameTime++
        if (miniGameTime > 300) { // 5 секунд при 60 fps
            endMiniGame()
            return
        }

        // Обновить позицию мишени
        val target = _miniGameTarget.value
        val newX = (target.x + Random.nextInt(-20, 21)).coerceIn(0f, SCREEN_WIDTH - target.width)
        val newY = (target.y + Random.nextInt(-20, 21)).coerceIn(0f, SCREEN_HEIGHT - target.height)
        _miniGameTarget.value = target.copy(x = newX, y = newY)
    }

    fun hitMiniGameTarget() {
        miniGameScore++
        updateMiniGameTarget()
        _gameState.value = _gameState.value.copy(score = _gameState.value.score + miniGameScore * 10)
    }

    private fun updateMiniGameTarget() {
        val x = Random.nextFloat() * (SCREEN_WIDTH - 80f)
        val y = Random.nextFloat() * (SCREEN_HEIGHT - 80f)
        _miniGameTarget.value = FallingObject(0, x, y, 80f, 80f, ObjectType.GOLD_COIN)
    }

    fun endMiniGame() {
        _gameState.value = _gameState.value.copy(inMiniGame = false)
    }

    fun resetGame() {
        _gameState.value = GameState()
        _fallingObjects.value = emptyList()
        if (screenSizeInitialized) {
            _player.value = Player(x = SCREEN_WIDTH / 2 - PLAYER_WIDTH / 2, y = PLAYER_SPAWN_Y, width = PLAYER_WIDTH, height = PLAYER_HEIGHT)
        }
    }
}
