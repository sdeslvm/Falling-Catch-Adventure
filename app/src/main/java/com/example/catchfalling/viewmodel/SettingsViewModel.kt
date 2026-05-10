package com.example.catchfalling.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import com.example.catchfalling.data.SoundSettings

class SettingsViewModel : ViewModel() {
    private val _soundSettings = MutableStateFlow(SoundSettings())
    val soundSettings: StateFlow<SoundSettings> = _soundSettings

    fun toggleSfx() {
        val current = _soundSettings.value
        _soundSettings.value = current.copy(sfxEnabled = !current.sfxEnabled)
    }

    fun toggleMusic() {
        val current = _soundSettings.value
        _soundSettings.value = current.copy(musicEnabled = !current.musicEnabled)
    }
}
