package com.anthrasync.sitaafaceliveness.camera

import kotlin.math.abs

class PassiveMotionLiveness {

    private var motionFrames = 0
    private var lastX: Float? = null

    fun update(centerX: Float): Boolean {

        val delta = lastX?.let { abs(centerX - it) } ?: 0f
        lastX = centerX

        if (delta > 6f) { // 👈 very strict
            motionFrames++
        }

        return motionFrames >= 2
    }

    fun reset() {
        motionFrames = 0
        lastX = null
    }
}
