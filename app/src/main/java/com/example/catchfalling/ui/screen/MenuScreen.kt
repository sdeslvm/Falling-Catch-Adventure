package com.example.catchfalling.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.catchfalling.R

@Composable
fun MenuScreen(
    onPlayClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onAchievementsClick: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        // Фон
        Image(
            painter = painterResource(R.drawable.bg_menu),
            contentDescription = "Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )

        // Контент
        Column(
            modifier = Modifier
                .fillMaxSize()
                .align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(150.dp))

            // Заголовок
            Image(
                painter = painterResource(R.drawable.icon_title),
                contentDescription = "Title",
                modifier = Modifier.size(300.dp, 200.dp),
                contentScale = ContentScale.FillBounds
            )

            Spacer(modifier = Modifier.height(100.dp))

            // Кнопка Play
            Image(
                painter = painterResource(R.drawable.btn_play),
                contentDescription = "Play",
                modifier = Modifier
                    .size(280.dp, 100.dp)
                    .clickable { onPlayClick() },
                contentScale = ContentScale.FillBounds
            )

            Spacer(modifier = Modifier.height(30.dp))

            // Кнопка Settings
            Image(
                painter = painterResource(R.drawable.btn_settings),
                contentDescription = "Settings",
                modifier = Modifier
                    .size(280.dp, 100.dp)
                    .clickable { onSettingsClick() },
                contentScale = ContentScale.FillBounds
            )

            Spacer(modifier = Modifier.height(30.dp))

            // Кнопка Achievements
            Image(
                painter = painterResource(R.drawable.btn_achievements),
                contentDescription = "Achievements",
                modifier = Modifier
                    .size(280.dp, 100.dp)
                    .clickable { onAchievementsClick() },
                contentScale = ContentScale.FillBounds
            )
        }
    }
}
