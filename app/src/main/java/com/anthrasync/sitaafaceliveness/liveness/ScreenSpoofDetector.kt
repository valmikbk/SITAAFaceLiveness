package com.anthrasync.sitaafaceliveness.liveness

import androidx.camera.core.ImageProxy
import kotlin.math.abs

class ScreenSpoofDetector {

    private var suspiciousFrames = 0

    fun analyze(image: ImageProxy): Boolean {

        val buffer = image.planes[0].buffer
        val size = buffer.remaining()
        val data = ByteArray(size)
        buffer.get(data)

        val mid = size / 2
        val left = data.sliceArray(0 until mid).map { it.toInt() and 0xFF }.average()
        val right = data.sliceArray(mid until size).map { it.toInt() and 0xFF }.average()

        if (abs(left - right) < 2) {
            suspiciousFrames++
        } else {
            suspiciousFrames = 0
        }

        return suspiciousFrames > 15
    }

    fun reset() {
        suspiciousFrames = 0
    }
}
