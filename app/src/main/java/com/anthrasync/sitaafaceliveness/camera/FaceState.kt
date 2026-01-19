package com.anthrasync.sitaafaceliveness.camera

import android.graphics.RectF
import androidx.compose.runtime.mutableStateOf

object FaceState {
    val faceBox = mutableStateOf<RectF?>(null)
}
