package com.anthrasync.sitaafaceliveness.camera

class BlinkLiveness {

    private var closedFrames = 0

    fun update(left: Float?, right: Float?): Boolean {
        if (left == null || right == null) return false

        val eyesClosed = left < 0.4f && right < 0.4f

        if (eyesClosed) {
            closedFrames++
        } else {
            if (closedFrames >= 2) {
                closedFrames = 0
                return true
            }
            closedFrames = 0
        }
        return false
    }

    fun reset() {
        closedFrames = 0
    }
}
