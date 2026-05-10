package com.example.catchfalling.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import com.example.catchfalling.data.Achievement

class AchievementViewModel : ViewModel() {
    private val _achievements = MutableStateFlow(initAchievements())
    val achievements: StateFlow<List<Achievement>> = _achievements

    private fun initAchievements(): List<Achievement> {
        return listOf(
            Achievement(1, 1, false, "Get 100 points"),
            Achievement(2, 2, false, "Get 500 points"),
            Achievement(3, 3, false, "Get 1000 points"),
            Achievement(4, 4, false, "Get 5000 points")
        )
    }

    fun unlockAchievement(id: Int) {
        val current = _achievements.value
        val updated = current.map { if (it.id == id) it.copy(unlocked = true) else it }
        _achievements.value = updated
    }

    fun checkAchievements(score: Int) {
        if (score >= 100) unlockAchievement(1)
        if (score >= 500) unlockAchievement(2)
        if (score >= 1000) unlockAchievement(3)
        if (score >= 5000) unlockAchievement(4)
    }
}
