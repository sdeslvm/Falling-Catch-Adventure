package com.example.catchfalling.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.catchfalling.R
import com.example.catchfalling.viewmodel.GameViewModel
import com.example.catchfalling.data.ObjectType
import kotlinx.coroutines.delay

@Composable
fun GameScreen(
    viewModel: GameViewModel,
    onGameOver: () -> Unit,
    onMenuClick: () -> Unit
) {
    val gameState by viewModel.gameState.collectAsState()
    val fallingObjects by viewModel.fallingObjects.collectAsState()
    val player by viewModel.player.collectAsState()
    val miniGameTarget by viewModel.miniGameTarget.collectAsState()
    val density = LocalDensity.current

    if (gameState.gameOver) {
        onGameOver()
        return
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .onSizeChanged { size ->
                // Конвертировать dp в пиксели и передать в ViewModel
                val widthPx = with(density) { size.width.toDp().toPx() }
                val heightPx = with(density) { size.height.toDp().toPx() }
                viewModel.setScreenSize(widthPx, heightPx)
            }
            .pointerInput(Unit) {
                awaitPointerEventScope {
                    while (true) {
                        val event = awaitPointerEvent()
                        val screenWidth = size.width.toFloat()

                        when (event.type) {
                            PointerEventType.Press -> {
                                for (change in event.changes) {
                                    val direction = if (change.position.x < screenWidth / 2) -1 else 1
                                    viewModel.setPlayerDirection(direction)
                                }
                            }
                            PointerEventType.Release -> {
                                viewModel.setPlayerDirection(0)
                            }
                            else -> {}
                        }
                    }
                }
            }
    ) {
        // Фон
        Image(
            painter = painterResource(
                if (gameState.inMiniGame) R.drawable.bg_minigame else R.drawable.bg_game
            ),
            contentDescription = "Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )

        if (gameState.inMiniGame) {
            // Мини-игра
            Image(
                painter = painterResource(R.drawable.mini_target),
                contentDescription = "Target",
                modifier = Modifier
                    .offset(
                        x = with(density) { miniGameTarget.x.toDp() },
                        y = with(density) { miniGameTarget.y.toDp() }
                    )
                    .size(80.dp, 80.dp)
                    .clickable { viewModel.hitMiniGameTarget() },
                contentScale = ContentScale.FillBounds
            )
        } else {
            // Игра ловли
            // Падающие объекты
            for (obj in fallingObjects) {
                val drawableRes = when (obj.type) {
                    ObjectType.COIN -> R.drawable.coin
                    ObjectType.GOLD_COIN -> R.drawable.gold_coin
                    ObjectType.TRASH -> R.drawable.trash
                }
                Image(
                    painter = painterResource(drawableRes),
                    contentDescription = "${obj.type}",
                    modifier = Modifier
                        .offset(x = with(density) { obj.x.toDp() }, y = with(density) { obj.y.toDp() })
                        .size(60.dp, 60.dp),
                    contentScale = ContentScale.FillBounds
                )
            }

            // Персонаж
            Image(
                painter = painterResource(R.drawable.player),
                contentDescription = "Player",
                modifier = Modifier
                    .offset(x = with(density) { player.x.toDp() }, y = with(density) { player.y.toDp() })
                    .size(100.dp, 150.dp),
                contentScale = ContentScale.FillBounds
            )

            // Кнопка меню
            Image(
                painter = painterResource(R.drawable.btn_menu_game),
                contentDescription = "Menu",
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(60.dp, 60.dp)
                    .clickable { onMenuClick() },
                contentScale = ContentScale.FillBounds
            )

            // Иконка счета
            Image(
                painter = painterResource(R.drawable.icon_score),
                contentDescription = "Score Icon",
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(x = 10.dp, y = 10.dp)
                    .size(50.dp, 50.dp),
                contentScale = ContentScale.FillBounds
            )

            // Счет (текст рядом с иконкой)
            Text(
                text = "${gameState.score}",
                color = Color.White,
                fontSize = 24.sp,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(x = 70.dp, y = 15.dp)
            )

            // Иконка жизней
            Image(
                painter = painterResource(R.drawable.icon_lives),
                contentDescription = "Lives Icon",
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(x = 10.dp, y = 70.dp)
                    .size(50.dp, 50.dp),
                contentScale = ContentScale.FillBounds
            )

            // Жизни (иконки сердечек)
            Row(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(x = 70.dp, y = 75.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                repeat(gameState.lives) {
                    Image(
                        painter = painterResource(R.drawable.icon_lives),
                        contentDescription = "Life",
                        modifier = Modifier.size(30.dp, 30.dp),
                        contentScale = ContentScale.FillBounds
                    )
                }
            }
        }
    }

    // Обновление основной игры (работает всегда пока не game over)
    LaunchedEffect(gameState.gameActive) {
        if (gameState.gameActive) {
            while (gameState.gameActive) {
                if (!gameState.inMiniGame) {
                    viewModel.updateGame()
                }
                delay(16) // ~60 FPS
            }
        }
    }

    // Обновление мини-игры (отдельный loop когда активна мини-игра)
    LaunchedEffect(gameState.inMiniGame) {
        if (gameState.inMiniGame) {
            while (gameState.inMiniGame) {
                viewModel.updateMiniGame()
                delay(16)
            }
        }
    }
}
