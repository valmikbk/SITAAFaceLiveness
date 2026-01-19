package com.anthrasync.sitaafaceliveness.camera

import androidx.compose.runtime.mutableStateOf

object CaptureState {
    val faceDetected = mutableStateOf(false)
    val captured = mutableStateOf(false)
}
