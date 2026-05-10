package com.example.catchfalling.data

data class Achievement(
    val id: Int,
    val tier: Int, // 1-4
    val unlocked: Boolean = false,
    val description: String = ""
)
