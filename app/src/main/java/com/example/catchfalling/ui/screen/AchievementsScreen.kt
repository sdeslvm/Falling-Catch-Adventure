package com.example.catchfalling.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.catchfalling.R
import com.example.catchfalling.viewmodel.AchievementViewModel

@Composable
fun AchievementsScreen(
    viewModel: AchievementViewModel,
    onBackClick: () -> Unit
) {
    val achievements by viewModel.achievements.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
        // Фон
        Image(
            painter = painterResource(R.drawable.bg_achievements),
            contentDescription = "Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            // Achievements Grid
            for (tier in 1..4) {
                val achievement = achievements.find { it.tier == tier }
                if (achievement != null) {
                    Image(
                        painter = painterResource(
                            if (achievement.unlocked) {
                                when (tier) {
                                    1 -> R.drawable.achievement_block_tier1_unlocked
                                    2 -> R.drawable.achievement_block_tier2_unlocked
                                    3 -> R.drawable.achievement_block_tier3_unlocked
                                    4 -> R.drawable.achievement_block_tier4_unlocked
                                    else -> R.drawable.achievement_block_tier1_unlocked
                                }
                            } else {
                                when (tier) {
                                    1 -> R.drawable.achievement_block_tier1_locked
                                    2 -> R.drawable.achievement_block_tier2_locked
                                    3 -> R.drawable.achievement_block_tier3_locked
                                    4 -> R.drawable.achievement_block_tier4_locked
                                    else -> R.drawable.achievement_block_tier1_locked
                                }
                            }
                        ),
                        contentDescription = "Achievement Tier $tier",
                        modifier = Modifier.size(240.dp, 280.dp),
                        contentScale = ContentScale.FillBounds
                    )
                    Spacer(modifier = Modifier.height(30.dp))
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            // Back Button
            Image(
                painter = painterResource(R.drawable.btn_back_large),
                contentDescription = "Back",
                modifier = Modifier
                    .size(200.dp, 80.dp)
                    .clickable { onBackClick() },
                contentScale = ContentScale.FillBounds
            )

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}
