package com.anthrasync.sitaafaceliveness.camera

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

object DecisionFusion {
    var liveScore by mutableStateOf(0f)
        private set

    fun update(score: Float) {
        liveScore = score
    }
}
