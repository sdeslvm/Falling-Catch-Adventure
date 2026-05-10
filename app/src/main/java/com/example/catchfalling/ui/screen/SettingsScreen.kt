package com.example.catchfalling.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.catchfalling.R
import com.example.catchfalling.viewmodel.SettingsViewModel

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel,
    onBackClick: () -> Unit
) {
    val soundSettings by viewModel.soundSettings.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
        // Фон
        Image(
            painter = painterResource(R.drawable.bg_settings),
            contentDescription = "Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(100.dp))

            // SFX Setting
            Row(
                modifier = Modifier.align(Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(R.drawable.icon_sound),
                    contentDescription = "SFX Icon",
                    modifier = Modifier.size(60.dp, 60.dp),
                    contentScale = ContentScale.FillBounds
                )

                Spacer(modifier = Modifier.width(30.dp))

                Image(
                    painter = painterResource(
                        if (soundSettings.sfxEnabled) R.drawable.btn_sfx_on else R.drawable.btn_sfx_off
                    ),
                    contentDescription = "SFX Toggle",
                    modifier = Modifier
                        .size(200.dp, 80.dp)
                        .clickable { viewModel.toggleSfx() },
                    contentScale = ContentScale.FillBounds
                )
            }

            Spacer(modifier = Modifier.height(80.dp))

            // Music Setting
            Row(
                modifier = Modifier.align(Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(R.drawable.icon_music),
                    contentDescription = "Music Icon",
                    modifier = Modifier.size(60.dp, 60.dp),
                    contentScale = ContentScale.FillBounds
                )

                Spacer(modifier = Modifier.width(30.dp))

                Image(
                    painter = painterResource(
                        if (soundSettings.musicEnabled) R.drawable.btn_music_on else R.drawable.btn_music_off
                    ),
                    contentDescription = "Music Toggle",
                    modifier = Modifier
                        .size(200.dp, 80.dp)
                        .clickable { viewModel.toggleMusic() },
                    contentScale = ContentScale.FillBounds
                )
            }

            Spacer(modifier = Modifier.height(200.dp))

            // Back Button
            Image(
                painter = painterResource(R.drawable.btn_back_large),
                contentDescription = "Back",
                modifier = Modifier
                    .size(200.dp, 80.dp)
                    .clickable { onBackClick() },
                contentScale = ContentScale.FillBounds
            )
        }
    }
}
