package com.anthrasync.sitaafaceliveness.camera

import androidx.compose.runtime.mutableStateOf

object ChallengeState {
    val issued = mutableStateOf(false)
    val passed = mutableStateOf(false)
    val startTime = mutableStateOf(0L)

    fun reset() {
        issued.value = false
        passed.value = false
        startTime.value = 0L
    }
}
