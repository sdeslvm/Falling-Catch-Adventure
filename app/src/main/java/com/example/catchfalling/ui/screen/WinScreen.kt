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
fun WinScreen(
    score: Int,
    coins: Int,
    onContinueClick: () -> Unit,
    onMenuClick: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        // Фон победы
        Image(
            painter = painterResource(R.drawable.bg_win),
            contentDescription = "Win Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(200.dp))

            // Заголовок
            Image(
                painter = painterResource(R.drawable.icon_title),
                contentDescription = "Victory",
                modifier = Modifier.size(300.dp, 200.dp),
                contentScale = ContentScale.FillBounds
            )

            Spacer(modifier = Modifier.height(100.dp))

            // Continue Button
            Image(
                painter = painterResource(R.drawable.btn_continue),
                contentDescription = "Continue",
                modifier = Modifier
                    .size(280.dp, 100.dp)
                    .clickable { onContinueClick() },
                contentScale = ContentScale.FillBounds
            )

            Spacer(modifier = Modifier.height(30.dp))

            // Menu Button
            Image(
                painter = painterResource(R.drawable.btn_menu),
                contentDescription = "Menu",
                modifier = Modifier
                    .size(280.dp, 100.dp)
                    .clickable { onMenuClick() },
                contentScale = ContentScale.FillBounds
            )
        }
    }
}
