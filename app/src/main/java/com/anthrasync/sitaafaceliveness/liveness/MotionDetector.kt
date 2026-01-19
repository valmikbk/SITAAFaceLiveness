package com.anthrasync.sitaafaceliveness.liveness

import android.graphics.Rect
import kotlin.math.abs

class MotionDetector {

    private var last: Rect? = null
    private var stillFrames = 0
    private val STILL_FRAME_LIMIT = 40   // ~2 seconds

    fun update(box: Rect): Boolean {

        last?.let {
            val dx = abs(box.centerX() - it.centerX())
            val dy = abs(box.centerY() - it.centerY())

            if (dx < 3 && dy < 3) {
                stillFrames++
            } else {
                stillFrames = 0
            }
        }

        last = Rect(box)
        return stillFrames < STILL_FRAME_LIMIT
    }

    fun isLikelySpoof(): Boolean {
        return stillFrames >= STILL_FRAME_LIMIT
    }
}
